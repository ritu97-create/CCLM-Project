package com.example.collateral.repo;

import com.example.collateral.domain.CollateralServicePojo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollateralServiceRepository extends JpaRepository<CollateralServicePojo, Long> {

}
