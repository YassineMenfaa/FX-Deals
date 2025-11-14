package com.example.fxdeals.util;

import com.example.fxdeals.dto.DealRequestDto;
import com.opencsv.bean.CsvToBeanBuilder;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.util.Collections;
import java.util.List;

public class CsvUtils {
    public static List<DealRequestDto> parseCsv(MultipartFile file) {
        try {
            return new CsvToBeanBuilder<DealRequestDto>(new InputStreamReader(file.getInputStream()))
                    .withType(DealRequestDto.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build()
                    .parse();
        } catch (Exception e) {
            System.err.println("Erreur de parsing CSV : " + e.getMessage());
            return Collections.emptyList(); // retourne une liste vide au lieu de throw
        }
    }
}
