package com.example.limit.repo;

import com.example.limit.domain.LimitServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LimitServiceRepository extends JpaRepository<LimitServiceEntity, Long> {

}
