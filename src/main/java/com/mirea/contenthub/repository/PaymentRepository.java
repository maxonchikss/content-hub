package com.mirea.contenthub.repository;

import com.mirea.contenthub.model.Payment;
import com.mirea.contenthub.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findAllBySubscriptionOrderByPaymentDateDesc(Subscription subscription);
}