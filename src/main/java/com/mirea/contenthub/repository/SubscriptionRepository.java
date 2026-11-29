package com.mirea.contenthub.repository;

import com.mirea.contenthub.model.Subscription;
import com.mirea.contenthub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    List<Subscription> findAllByUserOrderByCreatedAtDesc(User user);

    Optional<Subscription> findFirstByUserAndStatusOrderByEndDateDesc(
            User user, Subscription.Status status);
}