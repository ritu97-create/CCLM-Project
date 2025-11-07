package com.example.collateral.service;

import com.example.collateral.domain.CollateralServicePojo;
import com.example.collateral.repo.CollateralServiceRepository;

import java.util.List;

public class CollateralServiceServiceImpl implements CollateralServiceService {

        private final CollateralServiceRepository repo;

    public CollateralServiceServiceImpl(CollateralServiceRepository repo) {
            this.repo = repo;
        }

        @Override
        public List<CollateralServicePojo> listAll() {
            return repo.findAll();
        }

    @Override
    public CollateralServicePojo save(CollateralServicePojo entity) {
        return repo.save(entity);
    }


}

