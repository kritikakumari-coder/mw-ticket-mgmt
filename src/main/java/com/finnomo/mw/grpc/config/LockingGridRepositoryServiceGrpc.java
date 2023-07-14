package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: LockingGridService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LockingGridRepositoryServiceGrpc {

  private LockingGridRepositoryServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.LockingGridRepositoryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindFirstByCustomerIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findFirstByCustomerId",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindFirstByCustomerIdMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindFirstByCustomerIdMethod;
    if ((getFindFirstByCustomerIdMethod = LockingGridRepositoryServiceGrpc.getFindFirstByCustomerIdMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getFindFirstByCustomerIdMethod = LockingGridRepositoryServiceGrpc.getFindFirstByCustomerIdMethod) == null) {
          LockingGridRepositoryServiceGrpc.getFindFirstByCustomerIdMethod = getFindFirstByCustomerIdMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findFirstByCustomerId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("findFirstByCustomerId"))
              .build();
        }
      }
    }
    return getFindFirstByCustomerIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findAllByCustomerId",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdMethod;
    if ((getFindAllByCustomerIdMethod = LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getFindAllByCustomerIdMethod = LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdMethod) == null) {
          LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdMethod = getFindAllByCustomerIdMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findAllByCustomerId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("findAllByCustomerId"))
              .build();
        }
      }
    }
    return getFindAllByCustomerIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdOrderByCreationTimestampDescMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findAllByCustomerIdOrderByCreationTimestampDesc",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdOrderByCreationTimestampDescMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdOrderByCreationTimestampDescMethod;
    if ((getFindAllByCustomerIdOrderByCreationTimestampDescMethod = LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdOrderByCreationTimestampDescMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getFindAllByCustomerIdOrderByCreationTimestampDescMethod = LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdOrderByCreationTimestampDescMethod) == null) {
          LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdOrderByCreationTimestampDescMethod = getFindAllByCustomerIdOrderByCreationTimestampDescMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findAllByCustomerIdOrderByCreationTimestampDesc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("findAllByCustomerIdOrderByCreationTimestampDesc"))
              .build();
        }
      }
    }
    return getFindAllByCustomerIdOrderByCreationTimestampDescMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdAndLockEventTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findAllByCustomerIdAndLockEventType",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdAndLockEventTypeMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getFindAllByCustomerIdAndLockEventTypeMethod;
    if ((getFindAllByCustomerIdAndLockEventTypeMethod = LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdAndLockEventTypeMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getFindAllByCustomerIdAndLockEventTypeMethod = LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdAndLockEventTypeMethod) == null) {
          LockingGridRepositoryServiceGrpc.getFindAllByCustomerIdAndLockEventTypeMethod = getFindAllByCustomerIdAndLockEventTypeMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findAllByCustomerIdAndLockEventType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("findAllByCustomerIdAndLockEventType"))
              .build();
        }
      }
    }
    return getFindAllByCustomerIdAndLockEventTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveAndFlushMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "saveAndFlush",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveAndFlushMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveAndFlushMethod;
    if ((getSaveAndFlushMethod = LockingGridRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getSaveAndFlushMethod = LockingGridRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
          LockingGridRepositoryServiceGrpc.getSaveAndFlushMethod = getSaveAndFlushMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "saveAndFlush"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("saveAndFlush"))
              .build();
        }
      }
    }
    return getSaveAndFlushMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getDeleteAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "deleteAll",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getDeleteAllMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getDeleteAllMethod;
    if ((getDeleteAllMethod = LockingGridRepositoryServiceGrpc.getDeleteAllMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getDeleteAllMethod = LockingGridRepositoryServiceGrpc.getDeleteAllMethod) == null) {
          LockingGridRepositoryServiceGrpc.getDeleteAllMethod = getDeleteAllMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "deleteAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("deleteAll"))
              .build();
        }
      }
    }
    return getDeleteAllMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "save",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveMethod;
    if ((getSaveMethod = LockingGridRepositoryServiceGrpc.getSaveMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getSaveMethod = LockingGridRepositoryServiceGrpc.getSaveMethod) == null) {
          LockingGridRepositoryServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "saveAll",
      requestType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
      com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveAllMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> getSaveAllMethod;
    if ((getSaveAllMethod = LockingGridRepositoryServiceGrpc.getSaveAllMethod) == null) {
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        if ((getSaveAllMethod = LockingGridRepositoryServiceGrpc.getSaveAllMethod) == null) {
          LockingGridRepositoryServiceGrpc.getSaveAllMethod = getSaveAllMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest, com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "saveAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridRepositoryServiceMethodDescriptorSupplier("saveAll"))
              .build();
        }
      }
    }
    return getSaveAllMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LockingGridRepositoryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LockingGridRepositoryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LockingGridRepositoryServiceStub>() {
        @java.lang.Override
        public LockingGridRepositoryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LockingGridRepositoryServiceStub(channel, callOptions);
        }
      };
    return LockingGridRepositoryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LockingGridRepositoryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LockingGridRepositoryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LockingGridRepositoryServiceBlockingStub>() {
        @java.lang.Override
        public LockingGridRepositoryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LockingGridRepositoryServiceBlockingStub(channel, callOptions);
        }
      };
    return LockingGridRepositoryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LockingGridRepositoryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LockingGridRepositoryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LockingGridRepositoryServiceFutureStub>() {
        @java.lang.Override
        public LockingGridRepositoryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LockingGridRepositoryServiceFutureStub(channel, callOptions);
        }
      };
    return LockingGridRepositoryServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void findFirstByCustomerId(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindFirstByCustomerIdMethod(), responseObserver);
    }

    /**
     */
    default void findAllByCustomerId(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindAllByCustomerIdMethod(), responseObserver);
    }

    /**
     */
    default void findAllByCustomerIdOrderByCreationTimestampDesc(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindAllByCustomerIdOrderByCreationTimestampDescMethod(), responseObserver);
    }

    /**
     */
    default void findAllByCustomerIdAndLockEventType(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindAllByCustomerIdAndLockEventTypeMethod(), responseObserver);
    }

    /**
     */
    default void saveAndFlush(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveAndFlushMethod(), responseObserver);
    }

    /**
     */
    default void deleteAll(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAllMethod(), responseObserver);
    }

    /**
     */
    default void save(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     */
    default void saveAll(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveAllMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service LockingGridRepositoryService.
   */
  public static abstract class LockingGridRepositoryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return LockingGridRepositoryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service LockingGridRepositoryService.
   */
  public static final class LockingGridRepositoryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<LockingGridRepositoryServiceStub> {
    private LockingGridRepositoryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LockingGridRepositoryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LockingGridRepositoryServiceStub(channel, callOptions);
    }

    /**
     */
    public void findFirstByCustomerId(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindFirstByCustomerIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findAllByCustomerId(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindAllByCustomerIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findAllByCustomerIdOrderByCreationTimestampDesc(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindAllByCustomerIdOrderByCreationTimestampDescMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findAllByCustomerIdAndLockEventType(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindAllByCustomerIdAndLockEventTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveAndFlush(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteAll(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAllMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void save(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveAll(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveAllMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service LockingGridRepositoryService.
   */
  public static final class LockingGridRepositoryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<LockingGridRepositoryServiceBlockingStub> {
    private LockingGridRepositoryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LockingGridRepositoryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LockingGridRepositoryServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse findFirstByCustomerId(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindFirstByCustomerIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse findAllByCustomerId(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindAllByCustomerIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse findAllByCustomerIdOrderByCreationTimestampDesc(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindAllByCustomerIdOrderByCreationTimestampDescMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse findAllByCustomerIdAndLockEventType(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindAllByCustomerIdAndLockEventTypeMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse saveAndFlush(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveAndFlushMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse deleteAll(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAllMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse save(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse saveAll(com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveAllMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LockingGridRepositoryService.
   */
  public static final class LockingGridRepositoryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<LockingGridRepositoryServiceFutureStub> {
    private LockingGridRepositoryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LockingGridRepositoryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LockingGridRepositoryServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> findFirstByCustomerId(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindFirstByCustomerIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> findAllByCustomerId(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindAllByCustomerIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> findAllByCustomerIdOrderByCreationTimestampDesc(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindAllByCustomerIdOrderByCreationTimestampDescMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> findAllByCustomerIdAndLockEventType(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindAllByCustomerIdAndLockEventTypeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> saveAndFlush(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> deleteAll(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAllMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> save(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse> saveAll(
        com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveAllMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_FIRST_BY_CUSTOMER_ID = 0;
  private static final int METHODID_FIND_ALL_BY_CUSTOMER_ID = 1;
  private static final int METHODID_FIND_ALL_BY_CUSTOMER_ID_ORDER_BY_CREATION_TIMESTAMP_DESC = 2;
  private static final int METHODID_FIND_ALL_BY_CUSTOMER_ID_AND_LOCK_EVENT_TYPE = 3;
  private static final int METHODID_SAVE_AND_FLUSH = 4;
  private static final int METHODID_DELETE_ALL = 5;
  private static final int METHODID_SAVE = 6;
  private static final int METHODID_SAVE_ALL = 7;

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
        case METHODID_FIND_FIRST_BY_CUSTOMER_ID:
          serviceImpl.findFirstByCustomerId((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
          break;
        case METHODID_FIND_ALL_BY_CUSTOMER_ID:
          serviceImpl.findAllByCustomerId((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
          break;
        case METHODID_FIND_ALL_BY_CUSTOMER_ID_ORDER_BY_CREATION_TIMESTAMP_DESC:
          serviceImpl.findAllByCustomerIdOrderByCreationTimestampDesc((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
          break;
        case METHODID_FIND_ALL_BY_CUSTOMER_ID_AND_LOCK_EVENT_TYPE:
          serviceImpl.findAllByCustomerIdAndLockEventType((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
          break;
        case METHODID_SAVE_AND_FLUSH:
          serviceImpl.saveAndFlush((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
          break;
        case METHODID_DELETE_ALL:
          serviceImpl.deleteAll((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
          break;
        case METHODID_SAVE:
          serviceImpl.save((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
          break;
        case METHODID_SAVE_ALL:
          serviceImpl.saveAll((com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>) responseObserver);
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
          getFindFirstByCustomerIdMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_FIND_FIRST_BY_CUSTOMER_ID)))
        .addMethod(
          getFindAllByCustomerIdMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_FIND_ALL_BY_CUSTOMER_ID)))
        .addMethod(
          getFindAllByCustomerIdOrderByCreationTimestampDescMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_FIND_ALL_BY_CUSTOMER_ID_ORDER_BY_CREATION_TIMESTAMP_DESC)))
        .addMethod(
          getFindAllByCustomerIdAndLockEventTypeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_FIND_ALL_BY_CUSTOMER_ID_AND_LOCK_EVENT_TYPE)))
        .addMethod(
          getSaveAndFlushMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_SAVE_AND_FLUSH)))
        .addMethod(
          getDeleteAllMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_DELETE_ALL)))
        .addMethod(
          getSaveMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_SAVE)))
        .addMethod(
          getSaveAllMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridRequest,
              com.finnomo.mw.grpc.config.LockingGridService.LockingGridResponse>(
                service, METHODID_SAVE_ALL)))
        .build();
  }

  private static abstract class LockingGridRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LockingGridRepositoryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.LockingGridService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LockingGridRepositoryService");
    }
  }

  private static final class LockingGridRepositoryServiceFileDescriptorSupplier
      extends LockingGridRepositoryServiceBaseDescriptorSupplier {
    LockingGridRepositoryServiceFileDescriptorSupplier() {}
  }

  private static final class LockingGridRepositoryServiceMethodDescriptorSupplier
      extends LockingGridRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    LockingGridRepositoryServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (LockingGridRepositoryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LockingGridRepositoryServiceFileDescriptorSupplier())
              .addMethod(getFindFirstByCustomerIdMethod())
              .addMethod(getFindAllByCustomerIdMethod())
              .addMethod(getFindAllByCustomerIdOrderByCreationTimestampDescMethod())
              .addMethod(getFindAllByCustomerIdAndLockEventTypeMethod())
              .addMethod(getSaveAndFlushMethod())
              .addMethod(getDeleteAllMethod())
              .addMethod(getSaveMethod())
              .addMethod(getSaveAllMethod())
              .build();
        }
      }
    }
    return result;
  }
}
