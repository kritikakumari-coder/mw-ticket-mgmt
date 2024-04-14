package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: ClaimAccountService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ClaimAccountServiceGrpc {

  private ClaimAccountServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.ClaimAccountService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest,
      com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse> getPerformGrpcActionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "performGrpcAction",
      requestType = com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest.class,
      responseType = com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest,
      com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse> getPerformGrpcActionMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest, com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse> getPerformGrpcActionMethod;
    if ((getPerformGrpcActionMethod = ClaimAccountServiceGrpc.getPerformGrpcActionMethod) == null) {
      synchronized (ClaimAccountServiceGrpc.class) {
        if ((getPerformGrpcActionMethod = ClaimAccountServiceGrpc.getPerformGrpcActionMethod) == null) {
          ClaimAccountServiceGrpc.getPerformGrpcActionMethod = getPerformGrpcActionMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest, com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "performGrpcAction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ClaimAccountServiceMethodDescriptorSupplier("performGrpcAction"))
              .build();
        }
      }
    }
    return getPerformGrpcActionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ClaimAccountServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClaimAccountServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClaimAccountServiceStub>() {
        @java.lang.Override
        public ClaimAccountServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClaimAccountServiceStub(channel, callOptions);
        }
      };
    return ClaimAccountServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ClaimAccountServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClaimAccountServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClaimAccountServiceBlockingStub>() {
        @java.lang.Override
        public ClaimAccountServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClaimAccountServiceBlockingStub(channel, callOptions);
        }
      };
    return ClaimAccountServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ClaimAccountServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ClaimAccountServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ClaimAccountServiceFutureStub>() {
        @java.lang.Override
        public ClaimAccountServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ClaimAccountServiceFutureStub(channel, callOptions);
        }
      };
    return ClaimAccountServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void performGrpcAction(com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPerformGrpcActionMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ClaimAccountService.
   */
  public static abstract class ClaimAccountServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ClaimAccountServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ClaimAccountService.
   */
  public static final class ClaimAccountServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ClaimAccountServiceStub> {
    private ClaimAccountServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClaimAccountServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClaimAccountServiceStub(channel, callOptions);
    }

    /**
     */
    public void performGrpcAction(com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPerformGrpcActionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ClaimAccountService.
   */
  public static final class ClaimAccountServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ClaimAccountServiceBlockingStub> {
    private ClaimAccountServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClaimAccountServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClaimAccountServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse performGrpcAction(com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPerformGrpcActionMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ClaimAccountService.
   */
  public static final class ClaimAccountServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ClaimAccountServiceFutureStub> {
    private ClaimAccountServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ClaimAccountServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ClaimAccountServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse> performGrpcAction(
        com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPerformGrpcActionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PERFORM_GRPC_ACTION = 0;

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
        case METHODID_PERFORM_GRPC_ACTION:
          serviceImpl.performGrpcAction((com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse>) responseObserver);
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
          getPerformGrpcActionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountRequest,
              com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.ClaimAccountMessageResponse>(
                service, METHODID_PERFORM_GRPC_ACTION)))
        .build();
  }

  private static abstract class ClaimAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ClaimAccountServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.ClaimAccountServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ClaimAccountService");
    }
  }

  private static final class ClaimAccountServiceFileDescriptorSupplier
      extends ClaimAccountServiceBaseDescriptorSupplier {
    ClaimAccountServiceFileDescriptorSupplier() {}
  }

  private static final class ClaimAccountServiceMethodDescriptorSupplier
      extends ClaimAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ClaimAccountServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ClaimAccountServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ClaimAccountServiceFileDescriptorSupplier())
              .addMethod(getPerformGrpcActionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
