package com.example.Examen4B.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateReportDTO {
        @NotBlank( message = "el nombre es obligatorio")
        @Size(min = 2, max = 50, message = "el nombre debe tener entre 3 y 50 caracteres")
        private String Productname;
        private String reportDate;
        private String problemDescription;
        public CreateReportDTO(){}

    public CreateReportDTO(String Productname, String reportDate, String problemDescription) {
        this.Productname = Productname;
        this.reportDate = reportDate;
        this.problemDescription = problemDescription;
    }

    public @NotBlank(message = "el nombre es obligatorio") @Size(min = 2, max = 50, message = "el nombre debe tener entre 3 y 50 caracteres") String getProductname() {
        return Productname;
    }


    public void setProductname(@NotBlank(message = "el nombre es obligatorio") @Size(min = 2, max = 50, message = "el nombre debe tener entre 3 y 50 caracteres") String productname) {
        Productname = productname;
    }

    public String getReportDate() {
        return reportDate;
    }


    public void setReportDate(String reportDate) {
        this.reportDate = reportDate;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public void setProblemDescription(String problemDescription) {
        this.problemDescription = problemDescription;
    }
}
