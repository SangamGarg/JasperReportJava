package com.jasper.report.JasperReport.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VisitingCard {
    private String name;
    private String phone;
    private String email;
    private String address;
    private String designation;
}
