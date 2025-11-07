package com.example.limit.service;

import com.example.limit.domain.LimitServiceEntity;
import com.example.limit.repo.LimitServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LimitServiceService {
    private final LimitServiceRepository repo;

    public LimitServiceService(LimitServiceRepository repo) {
        this.repo = repo;
    }

    public List<LimitServiceEntity> listAll() {
        return repo.findAll();
    }

    public LimitServiceEntity save(LimitServiceEntity e) {
        return repo.save(e);
    }
}
