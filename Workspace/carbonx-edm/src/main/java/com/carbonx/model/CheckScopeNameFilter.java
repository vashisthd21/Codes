package com.carbonx.model;

import java.util.Arrays;
import java.util.List;

public class CheckScopeNameFilter {

    public String checkScopeName(String[] checkScopeName) {
        List<String> scopeList = Arrays.asList(checkScopeName);
        if (scopeList.contains("scope1")) {
            return "scope1";
        } else if (scopeList.contains("scope2")) {
            return "scope2";
        } else if (scopeList.contains("s3-1")) {
            return "scope3/s3-1";
        } else if (scopeList.contains("s3-2")) {
            return "scope3/s3-2";
        } else if (scopeList.contains("s3-3")) {
            return "scope3/s3-3";
        } else if (scopeList.contains("s3-4")) {
            return "scope3/s3-4";
        } else if (scopeList.contains("s3-5")) {
            return "scope3/s3-5";
        } else if (scopeList.contains("s3-6")) {
            return "scope3/s3-6";
        } else if (scopeList.contains("s3-7")) {
            return "scope3/s3-7";
        } else if (scopeList.contains("s3-8")) {
            return "scope3/s3-8";
        } else if (scopeList.contains("s3-9")) {
            return "scope3/s3-9";
        } else if (scopeList.contains("s3-10")) {
            return "scope3/s3-10";
        } else if (scopeList.contains("s3-11")) {
            return "scope3/s3-11";
        } else if (scopeList.contains("s3-12")) {
            return "scope3/s3-12";
        } else if (scopeList.contains("s3-13")) {
            return "scope3/s3-13";
        } else if (scopeList.contains("s3-14")) {
            return "scope3/s3-14";
        } else if (scopeList.contains("s3-15")) {
            return "scope3/s3-15";
        }
        return "";
    }

}
