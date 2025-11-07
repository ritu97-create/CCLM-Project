package com.example.limit.web;

import com.example.collateral.grpc.CollateralServiceResponse;
import com.example.limit.domain.LimitServiceEntity;
import com.example.limit.service.CollateralGrpcClient;
import com.example.limit.service.LimitServiceService;
import lombok.var;
import org.springframework.web.bind.annotation.*;


@RestController
public class LimitServiceController {

    private final CollateralGrpcClient grpcClient;

    public LimitServiceController(CollateralGrpcClient grpcClient) {
        this.grpcClient = grpcClient;
    }

    @GetMapping("/collateral/{id}")
    public CollateralServiceResponse getCollateral(@PathVariable String id) {
        return grpcClient.getCollateral(Integer.parseInt(id));
    }
}