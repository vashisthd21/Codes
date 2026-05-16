package com.carbonx.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Getter
@Setter
@Entity
@Table(name = "structure_sheet_status")
public class StructureSheetStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "scope_id")
    private int scopeId;

    @Column(name = "entity_id")
    private int entityId;

    @Column(name = "sheet_name")
    private String sheetName;

    @Column(name = "reference_id", unique = true)
    private String referenceId;

    @Column(name = "transport_mode")
    private String transportMode;

    @Column(name = "total_available_row")
    private int totalAvailableRow;

    @Column(name = "success_row")
    private int successRow;

    @Column(name = "failed_row")
    private int failedRow;

    @Column(name = "processed")
    private boolean processed = false;

    @Column(name = "client_id")
    private String clientId = null;

    @Column(name = "skipped_data_file_path")
    private String skippedDataFilePath;

    @Column(name = "create_date")
    private long createDate = System.currentTimeMillis() / 1000;

    @Column(name = "updated_at")
    private long updatedAt;

    @Column(name = "unique_row")
    private long uniqueRow;

    @Column(name = "month_selected")
    private String monthSelected;

    @Column(name = "year_selected")
    private int yearSelected;

    @Column(name = "raw_data_file_path")
    private String rawDataFilePath;

    @Column(name = "archive_data_file_path")
    private String archiveDataFilePath;

}
