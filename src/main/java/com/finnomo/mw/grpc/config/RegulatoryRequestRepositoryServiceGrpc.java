package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: RegulatoryRequestRepository.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RegulatoryRequestRepositoryServiceGrpc {

  private RegulatoryRequestRepositoryServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.RegulatoryRequestRepositoryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindFirstByCustomerIdAndActionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findFirstByCustomerIdAndAction",
      requestType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.class,
      responseType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindFirstByCustomerIdAndActionMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindFirstByCustomerIdAndActionMethod;
    if ((getFindFirstByCustomerIdAndActionMethod = RegulatoryRequestRepositoryServiceGrpc.getFindFirstByCustomerIdAndActionMethod) == null) {
      synchronized (RegulatoryRequestRepositoryServiceGrpc.class) {
        if ((getFindFirstByCustomerIdAndActionMethod = RegulatoryRequestRepositoryServiceGrpc.getFindFirstByCustomerIdAndActionMethod) == null) {
          RegulatoryRequestRepositoryServiceGrpc.getFindFirstByCustomerIdAndActionMethod = getFindFirstByCustomerIdAndActionMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findFirstByCustomerIdAndAction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegulatoryRequestRepositoryServiceMethodDescriptorSupplier("findFirstByCustomerIdAndAction"))
              .build();
        }
      }
    }
    return getFindFirstByCustomerIdAndActionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindAllByRfiFlagMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findAllByRfiFlag",
      requestType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.class,
      responseType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindAllByRfiFlagMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindAllByRfiFlagMethod;
    if ((getFindAllByRfiFlagMethod = RegulatoryRequestRepositoryServiceGrpc.getFindAllByRfiFlagMethod) == null) {
      synchronized (RegulatoryRequestRepositoryServiceGrpc.class) {
        if ((getFindAllByRfiFlagMethod = RegulatoryRequestRepositoryServiceGrpc.getFindAllByRfiFlagMethod) == null) {
          RegulatoryRequestRepositoryServiceGrpc.getFindAllByRfiFlagMethod = getFindAllByRfiFlagMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findAllByRfiFlag"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegulatoryRequestRepositoryServiceMethodDescriptorSupplier("findAllByRfiFlag"))
              .build();
        }
      }
    }
    return getFindAllByRfiFlagMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findFirstByCustomerIdAndActionAndRegulatoryRequestType",
      requestType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.class,
      responseType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod;
    if ((getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod = RegulatoryRequestRepositoryServiceGrpc.getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod) == null) {
      synchronized (RegulatoryRequestRepositoryServiceGrpc.class) {
        if ((getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod = RegulatoryRequestRepositoryServiceGrpc.getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod) == null) {
          RegulatoryRequestRepositoryServiceGrpc.getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod = getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findFirstByCustomerIdAndActionAndRegulatoryRequestType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegulatoryRequestRepositoryServiceMethodDescriptorSupplier("findFirstByCustomerIdAndActionAndRegulatoryRequestType"))
              .build();
        }
      }
    }
    return getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindByCustomerIdAndActionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByCustomerIdAndAction",
      requestType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.class,
      responseType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindByCustomerIdAndActionMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getFindByCustomerIdAndActionMethod;
    if ((getFindByCustomerIdAndActionMethod = RegulatoryRequestRepositoryServiceGrpc.getFindByCustomerIdAndActionMethod) == null) {
      synchronized (RegulatoryRequestRepositoryServiceGrpc.class) {
        if ((getFindByCustomerIdAndActionMethod = RegulatoryRequestRepositoryServiceGrpc.getFindByCustomerIdAndActionMethod) == null) {
          RegulatoryRequestRepositoryServiceGrpc.getFindByCustomerIdAndActionMethod = getFindByCustomerIdAndActionMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findByCustomerIdAndAction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegulatoryRequestRepositoryServiceMethodDescriptorSupplier("findByCustomerIdAndAction"))
              .build();
        }
      }
    }
    return getFindByCustomerIdAndActionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "save",
      requestType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.class,
      responseType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getSaveMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getSaveMethod;
    if ((getSaveMethod = RegulatoryRequestRepositoryServiceGrpc.getSaveMethod) == null) {
      synchronized (RegulatoryRequestRepositoryServiceGrpc.class) {
        if ((getSaveMethod = RegulatoryRequestRepositoryServiceGrpc.getSaveMethod) == null) {
          RegulatoryRequestRepositoryServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegulatoryRequestRepositoryServiceMethodDescriptorSupplier("save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getSaveAndFlushMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "saveAndFlush",
      requestType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.class,
      responseType = com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
      com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getSaveAndFlushMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> getSaveAndFlushMethod;
    if ((getSaveAndFlushMethod = RegulatoryRequestRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
      synchronized (RegulatoryRequestRepositoryServiceGrpc.class) {
        if ((getSaveAndFlushMethod = RegulatoryRequestRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
          RegulatoryRequestRepositoryServiceGrpc.getSaveAndFlushMethod = getSaveAndFlushMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest, com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "saveAndFlush"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegulatoryRequestRepositoryServiceMethodDescriptorSupplier("saveAndFlush"))
              .build();
        }
      }
    }
    return getSaveAndFlushMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RegulatoryRequestRepositoryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegulatoryRequestRepositoryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegulatoryRequestRepositoryServiceStub>() {
        @java.lang.Override
        public RegulatoryRequestRepositoryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegulatoryRequestRepositoryServiceStub(channel, callOptions);
        }
      };
    return RegulatoryRequestRepositoryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RegulatoryRequestRepositoryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegulatoryRequestRepositoryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegulatoryRequestRepositoryServiceBlockingStub>() {
        @java.lang.Override
        public RegulatoryRequestRepositoryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegulatoryRequestRepositoryServiceBlockingStub(channel, callOptions);
        }
      };
    return RegulatoryRequestRepositoryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RegulatoryRequestRepositoryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegulatoryRequestRepositoryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegulatoryRequestRepositoryServiceFutureStub>() {
        @java.lang.Override
        public RegulatoryRequestRepositoryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegulatoryRequestRepositoryServiceFutureStub(channel, callOptions);
        }
      };
    return RegulatoryRequestRepositoryServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void findFirstByCustomerIdAndAction(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindFirstByCustomerIdAndActionMethod(), responseObserver);
    }

    /**
     */
    default void findAllByRfiFlag(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindAllByRfiFlagMethod(), responseObserver);
    }

    /**
     */
    default void findFirstByCustomerIdAndActionAndRegulatoryRequestType(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod(), responseObserver);
    }

    /**
     */
    default void findByCustomerIdAndAction(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindByCustomerIdAndActionMethod(), responseObserver);
    }

    /**
     */
    default void save(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     */
    default void saveAndFlush(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveAndFlushMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service RegulatoryRequestRepositoryService.
   */
  public static abstract class RegulatoryRequestRepositoryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return RegulatoryRequestRepositoryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service RegulatoryRequestRepositoryService.
   */
  public static final class RegulatoryRequestRepositoryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<RegulatoryRequestRepositoryServiceStub> {
    private RegulatoryRequestRepositoryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegulatoryRequestRepositoryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegulatoryRequestRepositoryServiceStub(channel, callOptions);
    }

    /**
     */
    public void findFirstByCustomerIdAndAction(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindFirstByCustomerIdAndActionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findAllByRfiFlag(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindAllByRfiFlagMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findFirstByCustomerIdAndActionAndRegulatoryRequestType(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByCustomerIdAndAction(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindByCustomerIdAndActionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void save(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveAndFlush(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service RegulatoryRequestRepositoryService.
   */
  public static final class RegulatoryRequestRepositoryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<RegulatoryRequestRepositoryServiceBlockingStub> {
    private RegulatoryRequestRepositoryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegulatoryRequestRepositoryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegulatoryRequestRepositoryServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse findFirstByCustomerIdAndAction(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindFirstByCustomerIdAndActionMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse findAllByRfiFlag(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindAllByRfiFlagMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse findFirstByCustomerIdAndActionAndRegulatoryRequestType(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse findByCustomerIdAndAction(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindByCustomerIdAndActionMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse save(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse saveAndFlush(com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveAndFlushMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service RegulatoryRequestRepositoryService.
   */
  public static final class RegulatoryRequestRepositoryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<RegulatoryRequestRepositoryServiceFutureStub> {
    private RegulatoryRequestRepositoryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegulatoryRequestRepositoryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegulatoryRequestRepositoryServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> findFirstByCustomerIdAndAction(
        com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindFirstByCustomerIdAndActionMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> findAllByRfiFlag(
        com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindAllByRfiFlagMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> findFirstByCustomerIdAndActionAndRegulatoryRequestType(
        com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> findByCustomerIdAndAction(
        com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindByCustomerIdAndActionMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> save(
        com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse> saveAndFlush(
        com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_FIRST_BY_CUSTOMER_ID_AND_ACTION = 0;
  private static final int METHODID_FIND_ALL_BY_RFI_FLAG = 1;
  private static final int METHODID_FIND_FIRST_BY_CUSTOMER_ID_AND_ACTION_AND_REGULATORY_REQUEST_TYPE = 2;
  private static final int METHODID_FIND_BY_CUSTOMER_ID_AND_ACTION = 3;
  private static final int METHODID_SAVE = 4;
  private static final int METHODID_SAVE_AND_FLUSH = 5;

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
        case METHODID_FIND_FIRST_BY_CUSTOMER_ID_AND_ACTION:
          serviceImpl.findFirstByCustomerIdAndAction((com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>) responseObserver);
          break;
        case METHODID_FIND_ALL_BY_RFI_FLAG:
          serviceImpl.findAllByRfiFlag((com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>) responseObserver);
          break;
        case METHODID_FIND_FIRST_BY_CUSTOMER_ID_AND_ACTION_AND_REGULATORY_REQUEST_TYPE:
          serviceImpl.findFirstByCustomerIdAndActionAndRegulatoryRequestType((com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_CUSTOMER_ID_AND_ACTION:
          serviceImpl.findByCustomerIdAndAction((com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>) responseObserver);
          break;
        case METHODID_SAVE:
          serviceImpl.save((com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>) responseObserver);
          break;
        case METHODID_SAVE_AND_FLUSH:
          serviceImpl.saveAndFlush((com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>) responseObserver);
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
          getFindFirstByCustomerIdAndActionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>(
                service, METHODID_FIND_FIRST_BY_CUSTOMER_ID_AND_ACTION)))
        .addMethod(
          getFindAllByRfiFlagMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>(
                service, METHODID_FIND_ALL_BY_RFI_FLAG)))
        .addMethod(
          getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>(
                service, METHODID_FIND_FIRST_BY_CUSTOMER_ID_AND_ACTION_AND_REGULATORY_REQUEST_TYPE)))
        .addMethod(
          getFindByCustomerIdAndActionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>(
                service, METHODID_FIND_BY_CUSTOMER_ID_AND_ACTION)))
        .addMethod(
          getSaveMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>(
                service, METHODID_SAVE)))
        .addMethod(
          getSaveAndFlushMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryRequest,
              com.finnomo.mw.grpc.config.RegulatoryRequestRepository.RegulatoryResponse>(
                service, METHODID_SAVE_AND_FLUSH)))
        .build();
  }

  private static abstract class RegulatoryRequestRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RegulatoryRequestRepositoryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.RegulatoryRequestRepository.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RegulatoryRequestRepositoryService");
    }
  }

  private static final class RegulatoryRequestRepositoryServiceFileDescriptorSupplier
      extends RegulatoryRequestRepositoryServiceBaseDescriptorSupplier {
    RegulatoryRequestRepositoryServiceFileDescriptorSupplier() {}
  }

  private static final class RegulatoryRequestRepositoryServiceMethodDescriptorSupplier
      extends RegulatoryRequestRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RegulatoryRequestRepositoryServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RegulatoryRequestRepositoryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RegulatoryRequestRepositoryServiceFileDescriptorSupplier())
              .addMethod(getFindFirstByCustomerIdAndActionMethod())
              .addMethod(getFindAllByRfiFlagMethod())
              .addMethod(getFindFirstByCustomerIdAndActionAndRegulatoryRequestTypeMethod())
              .addMethod(getFindByCustomerIdAndActionMethod())
              .addMethod(getSaveMethod())
              .addMethod(getSaveAndFlushMethod())
              .build();
        }
      }
    }
    return result;
  }
}
