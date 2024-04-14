package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: NotificationMessageRepositoryService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class NotificationMessageServiceGrpc {

  private NotificationMessageServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.NotificationMessageService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest,
      com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "update",
      requestType = com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest.class,
      responseType = com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest,
      com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> getUpdateMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest, com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> getUpdateMethod;
    if ((getUpdateMethod = NotificationMessageServiceGrpc.getUpdateMethod) == null) {
      synchronized (NotificationMessageServiceGrpc.class) {
        if ((getUpdateMethod = NotificationMessageServiceGrpc.getUpdateMethod) == null) {
          NotificationMessageServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest, com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationMessageServiceMethodDescriptorSupplier("update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest,
      com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByCustomerIdAndTransactionTypeAndStatusAndIsActive",
      requestType = com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest.class,
      responseType = com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest,
      com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest, com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod;
    if ((getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod = NotificationMessageServiceGrpc.getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod) == null) {
      synchronized (NotificationMessageServiceGrpc.class) {
        if ((getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod = NotificationMessageServiceGrpc.getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod) == null) {
          NotificationMessageServiceGrpc.getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod = getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest, com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findByCustomerIdAndTransactionTypeAndStatusAndIsActive"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationMessageServiceMethodDescriptorSupplier("findByCustomerIdAndTransactionTypeAndStatusAndIsActive"))
              .build();
        }
      }
    }
    return getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static NotificationMessageServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationMessageServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationMessageServiceStub>() {
        @java.lang.Override
        public NotificationMessageServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationMessageServiceStub(channel, callOptions);
        }
      };
    return NotificationMessageServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static NotificationMessageServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationMessageServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationMessageServiceBlockingStub>() {
        @java.lang.Override
        public NotificationMessageServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationMessageServiceBlockingStub(channel, callOptions);
        }
      };
    return NotificationMessageServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static NotificationMessageServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationMessageServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationMessageServiceFutureStub>() {
        @java.lang.Override
        public NotificationMessageServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationMessageServiceFutureStub(channel, callOptions);
        }
      };
    return NotificationMessageServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void update(com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     */
    default void findByCustomerIdAndTransactionTypeAndStatusAndIsActive(com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service NotificationMessageService.
   */
  public static abstract class NotificationMessageServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return NotificationMessageServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service NotificationMessageService.
   */
  public static final class NotificationMessageServiceStub
      extends io.grpc.stub.AbstractAsyncStub<NotificationMessageServiceStub> {
    private NotificationMessageServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationMessageServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationMessageServiceStub(channel, callOptions);
    }

    /**
     */
    public void update(com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByCustomerIdAndTransactionTypeAndStatusAndIsActive(com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service NotificationMessageService.
   */
  public static final class NotificationMessageServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<NotificationMessageServiceBlockingStub> {
    private NotificationMessageServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationMessageServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationMessageServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse update(com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse findByCustomerIdAndTransactionTypeAndStatusAndIsActive(com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service NotificationMessageService.
   */
  public static final class NotificationMessageServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<NotificationMessageServiceFutureStub> {
    private NotificationMessageServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationMessageServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationMessageServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> update(
        com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse> findByCustomerIdAndTransactionTypeAndStatusAndIsActive(
        com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_UPDATE = 0;
  private static final int METHODID_FIND_BY_CUSTOMER_ID_AND_TRANSACTION_TYPE_AND_STATUS_AND_IS_ACTIVE = 1;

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
        case METHODID_UPDATE:
          serviceImpl.update((com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_CUSTOMER_ID_AND_TRANSACTION_TYPE_AND_STATUS_AND_IS_ACTIVE:
          serviceImpl.findByCustomerIdAndTransactionTypeAndStatusAndIsActive((com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse>) responseObserver);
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
          getUpdateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest,
              com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse>(
                service, METHODID_UPDATE)))
        .addMethod(
          getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageRequest,
              com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.NotificationMessageResponse>(
                service, METHODID_FIND_BY_CUSTOMER_ID_AND_TRANSACTION_TYPE_AND_STATUS_AND_IS_ACTIVE)))
        .build();
  }

  private static abstract class NotificationMessageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    NotificationMessageServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.NotificationMessageRepositoryService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("NotificationMessageService");
    }
  }

  private static final class NotificationMessageServiceFileDescriptorSupplier
      extends NotificationMessageServiceBaseDescriptorSupplier {
    NotificationMessageServiceFileDescriptorSupplier() {}
  }

  private static final class NotificationMessageServiceMethodDescriptorSupplier
      extends NotificationMessageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    NotificationMessageServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (NotificationMessageServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new NotificationMessageServiceFileDescriptorSupplier())
              .addMethod(getUpdateMethod())
              .addMethod(getFindByCustomerIdAndTransactionTypeAndStatusAndIsActiveMethod())
              .build();
        }
      }
    }
    return result;
  }
}
