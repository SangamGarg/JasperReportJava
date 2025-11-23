package com.jasper.report.JasperReport.controller;

import com.jasper.report.JasperReport.models.VisitingCard;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/visit")
public class VisitController {


    @GetMapping
    public ResponseEntity<?> downloadVisitingCard() {
        System.out.println("Printing Card...");

        var card = new VisitingCard("Sangam Garg", "7210581614", "sangamgarg17@gmai.com", "Ulwe, Navi Mumbai", "Software Engineer");

        var list = List.of(card);

        JRBeanCollectionDataSource jrBeanCollectionDataSource = new JRBeanCollectionDataSource(list);

        try (var inputStream = new ClassPathResource("reports/visit.jrxml").getInputStream()) {
//compile the report
            var report = JasperCompileManager.compileReport(inputStream);
            //fill the report

            JasperPrint jasperPrint = JasperFillManager.fillReport(report, null, jrBeanCollectionDataSource);

            byte[] bytes = JasperExportManager.exportReportToPdf(jasperPrint);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(bytes);

        } catch (IOException | JRException e) {
            return new ResponseEntity<>(e.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}