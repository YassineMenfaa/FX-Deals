package com.example.fxdeals.service;

import com.example.fxdeals.dto.*;
import com.example.fxdeals.model.DealEntity;
import com.example.fxdeals.model.DealRejection;
import com.example.fxdeals.repository.DealRepository;
import com.example.fxdeals.validation.IsoCurrencyValidator;
import com.example.fxdeals.util.CsvUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.fxdeals.repository.DealRejectionRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Service
public class DealService {
    private final DealRepository dealRepository;
    private final DealRejectionRepository rejectionRepository;

    public DealService(DealRepository dealRepository, DealRejectionRepository rejectionRepository) {
        this.dealRepository = dealRepository;
        this.rejectionRepository = rejectionRepository;
    }

    public ImportResult importCsv(MultipartFile file) {
        ImportResult result = new ImportResult();
        List<RowError> errors = new ArrayList<>();
        int validCount = 0;
        int savedCount = 0;

        // 1. Vérification fichier vide
        if (file.isEmpty()) {
            result.setSavedCount(0);
            result.setValidCount(0);
            result.setInvalidCount(0);
            errors.add(new RowError(0, "Fichier vide"));
            result.setErrors(errors);
            return result;
        }

        // 2. Parsing CSV
        List<DealRequestDto> rows = CsvUtils.parseCsv(file);
        if (rows.isEmpty()) {
            result.setSavedCount(0);
            result.setValidCount(0);
            result.setInvalidCount(0);
            errors.add(new RowError(0, "Erreur de parsing CSV"));
            result.setErrors(errors);
            return result;
        }

        // 3. Validation et insertion
        for (int i = 0; i < rows.size(); i++) {
            DealRequestDto dto = rows.get(i);
            int rowNum = i + 1;

            try {
                if (!isValid(dto)) {
                    errors.add(new RowError(rowNum, "Invalid data"));
                    rejectionRepository.save(new DealRejection(rowNum, "Invalid data"));
                    continue;
                }

                validCount++;

                if (dealRepository.findByDealUniqueId(dto.getDealUniqueId()).isPresent()) {
                    errors.add(new RowError(rowNum, "Duplicate dealUniqueId"));
                    rejectionRepository.save(new DealRejection(rowNum, "Duplicate dealUniqueId"));
                    continue;
                }

                DealEntity entity = new DealEntity();
                entity.setDealUniqueId(dto.getDealUniqueId());
                entity.setFromCurrency(dto.getFromCurrency());
                entity.setToCurrency(dto.getToCurrency());

                // Vérification parsing date et montant
                try {
                    entity.setDealTimestamp(Instant.parse(dto.getDealTimestamp()));
                } catch (Exception e) {
                    errors.add(new RowError(rowNum, "Invalid timestamp format"));
                    rejectionRepository.save(new DealRejection(rowNum, "Invalid timestamp format"));
                    continue;
                }

                try {
                    entity.setDealAmount(new BigDecimal(dto.getDealAmount()));
                } catch (Exception e) {
                    errors.add(new RowError(rowNum, "Invalid amount format"));
                    rejectionRepository.save(new DealRejection(rowNum, "Invalid amount format"));
                    continue;
                }

                dealRepository.save(entity);
                savedCount++;

            } catch (Exception e) {
                errors.add(new RowError(rowNum, "Erreur interne : " + e.getMessage()));
                rejectionRepository.save(new DealRejection(rowNum, "Erreur interne : " + e.getMessage()));
            }
        }

        // 4. Construction du résultat
        result.setSavedCount(savedCount);
        result.setValidCount(validCount);
        result.setInvalidCount(errors.size());
        result.setErrors(errors);

        return result;
    }

    private boolean isValid(DealRequestDto dto) {
        return dto.getDealUniqueId() != null &&
                dto.getFromCurrency() != null &&
                dto.getToCurrency() != null &&
                dto.getDealTimestamp() != null &&
                dto.getDealAmount() != null;
    }
}