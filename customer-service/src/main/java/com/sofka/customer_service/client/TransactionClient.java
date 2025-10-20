package com.sofka.customer_service.client;

import com.sofka.customer_service.dto.AccountDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@FeignClient(value = "transaction", url = "${transaction.service.url}")
public interface TransactionClient {

    @RequestMapping(method = RequestMethod.GET, value = "/cuentas/reporte")
    List<AccountDTO> getAccountTransactions(@RequestParam Long customerId,
                                            @RequestParam String startDate,
                                            @RequestParam String endDate);
}
