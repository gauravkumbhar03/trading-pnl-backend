package com.trading_pnl_backend.trading_pnl_backend.controller;

import com.trading_pnl_backend.trading_pnl_backend.payload.*;
import com.trading_pnl_backend.trading_pnl_backend.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryResponse> getSummary() {
        DashboardSummaryDTO dto = dashboardService.getDashboardSummary();
        DashboardSummaryResponse response = new DashboardSummaryResponse(
                "success", "Dashboard summary fetched", dto
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/daily-pnl")
    public ResponseEntity<DailyPnLResponse> getDailyPnL() {
        List<DailyPnLDTO> dtos = dashboardService.getDailyPnL();
        DailyPnLResponse response = new DailyPnLResponse(
                "success", "Daily PnL fetched", dtos
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/pnl-by-instrument")
    public ResponseEntity<InstrumentPnLResponse> getPnLByInstrument() {
        List<InstrumentPnLDTO> dtos = dashboardService.getPnLByInstrument();
        InstrumentPnLResponse response = new InstrumentPnLResponse(
                "success", "PnL by instrument fetched", dtos
        );
        return ResponseEntity.ok(response);
    }
}
