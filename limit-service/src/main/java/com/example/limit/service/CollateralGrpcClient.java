package com.example.limit.service;


import com.example.collateral.grpc.CollateralServiceGrpcGrpc;
import com.example.collateral.grpc.CollateralServiceRequest;
import com.example.collateral.grpc.CollateralServiceResponse;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

    @Service
    public class CollateralGrpcClient {

        @GrpcClient("collateralService")
        private final CollateralServiceGrpcGrpc.CollateralServiceGrpcBlockingStub stub;

        public CollateralGrpcClient() {
            ManagedChannel channel = ManagedChannelBuilder
                    .forAddress("localhost", 9090) // Collateral service host:port
                    .usePlaintext()                // Disable TLS for local dev
                    .build();

            stub = CollateralServiceGrpcGrpc.newBlockingStub(channel);
        }

        public CollateralServiceResponse getCollateral(int id) {
            CollateralServiceRequest request = CollateralServiceRequest.newBuilder()
                    .setId(id)
                    .build();
            return stub.listAll(request);
        }
    }