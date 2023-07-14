package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: DelinkAccountService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DelinkAccountServiceGrpc {

  private DelinkAccountServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.DelinkAccountService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest,
      com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse> getPerformActionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "performAction",
      requestType = com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest.class,
      responseType = com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest,
      com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse> getPerformActionMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest, com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse> getPerformActionMethod;
    if ((getPerformActionMethod = DelinkAccountServiceGrpc.getPerformActionMethod) == null) {
      synchronized (DelinkAccountServiceGrpc.class) {
        if ((getPerformActionMethod = DelinkAccountServiceGrpc.getPerformActionMethod) == null) {
          DelinkAccountServiceGrpc.getPerformActionMethod = getPerformActionMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest, com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "performAction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DelinkAccountServiceMethodDescriptorSupplier("performAction"))
              .build();
        }
      }
    }
    return getPerformActionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DelinkAccountServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DelinkAccountServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DelinkAccountServiceStub>() {
        @java.lang.Override
        public DelinkAccountServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DelinkAccountServiceStub(channel, callOptions);
        }
      };
    return DelinkAccountServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DelinkAccountServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DelinkAccountServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DelinkAccountServiceBlockingStub>() {
        @java.lang.Override
        public DelinkAccountServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DelinkAccountServiceBlockingStub(channel, callOptions);
        }
      };
    return DelinkAccountServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DelinkAccountServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DelinkAccountServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DelinkAccountServiceFutureStub>() {
        @java.lang.Override
        public DelinkAccountServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DelinkAccountServiceFutureStub(channel, callOptions);
        }
      };
    return DelinkAccountServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void performAction(com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPerformActionMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service DelinkAccountService.
   */
  public static abstract class DelinkAccountServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return DelinkAccountServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service DelinkAccountService.
   */
  public static final class DelinkAccountServiceStub
      extends io.grpc.stub.AbstractAsyncStub<DelinkAccountServiceStub> {
    private DelinkAccountServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DelinkAccountServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DelinkAccountServiceStub(channel, callOptions);
    }

    /**
     */
    public void performAction(com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPerformActionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service DelinkAccountService.
   */
  public static final class DelinkAccountServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<DelinkAccountServiceBlockingStub> {
    private DelinkAccountServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DelinkAccountServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DelinkAccountServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse performAction(com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPerformActionMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service DelinkAccountService.
   */
  public static final class DelinkAccountServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<DelinkAccountServiceFutureStub> {
    private DelinkAccountServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DelinkAccountServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DelinkAccountServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse> performAction(
        com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPerformActionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PERFORM_ACTION = 0;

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
        case METHODID_PERFORM_ACTION:
          serviceImpl.performAction((com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse>) responseObserver);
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
          getPerformActionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkRequest,
              com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.DelinkMessageResponse>(
                service, METHODID_PERFORM_ACTION)))
        .build();
  }

  private static abstract class DelinkAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DelinkAccountServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.DelinkAccountServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DelinkAccountService");
    }
  }

  private static final class DelinkAccountServiceFileDescriptorSupplier
      extends DelinkAccountServiceBaseDescriptorSupplier {
    DelinkAccountServiceFileDescriptorSupplier() {}
  }

  private static final class DelinkAccountServiceMethodDescriptorSupplier
      extends DelinkAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DelinkAccountServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DelinkAccountServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DelinkAccountServiceFileDescriptorSupplier())
              .addMethod(getPerformActionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
