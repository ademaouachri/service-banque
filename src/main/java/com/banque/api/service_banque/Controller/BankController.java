package com.banque.api.service_banque.Controller;

import com.banque.api.service_banque.Model.BankTransaction;
import com.banque.api.service_banque.Service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bank")
@CrossOrigin(origins = "*")
public class BankController {

    // نعيطو للـ Service توة
    @Autowired
    private BankService bankService;

    @PostMapping("/add-payment")
    public BankTransaction addPayment(@RequestBody BankTransaction tx) {
        return bankService.processPayment(tx);
    }

    @GetMapping("/check")
    public Boolean isPaid(@RequestParam String cli, @RequestParam Double amount) {
        return bankService.isTransactionValid(cli, amount);
    }
    @GetMapping("/total-paid")
    public Double getTotalPaid(@RequestParam String cli) {
        // ترجع مجموع المبالغ (SUM) لهذا الـ CLI من الـ Repository
        return bankService.getTotalPaidByCli(cli);
    }
}