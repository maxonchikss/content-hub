package com.mirea.contenthub.service;

import com.mirea.contenthub.model.CourseModule;
import com.mirea.contenthub.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContentAccessService {

    private final SubscriptionService subscriptionService;

    /** Есть ли у пользователя доступ к модулю по его текущей подписке? */
    public boolean canAccess(User user, CourseModule module) {
        if (module.getRequiredTier() == null || module.getRequiredTier() == 0) return true;
        if (user == null) return false;
        int tier = subscriptionService.getActiveTier(user);
        return tier >= module.getRequiredTier();
    }
}