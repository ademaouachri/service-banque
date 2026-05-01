package com.banque.api.service_banque.Repository;

import com.banque.api.service_banque.Model.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BankTransactionRepository extends JpaRepository<BankTransaction, Long> {
    // ميثود سحرية تثبت هل فمة سطر في الداتابيز فيه الـ cli والـ amount هاذم؟
    boolean existsByCliAndAmount(String cli, Double amount);
    @Query("SELECT SUM(t.amount) FROM BankTransaction t WHERE t.cli = :cli")
    Double sumAmountByCli(@Param("cli") String cli);

}
