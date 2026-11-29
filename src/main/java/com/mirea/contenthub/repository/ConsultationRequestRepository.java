package com.mirea.contenthub.repository;

import com.mirea.contenthub.model.ConsultationRequest;
import com.mirea.contenthub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConsultationRequestRepository extends JpaRepository<ConsultationRequest, Long> {

    List<ConsultationRequest> findAllByUserOrderByCreatedAtDesc(User user);
}