package ru.netology.loan_application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.netology.loan_application.DTO.CreditRequest;
import ru.netology.loan_application.DTO.CreditResponse;
import ru.netology.loan_application.model.CreditStatus;
import ru.netology.loan_application.service.CreditService;

@RestController
@RequestMapping("/api")
public class CreditController {

    @Autowired
    private CreditService creditService;

    @PostMapping("/credit-request")
    public CreditResponse createApplication(@RequestBody CreditRequest request) {
        Long id = creditService.CreateCredit(request);
        return new CreditResponse(id);
    }

    @GetMapping("/{id}/status")
    public CreditStatus getCreditStatus(@PathVariable Long id) {
        return creditService.getCreditStatus(id);


    }
}
