package com.banque.api.service_banque.Controller;

import com.banque.api.service_banque.Model.BankTransaction;
import com.banque.api.service_banque.Service.BankService;
import com.banque.api.service_banque.Service.BankServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bank")
@CrossOrigin(origins = "*")
public class BankController {

    @Autowired
    private BankService bankService;

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getBankStatus(@RequestParam String cli) {
        Double totalPaid = bankService.getTotalPaidByCli(cli);
        LocalDateTime lastDate = ((BankServiceImpl) bankService).getLastPaymentDate(cli);

        // نحددوا الشكل اللي نحبوه (يوم-شهر-سنة ساعة:دقيقة)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String formattedDate = lastDate.format(formatter);

        Map<String, Object> response = new HashMap<>();
        response.put("totalPaid", totalPaid);
        response.put("lastPaymentDate", formattedDate); // نبعثوا التاريخ المزيان

        return ResponseEntity.ok(response);
    }
    @PostMapping("/add-payment")
    public ResponseEntity<BankTransaction> addPayment(@RequestBody BankTransaction tx) {
        return ResponseEntity.ok(bankService.processPayment(tx));
    }

    @GetMapping("/total-paid")
    public Double getTotalPaid(@RequestParam String cli) {
        return bankService.getTotalPaidByCli(cli);
    }

    @GetMapping("/check")
    public Boolean isPaid(@RequestParam String cli, @RequestParam Double amount) {
        return bankService.isTransactionValid(cli, amount);
    }
}