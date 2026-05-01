package com.banque.api.service_banque.Service;

import com.banque.api.service_banque.Model.BankTransaction;
import com.banque.api.service_banque.Repository.BankTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BankServiceImpl implements BankService {

    @Autowired
    private BankTransactionRepository bankRepo;

    @Override
    public BankTransaction processPayment(BankTransaction tx) {
        return bankRepo.save(tx);
    }

    @Override
    public boolean isTransactionValid(String cli, Double amount) {
        return bankRepo.existsByCliAndAmount(cli, amount);
    }

    // تطبيق الميثود الجديدة
    @Override
    public Double getTotalPaidByCli(String cli) {
        Double total = bankRepo.sumAmountByCli(cli);
        return (total != null) ? total : 0.0;
    }
}