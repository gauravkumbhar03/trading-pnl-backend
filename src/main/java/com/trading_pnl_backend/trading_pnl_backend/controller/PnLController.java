package com.trading_pnl_backend.trading_pnl_backend.controller;


import com.trading_pnl_backend.trading_pnl_backend.payload.PnLDTO;
import com.trading_pnl_backend.trading_pnl_backend.service.PnLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pnl")
public class PnLController {

    @Autowired
    private PnLService pnlService;

    @GetMapping("/pnl/{instrument}")
    public ResponseEntity<PnLDTO> getPnL(@PathVariable String instrument, @RequestParam double marketPrice)
    {
        return ResponseEntity.ok(
                pnlService.calculatePnLByInstrument(instrument, marketPrice)
        );
    }

}
