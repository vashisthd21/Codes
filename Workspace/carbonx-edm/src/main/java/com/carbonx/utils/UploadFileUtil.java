package com.carbonx.utils;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import com.carbonx.constants.Constants;
import com.carbonx.constants.DMLConstants;
import com.carbonx.exception.CarbonXException;
import com.carbonx.model.RulesMaster;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import java.io.*;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class UploadFileUtil {

    private static final String defaultString = "DefaultEndpointsProtocol=https;AccountName=";

    private static final String suffix = "EndpointSuffix=core.windows.net";

    @Value("${azure.storage.account.name}")
    private String accountName;

    @Value("${azure.storage.account.key}")
    private String accountKey;

    @Value("${azure.blob.folder.name}")
    private String blobFolderPrefix;

    private String azureConnectionString = null;

    @PostConstruct
    public void init() {
        azureConnectionString = new StringBuilder(defaultString).append(accountName).append(";AccountKey=").append(accountKey).append(suffix).toString();
    }

    public String uploadRawFile(long referenceId, String clientId, int scopeId, int entityId, MultipartFile file) {
        BlobContainerClient blobContainerClient = new BlobContainerClientBuilder()
                .connectionString(azureConnectionString)
                .containerName(accountName)
                .buildClient();
        try {
            if (FilenameUtils.isExtension(file.getOriginalFilename(), "xlsx")) {
                StringBuilder finalPath = new StringBuilder(blobFolderPrefix).append("-").append("RawData/").append(clientId).append("/s")
                        .append(scopeId);
                if (entityId > 0) {
                    finalPath.append("-").append(entityId);
                }

                String[] splitFilename = (file.getOriginalFilename()).replace(".", ",").split(",");
                BlobClient cl =
                        blobContainerClient.getBlobClient(
                                finalPath + "/" + splitFilename[0] + "-" + referenceId + "." + splitFilename[1]);
                cl.upload(file.getInputStream(), file.getSize(), true);
                return splitFilename[0] + "-" + referenceId + "." + splitFilename[1];
            }
        } catch (Exception e) {
            log.error("Error in uploading raw file to azure blob", e);
            throw new CarbonXException("Error in uploading raw file to azure blob");
        }
        return null;
    }

    public void createStructuredSheet(String mode, String clientId, Integer scopeId, Integer entityId, String referenceId, SXSSFWorkbook workbook) throws IOException {
        BlobContainerClient blobContainerClient =
                new BlobContainerClientBuilder()
                        .connectionString(azureConnectionString)
                        .containerName(accountName)
                        .buildClient();
        try {
            String tmpdir = System.getProperty("java.io.tmpdir");
            String tmpFileName = new StringBuilder(tmpdir).append(referenceId).append("workbookStructureSheet.xlsx").toString();
            FileOutputStream outputStream = new FileOutputStream(tmpFileName);
            workbook.write(outputStream);
            workbook.close();

            String scopePath = CarbonXUtils.getEntityName(scopeId, entityId);
            StringBuilder finalPath = new StringBuilder(blobFolderPrefix).append("-").append(Constants.Live).append("/").append(clientId).append(scopePath);

            File excelFile = new File(tmpFileName);
            InputStream inputStream = new FileInputStream(excelFile);
            BlobClient blobClient =
                    blobContainerClient.getBlobClient(finalPath + "/" + referenceId + "-S3-9" + mode + ".xlsx");
            blobClient.upload(inputStream, excelFile.length(), true);
        } catch (Exception exception) {

        }
    }

    public String createAndUploadSkippedRawExcel(String clientId, int scopeId, int entityId, String fileName,
                                                 Map<Integer, List<JsonObject>> failedRowWithRule, Map<String, Object> sheetInfo, List<RulesMaster> allRules) throws IOException {
        String filePath = null;
        try {
            if (!failedRowWithRule.isEmpty()) {
                String sheetName = (String) sheetInfo.get(DMLConstants.SHEET_NAME);
                List<String> headersList = (List<String>) sheetInfo.get(DMLConstants.SHEET_HEADERS);

                XSSFWorkbook workbookFailed = new XSSFWorkbook();
                XSSFSheet sheetFailed = workbookFailed.createSheet(sheetName);
                int rowIndex = 0;
                // Prepare header row
                Row headerRow = sheetFailed.createRow(rowIndex++);
                int headerListSize = headersList.size();
                for (int i = 0; i < headerListSize; i++) {
                    headerRow.createCell(i).setCellValue(headersList.get(i));
                }
                headerRow.createCell(headerListSize).setCellValue("FailedReason");

                // Prepare Data
                for (Map.Entry<Integer, List<JsonObject>> map : failedRowWithRule.entrySet()) {
                    List<JsonObject> rowList = map.getValue();
                    RulesMaster rule =
                            allRules.stream().filter(a -> a.getId() == map.getKey()).findFirst().orElse(null);
                    for (JsonObject data : rowList) {
                        int cellIndex = 0;
                        Row dataRow = sheetFailed.createRow(rowIndex++);
                        for (String header : headersList) {
                            dataRow.createCell(cellIndex++).setCellValue(data.get(header.toLowerCase()).getAsString().trim());
                        }
                        if (rule != null) {
                            dataRow.createCell(cellIndex).setCellValue(rule.getDescription());
                        } else {
                            dataRow.createCell(cellIndex).setCellValue("Unknown error");
                        }
                    }
                }

                String tmpdir = System.getProperty("java.io.tmpdir");

                FileOutputStream outputStream = new FileOutputStream(tmpdir + "workbook1.xlsx");
                workbookFailed.write(outputStream);
                workbookFailed.close();

                BlobContainerClient blobContainerClient = new BlobContainerClientBuilder()
                        .connectionString(azureConnectionString)
                        .containerName(accountName)
                        .buildClient();

                StringBuilder finalPath = new StringBuilder(blobFolderPrefix).append("-").append("SkippedRawData/").append(clientId).append("/s")
                        .append(scopeId);
                if (entityId > 0) {
                    finalPath.append("-").append(entityId);
                }
                StringBuilder blobName = new StringBuilder(finalPath).append("/").append(fileName);

                blobName.append(".xlsx");
                filePath = blobName.toString();
                BlobClient cl =
                        blobContainerClient.getBlobClient(filePath);
                String path = tmpdir + "workbook1.xlsx";
                File excelFile = new File(path);

                // Create an input stream from the file
                InputStream inputStreamFailed = new FileInputStream(excelFile);
                cl.upload(inputStreamFailed, excelFile.length(), true);
            }
        } catch (Exception exception) {
            log.error("Error in create and upload skipped raw file to azure blob", exception);
            throw new CarbonXException("Error in create and upload skipped raw file");
        }
        return filePath;
    }
}
