package com.sofka.customer_service.controller;

import com.sofka.customer_service.dto.CustomerTransactionResponseDTO;
import com.sofka.customer_service.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reportes")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping
    public List<CustomerTransactionResponseDTO> getReportByClientIdAndDateRange(@RequestParam Long customerId,
                                                                        @RequestParam String startDate,
                                                                        @RequestParam String endDate){
        return reportService.getReportByClientIdAndDateRange(customerId, startDate, endDate);
    }

}
