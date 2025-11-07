package com.example.collateral.grpc;

import com.example.collateral.domain.CollateralServicePojo;
import com.example.collateral.service.CollateralServiceService;
import io.grpc.stub.StreamObserver;
import lombok.var;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class CollateralServiceGrpcImpl extends CollateralServiceGrpcGrpc.CollateralServiceGrpcImplBase {

    private final CollateralServiceService service;

    public CollateralServiceGrpcImpl(CollateralServiceService service) {
        this.service = service;
    }

    @Override
    public void listAll(CollateralServiceRequest request,
                        StreamObserver<CollateralServiceResponse> responseObserver) {
        var responseBuilder = CollateralServiceResponse.newBuilder();
        for (CollateralServicePojo e : service.listAll()) {
            responseBuilder.addEntities(
                    CollateralServiceEntity.newBuilder()
                            .setId(Math.toIntExact(e.getId()))
                            .setReference(e.getReference())
                            .setStatus(e.getStatus())
                            .setAmount(e.getAmount())
                            .build()
            );
        }
        responseObserver.onNext(responseBuilder.build());
        responseObserver.onCompleted();
    }

    @Override
    public void create(CollateralServiceEntity request,
                       StreamObserver<CollateralServiceEntity> responseObserver) {
        var entity = new CollateralServicePojo();
        entity.setId(request.getId());
        entity.setReference(request.getReference());
        entity.setStatus(request.getStatus());
        entity.setAmount(request.getAmount());

        var saved = service.save(entity);

        var response = CollateralServiceEntity.newBuilder()
                .setId(saved.getId())
                .setReference(saved.getReference())
                .setStatus(saved.getStatus())
                .setAmount(saved.getAmount())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
