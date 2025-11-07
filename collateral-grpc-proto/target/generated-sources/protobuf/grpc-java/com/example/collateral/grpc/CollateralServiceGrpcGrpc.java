package com.example.collateral.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.63.0)",
    comments = "Source: collateral-service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CollateralServiceGrpcGrpc {

  private CollateralServiceGrpcGrpc() {}

  public static final java.lang.String SERVICE_NAME = "CollateralServiceGrpc";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.example.collateral.grpc.CollateralServiceRequest,
      com.example.collateral.grpc.CollateralServiceResponse> getListAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "listAll",
      requestType = com.example.collateral.grpc.CollateralServiceRequest.class,
      responseType = com.example.collateral.grpc.CollateralServiceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.collateral.grpc.CollateralServiceRequest,
      com.example.collateral.grpc.CollateralServiceResponse> getListAllMethod() {
    io.grpc.MethodDescriptor<com.example.collateral.grpc.CollateralServiceRequest, com.example.collateral.grpc.CollateralServiceResponse> getListAllMethod;
    if ((getListAllMethod = CollateralServiceGrpcGrpc.getListAllMethod) == null) {
      synchronized (CollateralServiceGrpcGrpc.class) {
        if ((getListAllMethod = CollateralServiceGrpcGrpc.getListAllMethod) == null) {
          CollateralServiceGrpcGrpc.getListAllMethod = getListAllMethod =
              io.grpc.MethodDescriptor.<com.example.collateral.grpc.CollateralServiceRequest, com.example.collateral.grpc.CollateralServiceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "listAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.collateral.grpc.CollateralServiceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.collateral.grpc.CollateralServiceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CollateralServiceGrpcMethodDescriptorSupplier("listAll"))
              .build();
        }
      }
    }
    return getListAllMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.example.collateral.grpc.CollateralServiceEntity,
      com.example.collateral.grpc.CollateralServiceEntity> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "create",
      requestType = com.example.collateral.grpc.CollateralServiceEntity.class,
      responseType = com.example.collateral.grpc.CollateralServiceEntity.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.collateral.grpc.CollateralServiceEntity,
      com.example.collateral.grpc.CollateralServiceEntity> getCreateMethod() {
    io.grpc.MethodDescriptor<com.example.collateral.grpc.CollateralServiceEntity, com.example.collateral.grpc.CollateralServiceEntity> getCreateMethod;
    if ((getCreateMethod = CollateralServiceGrpcGrpc.getCreateMethod) == null) {
      synchronized (CollateralServiceGrpcGrpc.class) {
        if ((getCreateMethod = CollateralServiceGrpcGrpc.getCreateMethod) == null) {
          CollateralServiceGrpcGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<com.example.collateral.grpc.CollateralServiceEntity, com.example.collateral.grpc.CollateralServiceEntity>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.collateral.grpc.CollateralServiceEntity.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.collateral.grpc.CollateralServiceEntity.getDefaultInstance()))
              .setSchemaDescriptor(new CollateralServiceGrpcMethodDescriptorSupplier("create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CollateralServiceGrpcStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CollateralServiceGrpcStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CollateralServiceGrpcStub>() {
        @java.lang.Override
        public CollateralServiceGrpcStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CollateralServiceGrpcStub(channel, callOptions);
        }
      };
    return CollateralServiceGrpcStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CollateralServiceGrpcBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CollateralServiceGrpcBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CollateralServiceGrpcBlockingStub>() {
        @java.lang.Override
        public CollateralServiceGrpcBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CollateralServiceGrpcBlockingStub(channel, callOptions);
        }
      };
    return CollateralServiceGrpcBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CollateralServiceGrpcFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CollateralServiceGrpcFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CollateralServiceGrpcFutureStub>() {
        @java.lang.Override
        public CollateralServiceGrpcFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CollateralServiceGrpcFutureStub(channel, callOptions);
        }
      };
    return CollateralServiceGrpcFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void listAll(com.example.collateral.grpc.CollateralServiceRequest request,
        io.grpc.stub.StreamObserver<com.example.collateral.grpc.CollateralServiceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAllMethod(), responseObserver);
    }

    /**
     */
    default void create(com.example.collateral.grpc.CollateralServiceEntity request,
        io.grpc.stub.StreamObserver<com.example.collateral.grpc.CollateralServiceEntity> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CollateralServiceGrpc.
   */
  public static abstract class CollateralServiceGrpcImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CollateralServiceGrpcGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CollateralServiceGrpc.
   */
  public static final class CollateralServiceGrpcStub
      extends io.grpc.stub.AbstractAsyncStub<CollateralServiceGrpcStub> {
    private CollateralServiceGrpcStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CollateralServiceGrpcStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CollateralServiceGrpcStub(channel, callOptions);
    }

    /**
     */
    public void listAll(com.example.collateral.grpc.CollateralServiceRequest request,
        io.grpc.stub.StreamObserver<com.example.collateral.grpc.CollateralServiceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAllMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void create(com.example.collateral.grpc.CollateralServiceEntity request,
        io.grpc.stub.StreamObserver<com.example.collateral.grpc.CollateralServiceEntity> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CollateralServiceGrpc.
   */
  public static final class CollateralServiceGrpcBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CollateralServiceGrpcBlockingStub> {
    private CollateralServiceGrpcBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CollateralServiceGrpcBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CollateralServiceGrpcBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.example.collateral.grpc.CollateralServiceResponse listAll(com.example.collateral.grpc.CollateralServiceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAllMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.example.collateral.grpc.CollateralServiceEntity create(com.example.collateral.grpc.CollateralServiceEntity request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CollateralServiceGrpc.
   */
  public static final class CollateralServiceGrpcFutureStub
      extends io.grpc.stub.AbstractFutureStub<CollateralServiceGrpcFutureStub> {
    private CollateralServiceGrpcFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CollateralServiceGrpcFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CollateralServiceGrpcFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.collateral.grpc.CollateralServiceResponse> listAll(
        com.example.collateral.grpc.CollateralServiceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAllMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.collateral.grpc.CollateralServiceEntity> create(
        com.example.collateral.grpc.CollateralServiceEntity request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_ALL = 0;
  private static final int METHODID_CREATE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_ALL:
          serviceImpl.listAll((com.example.collateral.grpc.CollateralServiceRequest) request,
              (io.grpc.stub.StreamObserver<com.example.collateral.grpc.CollateralServiceResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((com.example.collateral.grpc.CollateralServiceEntity) request,
              (io.grpc.stub.StreamObserver<com.example.collateral.grpc.CollateralServiceEntity>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListAllMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.collateral.grpc.CollateralServiceRequest,
              com.example.collateral.grpc.CollateralServiceResponse>(
                service, METHODID_LIST_ALL)))
        .addMethod(
          getCreateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.collateral.grpc.CollateralServiceEntity,
              com.example.collateral.grpc.CollateralServiceEntity>(
                service, METHODID_CREATE)))
        .build();
  }

  private static abstract class CollateralServiceGrpcBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CollateralServiceGrpcBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.example.collateral.grpc.CollateralService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CollateralServiceGrpc");
    }
  }

  private static final class CollateralServiceGrpcFileDescriptorSupplier
      extends CollateralServiceGrpcBaseDescriptorSupplier {
    CollateralServiceGrpcFileDescriptorSupplier() {}
  }

  private static final class CollateralServiceGrpcMethodDescriptorSupplier
      extends CollateralServiceGrpcBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CollateralServiceGrpcMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (CollateralServiceGrpcGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CollateralServiceGrpcFileDescriptorSupplier())
              .addMethod(getListAllMethod())
              .addMethod(getCreateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
