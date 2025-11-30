package com.trading_pnl_backend.trading_pnl_backend.controller;

import com.trading_pnl_backend.trading_pnl_backend.payload.HoldingsDTO;
import com.trading_pnl_backend.trading_pnl_backend.payload.PortfolioDTO;
import com.trading_pnl_backend.trading_pnl_backend.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/portfolio")
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioService portfolioService;

    @GetMapping("/summary")
    public ResponseEntity<PortfolioDTO> getSummary() {
        return ResponseEntity.ok(portfolioService.getPortfolioSummary());
    }

    @GetMapping("/holdings")
    public ResponseEntity<List<HoldingsDTO>> getHoldings() {
        return ResponseEntity.ok(portfolioService.getHoldings());
    }

    @GetMapping("/best-worst")
    public ResponseEntity<Map<String, Double>> getBestWorst() {
        return ResponseEntity.ok(portfolioService.getBestAndWorstPerforming());
    }
}
