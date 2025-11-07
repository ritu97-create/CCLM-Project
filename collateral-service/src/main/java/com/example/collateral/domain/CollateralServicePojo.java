package com.example.collateral.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "collateral_service_entity")
@Data
public class CollateralServicePojo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String reference;
    private String status;
    private Double amount;


}
