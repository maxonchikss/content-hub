package com.mirea.contenthub.service;

import com.mirea.contenthub.model.ConsultationRequest;
import com.mirea.contenthub.model.Subscription;
import com.mirea.contenthub.model.User;
import com.mirea.contenthub.repository.ConsultationRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationRequestRepository repository;

    @Transactional
    public ConsultationRequest request(User user, Subscription active, String message) {
        if (active == null || active.getPlan().getTierLevel() < 3) {
            throw new IllegalStateException("Персональное ведение доступно только на тарифе Premium");
        }
        ConsultationRequest cr = ConsultationRequest.builder()
                .user(user)
                .subscription(active)
                .message(message)
                .status(ConsultationRequest.Status.NEW)
                .build();
        return repository.save(cr);
    }

    public List<ConsultationRequest> history(User user) {
        return repository.findAllByUserOrderByCreatedAtDesc(user);
    }
    @Transactional
    public void delete(User user, Long consultationId) {
        ConsultationRequest cr = repository.findById(consultationId)
                .orElseThrow(() -> new IllegalArgumentException("Заявка не найдена"));

        if (!cr.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Нельзя удалить чужую заявку");
        }
        repository.delete(cr);
    }
}