package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: UpdateAccountService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserAccountServiceGrpc {

  private UserAccountServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.UserAccountService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest,
      com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse> getPerformUserStatusUpdateActionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "performUserStatusUpdateAction",
      requestType = com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest.class,
      responseType = com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest,
      com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse> getPerformUserStatusUpdateActionMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest, com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse> getPerformUserStatusUpdateActionMethod;
    if ((getPerformUserStatusUpdateActionMethod = UserAccountServiceGrpc.getPerformUserStatusUpdateActionMethod) == null) {
      synchronized (UserAccountServiceGrpc.class) {
        if ((getPerformUserStatusUpdateActionMethod = UserAccountServiceGrpc.getPerformUserStatusUpdateActionMethod) == null) {
          UserAccountServiceGrpc.getPerformUserStatusUpdateActionMethod = getPerformUserStatusUpdateActionMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest, com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "performUserStatusUpdateAction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UserAccountServiceMethodDescriptorSupplier("performUserStatusUpdateAction"))
              .build();
        }
      }
    }
    return getPerformUserStatusUpdateActionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UserAccountServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserAccountServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserAccountServiceStub>() {
        @java.lang.Override
        public UserAccountServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserAccountServiceStub(channel, callOptions);
        }
      };
    return UserAccountServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UserAccountServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserAccountServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserAccountServiceBlockingStub>() {
        @java.lang.Override
        public UserAccountServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserAccountServiceBlockingStub(channel, callOptions);
        }
      };
    return UserAccountServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UserAccountServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserAccountServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserAccountServiceFutureStub>() {
        @java.lang.Override
        public UserAccountServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserAccountServiceFutureStub(channel, callOptions);
        }
      };
    return UserAccountServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void performUserStatusUpdateAction(com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPerformUserStatusUpdateActionMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service UserAccountService.
   */
  public static abstract class UserAccountServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return UserAccountServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service UserAccountService.
   */
  public static final class UserAccountServiceStub
      extends io.grpc.stub.AbstractAsyncStub<UserAccountServiceStub> {
    private UserAccountServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserAccountServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserAccountServiceStub(channel, callOptions);
    }

    /**
     */
    public void performUserStatusUpdateAction(com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPerformUserStatusUpdateActionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service UserAccountService.
   */
  public static final class UserAccountServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<UserAccountServiceBlockingStub> {
    private UserAccountServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserAccountServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserAccountServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse performUserStatusUpdateAction(com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPerformUserStatusUpdateActionMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service UserAccountService.
   */
  public static final class UserAccountServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<UserAccountServiceFutureStub> {
    private UserAccountServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserAccountServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserAccountServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse> performUserStatusUpdateAction(
        com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPerformUserStatusUpdateActionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PERFORM_USER_STATUS_UPDATE_ACTION = 0;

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
        case METHODID_PERFORM_USER_STATUS_UPDATE_ACTION:
          serviceImpl.performUserStatusUpdateAction((com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse>) responseObserver);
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
          getPerformUserStatusUpdateActionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest,
              com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse>(
                service, METHODID_PERFORM_USER_STATUS_UPDATE_ACTION)))
        .build();
  }

  private static abstract class UserAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UserAccountServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.UpdateAccountService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UserAccountService");
    }
  }

  private static final class UserAccountServiceFileDescriptorSupplier
      extends UserAccountServiceBaseDescriptorSupplier {
    UserAccountServiceFileDescriptorSupplier() {}
  }

  private static final class UserAccountServiceMethodDescriptorSupplier
      extends UserAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    UserAccountServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (UserAccountServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UserAccountServiceFileDescriptorSupplier())
              .addMethod(getPerformUserStatusUpdateActionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
