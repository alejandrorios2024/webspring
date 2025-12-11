package com.example.Examen4B.model;

public class Report {
    private int id;
    private String productName;
    private String problemDescription;
    private String reportDate;

    public Report(String productName, String problemDescription, String reportDate, int id) {
        this.productName = productName;
        this.problemDescription = problemDescription;
        this.reportDate = reportDate;
        this.id = id;
    }
}
