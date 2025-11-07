package com.example.limit.domain;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "limitservice_entity")
@Data
public class LimitServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;
    private String status;
    private Double amount;
}
