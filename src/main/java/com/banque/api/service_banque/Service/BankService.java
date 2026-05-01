package com.banque.api.service_banque.Service;

import com.banque.api.service_banque.Model.BankTransaction;

public interface BankService {
    BankTransaction processPayment(BankTransaction tx);
    boolean isTransactionValid(String cli, Double amount);

    // الميثود الجديدة لازم تزيدها هنا
    Double getTotalPaidByCli(String cli);
}