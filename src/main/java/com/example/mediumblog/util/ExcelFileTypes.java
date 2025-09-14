package com.example.mediumblog.util;

public enum ExcelFileTypes {
    E_FORM_DATA("DATA","No,Name,Blog Name","Data");


    private String excelType;
    private String headerValues;
    private String sheetName;

    ExcelFileTypes(String excelType, String headerValues, String sheetName) {
        this.excelType = excelType;
        this.headerValues = headerValues;
        this.sheetName=sheetName;
    }

    public String excelType() {
        return excelType;
    }

    public String headerValues() {
        return headerValues;
    }

    public String sheetName() {
        return sheetName;
    }
}

