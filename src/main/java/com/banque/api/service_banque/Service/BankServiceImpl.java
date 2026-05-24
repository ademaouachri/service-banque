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
        // نضمنو إنو التاريخ يتسجل حتى لو ما بعثناش من Postman
        if (tx.getPaymentDate() == null) {
            tx.setPaymentDate(LocalDateTime.now());
        }
        return bankRepo.save(tx);
    }

    @Override
    public boolean isTransactionValid(String cli, Double amount) {
        return bankRepo.existsByCliAndAmount(cli, amount);
    }

    @Override
    public Double getTotalPaidByCli(String cli) {
        Double total = bankRepo.sumAmountByCli(cli);
        return (total != null) ? total : 0.0;
    }

    // الميثود الجديدة اللي تضمن ديما فمة تاريخ
    public LocalDateTime getLastPaymentDate(String cli) {
        // نعيطو للميثود اللي زدناها في الـ Repository
        LocalDateTime lastDate = bankRepo.findLastPaymentDateByCli(cli);

        // لو ملقاش تاريخ (null)، يرجع تاريخ توة
        return (lastDate != null) ? lastDate : LocalDateTime.now();
    }
}