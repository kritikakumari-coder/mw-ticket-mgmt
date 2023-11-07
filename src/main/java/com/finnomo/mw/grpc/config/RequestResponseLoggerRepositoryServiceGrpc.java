package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: RequestResponseLoggerRepositoryService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RequestResponseLoggerRepositoryServiceGrpc {

  private RequestResponseLoggerRepositoryServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "save",
      requestType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.class,
      responseType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveMethod;
    if ((getSaveMethod = RequestResponseLoggerRepositoryServiceGrpc.getSaveMethod) == null) {
      synchronized (RequestResponseLoggerRepositoryServiceGrpc.class) {
        if ((getSaveMethod = RequestResponseLoggerRepositoryServiceGrpc.getSaveMethod) == null) {
          RequestResponseLoggerRepositoryServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier("save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "saveAll",
      requestType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.class,
      responseType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveAllMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveAllMethod;
    if ((getSaveAllMethod = RequestResponseLoggerRepositoryServiceGrpc.getSaveAllMethod) == null) {
      synchronized (RequestResponseLoggerRepositoryServiceGrpc.class) {
        if ((getSaveAllMethod = RequestResponseLoggerRepositoryServiceGrpc.getSaveAllMethod) == null) {
          RequestResponseLoggerRepositoryServiceGrpc.getSaveAllMethod = getSaveAllMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "saveAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier("saveAll"))
              .build();
        }
      }
    }
    return getSaveAllMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveAndFlushMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "saveAndFlush",
      requestType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.class,
      responseType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveAndFlushMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getSaveAndFlushMethod;
    if ((getSaveAndFlushMethod = RequestResponseLoggerRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
      synchronized (RequestResponseLoggerRepositoryServiceGrpc.class) {
        if ((getSaveAndFlushMethod = RequestResponseLoggerRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
          RequestResponseLoggerRepositoryServiceGrpc.getSaveAndFlushMethod = getSaveAndFlushMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "saveAndFlush"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier("saveAndFlush"))
              .build();
        }
      }
    }
    return getSaveAndFlushMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel",
      requestType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.class,
      responseType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod;
    if ((getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod = RequestResponseLoggerRepositoryServiceGrpc.getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod) == null) {
      synchronized (RequestResponseLoggerRepositoryServiceGrpc.class) {
        if ((getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod = RequestResponseLoggerRepositoryServiceGrpc.getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod) == null) {
          RequestResponseLoggerRepositoryServiceGrpc.getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod = getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier("findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel"))
              .build();
        }
      }
    }
    return getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindFirstByMessageIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findFirstByMessageId",
      requestType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.class,
      responseType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindFirstByMessageIdMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindFirstByMessageIdMethod;
    if ((getFindFirstByMessageIdMethod = RequestResponseLoggerRepositoryServiceGrpc.getFindFirstByMessageIdMethod) == null) {
      synchronized (RequestResponseLoggerRepositoryServiceGrpc.class) {
        if ((getFindFirstByMessageIdMethod = RequestResponseLoggerRepositoryServiceGrpc.getFindFirstByMessageIdMethod) == null) {
          RequestResponseLoggerRepositoryServiceGrpc.getFindFirstByMessageIdMethod = getFindFirstByMessageIdMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findFirstByMessageId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier("findFirstByMessageId"))
              .build();
        }
      }
    }
    return getFindFirstByMessageIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindFirstByOriginalMessageIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findFirstByOriginalMessageId",
      requestType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.class,
      responseType = com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
      com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindFirstByOriginalMessageIdMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> getFindFirstByOriginalMessageIdMethod;
    if ((getFindFirstByOriginalMessageIdMethod = RequestResponseLoggerRepositoryServiceGrpc.getFindFirstByOriginalMessageIdMethod) == null) {
      synchronized (RequestResponseLoggerRepositoryServiceGrpc.class) {
        if ((getFindFirstByOriginalMessageIdMethod = RequestResponseLoggerRepositoryServiceGrpc.getFindFirstByOriginalMessageIdMethod) == null) {
          RequestResponseLoggerRepositoryServiceGrpc.getFindFirstByOriginalMessageIdMethod = getFindFirstByOriginalMessageIdMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest, com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findFirstByOriginalMessageId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier("findFirstByOriginalMessageId"))
              .build();
        }
      }
    }
    return getFindFirstByOriginalMessageIdMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RequestResponseLoggerRepositoryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RequestResponseLoggerRepositoryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RequestResponseLoggerRepositoryServiceStub>() {
        @java.lang.Override
        public RequestResponseLoggerRepositoryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RequestResponseLoggerRepositoryServiceStub(channel, callOptions);
        }
      };
    return RequestResponseLoggerRepositoryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RequestResponseLoggerRepositoryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RequestResponseLoggerRepositoryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RequestResponseLoggerRepositoryServiceBlockingStub>() {
        @java.lang.Override
        public RequestResponseLoggerRepositoryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RequestResponseLoggerRepositoryServiceBlockingStub(channel, callOptions);
        }
      };
    return RequestResponseLoggerRepositoryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RequestResponseLoggerRepositoryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RequestResponseLoggerRepositoryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RequestResponseLoggerRepositoryServiceFutureStub>() {
        @java.lang.Override
        public RequestResponseLoggerRepositoryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RequestResponseLoggerRepositoryServiceFutureStub(channel, callOptions);
        }
      };
    return RequestResponseLoggerRepositoryServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void save(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     */
    default void saveAll(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveAllMethod(), responseObserver);
    }

    /**
     */
    default void saveAndFlush(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveAndFlushMethod(), responseObserver);
    }

    /**
     */
    default void findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod(), responseObserver);
    }

    /**
     */
    default void findFirstByMessageId(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindFirstByMessageIdMethod(), responseObserver);
    }

    /**
     */
    default void findFirstByOriginalMessageId(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindFirstByOriginalMessageIdMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service RequestResponseLoggerRepositoryService.
   */
  public static abstract class RequestResponseLoggerRepositoryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return RequestResponseLoggerRepositoryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service RequestResponseLoggerRepositoryService.
   */
  public static final class RequestResponseLoggerRepositoryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<RequestResponseLoggerRepositoryServiceStub> {
    private RequestResponseLoggerRepositoryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RequestResponseLoggerRepositoryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RequestResponseLoggerRepositoryServiceStub(channel, callOptions);
    }

    /**
     */
    public void save(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveAll(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveAllMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void saveAndFlush(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findFirstByMessageId(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindFirstByMessageIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findFirstByOriginalMessageId(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindFirstByOriginalMessageIdMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service RequestResponseLoggerRepositoryService.
   */
  public static final class RequestResponseLoggerRepositoryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<RequestResponseLoggerRepositoryServiceBlockingStub> {
    private RequestResponseLoggerRepositoryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RequestResponseLoggerRepositoryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RequestResponseLoggerRepositoryServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse save(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse saveAll(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveAllMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse saveAndFlush(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveAndFlushMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse findFirstByMessageId(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindFirstByMessageIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse findFirstByOriginalMessageId(com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindFirstByOriginalMessageIdMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service RequestResponseLoggerRepositoryService.
   */
  public static final class RequestResponseLoggerRepositoryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<RequestResponseLoggerRepositoryServiceFutureStub> {
    private RequestResponseLoggerRepositoryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RequestResponseLoggerRepositoryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RequestResponseLoggerRepositoryServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> save(
        com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> saveAll(
        com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveAllMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> saveAndFlush(
        com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel(
        com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> findFirstByMessageId(
        com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindFirstByMessageIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse> findFirstByOriginalMessageId(
        com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindFirstByOriginalMessageIdMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SAVE = 0;
  private static final int METHODID_SAVE_ALL = 1;
  private static final int METHODID_SAVE_AND_FLUSH = 2;
  private static final int METHODID_FIND_ALL_BY_IS_SUCCESS_AND_IS_PERMANENTLY_REJECTED_AND_NOTIFICATION_CHANNEL = 3;
  private static final int METHODID_FIND_FIRST_BY_MESSAGE_ID = 4;
  private static final int METHODID_FIND_FIRST_BY_ORIGINAL_MESSAGE_ID = 5;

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
        case METHODID_SAVE:
          serviceImpl.save((com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>) responseObserver);
          break;
        case METHODID_SAVE_ALL:
          serviceImpl.saveAll((com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>) responseObserver);
          break;
        case METHODID_SAVE_AND_FLUSH:
          serviceImpl.saveAndFlush((com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>) responseObserver);
          break;
        case METHODID_FIND_ALL_BY_IS_SUCCESS_AND_IS_PERMANENTLY_REJECTED_AND_NOTIFICATION_CHANNEL:
          serviceImpl.findAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannel((com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>) responseObserver);
          break;
        case METHODID_FIND_FIRST_BY_MESSAGE_ID:
          serviceImpl.findFirstByMessageId((com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>) responseObserver);
          break;
        case METHODID_FIND_FIRST_BY_ORIGINAL_MESSAGE_ID:
          serviceImpl.findFirstByOriginalMessageId((com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>) responseObserver);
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
          getSaveMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>(
                service, METHODID_SAVE)))
        .addMethod(
          getSaveAllMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>(
                service, METHODID_SAVE_ALL)))
        .addMethod(
          getSaveAndFlushMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>(
                service, METHODID_SAVE_AND_FLUSH)))
        .addMethod(
          getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>(
                service, METHODID_FIND_ALL_BY_IS_SUCCESS_AND_IS_PERMANENTLY_REJECTED_AND_NOTIFICATION_CHANNEL)))
        .addMethod(
          getFindFirstByMessageIdMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>(
                service, METHODID_FIND_FIRST_BY_MESSAGE_ID)))
        .addMethod(
          getFindFirstByOriginalMessageIdMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerRequest,
              com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.RequestResponseLoggerResponse>(
                service, METHODID_FIND_FIRST_BY_ORIGINAL_MESSAGE_ID)))
        .build();
  }

  private static abstract class RequestResponseLoggerRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RequestResponseLoggerRepositoryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.RequestResponseLoggerRepositoryServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RequestResponseLoggerRepositoryService");
    }
  }

  private static final class RequestResponseLoggerRepositoryServiceFileDescriptorSupplier
      extends RequestResponseLoggerRepositoryServiceBaseDescriptorSupplier {
    RequestResponseLoggerRepositoryServiceFileDescriptorSupplier() {}
  }

  private static final class RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier
      extends RequestResponseLoggerRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RequestResponseLoggerRepositoryServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RequestResponseLoggerRepositoryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RequestResponseLoggerRepositoryServiceFileDescriptorSupplier())
              .addMethod(getSaveMethod())
              .addMethod(getSaveAllMethod())
              .addMethod(getSaveAndFlushMethod())
              .addMethod(getFindAllByIsSuccessAndIsPermanentlyRejectedAndNotificationChannelMethod())
              .addMethod(getFindFirstByMessageIdMethod())
              .addMethod(getFindFirstByOriginalMessageIdMethod())
              .build();
        }
      }
    }
    return result;
  }
}
