package com.trading_pnl_backend.trading_pnl_backend.controller;

import com.trading_pnl_backend.trading_pnl_backend.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletResponse;

import java.io.PrintWriter;

@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/report/transactions")
    public void downloadTransactionsCsv(HttpServletResponse response) {
        try {
            response.setContentType("text/csv");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=transactions.csv");

            PrintWriter writer = response.getWriter();
            reportService.exportTransactionsCsv(writer);

            writer.flush();
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
