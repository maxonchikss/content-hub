package com.mirea.contenthub.service;

import com.mirea.contenthub.model.Payment;
import com.mirea.contenthub.model.Subscription;
import com.mirea.contenthub.model.SubscriptionPlan;
import com.mirea.contenthub.model.User;
import com.mirea.contenthub.repository.PaymentRepository;
import com.mirea.contenthub.repository.SubscriptionPlanRepository;
import com.mirea.contenthub.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final SubscriptionPlanRepository planRepository;
    private final PaymentRepository paymentRepository;

    @Transactional
    public Subscription subscribe(User user, Long planId) {
        subscriptionRepository.findAllByUserOrderByCreatedAtDesc(user)
                .stream()
                .filter(Subscription::isActiveNow)
                .forEach(s -> {
                    s.setStatus(Subscription.Status.CANCELLED);
                    subscriptionRepository.save(s);
                });
        SubscriptionPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new IllegalArgumentException("План не найден"));

        LocalDate start = LocalDate.now();
        LocalDate end = start.plusDays(plan.getDurationDays());

        Subscription sub = Subscription.builder()
                .user(user)
                .plan(plan)
                .startDate(start)
                .endDate(end)
                .status(Subscription.Status.ACTIVE)
                .build();
        sub = subscriptionRepository.save(sub);

        Payment payment = Payment.builder()
                .subscription(sub)
                .amount(plan.getPrice())
                .paymentDate(LocalDateTime.now())
                .status("COMPLETED")
                .build();
        paymentRepository.save(payment);

        return sub;
    }

    public Optional<Subscription> findActiveSubscription(User user) {
        return subscriptionRepository.findAllByUserOrderByCreatedAtDesc(user)
                .stream()
                .filter(Subscription::isActiveNow)
                .findFirst();
    }

    public int getActiveTier(User user) {
        return findActiveSubscription(user)
                .map(s -> s.getPlan().getTierLevel())
                .orElse(0);
    }

    public List<Subscription> history(User user) {
        return subscriptionRepository.findAllByUserOrderByCreatedAtDesc(user);
    }

    @Transactional
    public void cancel(User user, Long subscriptionId) {
        Subscription sub = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new IllegalArgumentException("Подписка не найдена"));

        if (!sub.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Нельзя отменить чужую подписку");
        }
        if (sub.getStatus() != Subscription.Status.ACTIVE || !sub.isActiveNow()) {
            throw new IllegalStateException("Активная подписка не найдена");
        }

        sub.setStatus(Subscription.Status.CANCELLED);
        subscriptionRepository.save(sub);
    }
}