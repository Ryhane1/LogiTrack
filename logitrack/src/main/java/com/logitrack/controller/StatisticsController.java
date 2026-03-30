package com.logitrack.controller;

import com.logitrack.service.CommandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/statistics")
@RequiredArgsConstructor
public class StatisticsController {

    private final CommandeService commandeService;

    /**
     * GET /api/statistics/top-product
     * Retourne le produit le plus commandé (en quantité cumulée).
     */
    @GetMapping("/top-product")
    public ResponseEntity<Object> getTopProduct() {
        return ResponseEntity.ok(commandeService.getTopProduct());
    }
}
