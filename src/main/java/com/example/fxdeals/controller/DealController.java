package com.example.fxdeals.controller;

import com.example.fxdeals.dto.ImportResult;
import com.example.fxdeals.service.DealService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/deals")
public class DealController {
    private final DealService service;

    public DealController(DealService service) {
        this.service = service;
    }

    @PostMapping("/import")
    public ResponseEntity<ImportResult> importCsv(@RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(service.importCsv(file));
    }
}
