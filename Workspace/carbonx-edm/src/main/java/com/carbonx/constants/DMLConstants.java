package com.carbonx.constants;

import java.util.Map;

public interface DMLConstants {

    String EXCEL_TO_JSON_API = "/api/excel-to-json/";

    String LOGHUB_GEO_CODE_API = "/api/applications/v1/geocoding";

    String LOGHUB_DISTANCE_API = "/api/applications/v1/distancecalculation";

    String LOGHUB_REVERSE_DISTANCE_API = "/api/applications/v1/reversedistancecalculation";

    String LOGHUB_MILKRUN_API = "/api/applications/v1/milkrunoptimizationplus";

    String LOGHUB_REVERSE_MILKRUN_API = "/api/applications/v1/reversemilkrunoptimizationplus";

    String MODE_AIR = "Air";

    String MODE_ROAD = "Road";

    String MODE_OCEAN = "Ocean";

    String DISTANCE_UNIT = "km";

    String DURATION_UNIT = "min";

    String SHEET_NAME = "sheet_name";

    String SHEET_HEADERS = "sheet_headers";

    Map<String, Integer> months = Map.ofEntries(
            Map.entry("Jan",1),
            Map.entry("Feb", 2),
            Map.entry("Mar", 3),
            Map.entry("Apr",4),
            Map.entry("May", 5),
            Map.entry("Jun", 6),
            Map.entry("Jul",7),
            Map.entry("Aug", 8),
            Map.entry("Sep", 9),
            Map.entry("Oct",10),
            Map.entry("Nov", 11),
            Map.entry("Dec", 12)
    );
}
