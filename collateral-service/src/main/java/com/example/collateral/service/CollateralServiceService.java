package com.example.collateral.service;

import com.example.collateral.domain.CollateralServicePojo;

import java.util.List;

public interface CollateralServiceService {

    List<CollateralServicePojo> listAll();
    CollateralServicePojo save(CollateralServicePojo entity);
}
