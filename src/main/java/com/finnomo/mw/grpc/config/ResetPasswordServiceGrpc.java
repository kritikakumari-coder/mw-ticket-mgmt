package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: ResetPasswordService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ResetPasswordServiceGrpc {

  private ResetPasswordServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.ResetPasswordService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest,
      com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse> getProcessUpdateRequestMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "processUpdateRequest",
      requestType = com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest.class,
      responseType = com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest,
      com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse> getProcessUpdateRequestMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest, com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse> getProcessUpdateRequestMethod;
    if ((getProcessUpdateRequestMethod = ResetPasswordServiceGrpc.getProcessUpdateRequestMethod) == null) {
      synchronized (ResetPasswordServiceGrpc.class) {
        if ((getProcessUpdateRequestMethod = ResetPasswordServiceGrpc.getProcessUpdateRequestMethod) == null) {
          ResetPasswordServiceGrpc.getProcessUpdateRequestMethod = getProcessUpdateRequestMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest, com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "processUpdateRequest"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ResetPasswordServiceMethodDescriptorSupplier("processUpdateRequest"))
              .build();
        }
      }
    }
    return getProcessUpdateRequestMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ResetPasswordServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResetPasswordServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResetPasswordServiceStub>() {
        @java.lang.Override
        public ResetPasswordServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResetPasswordServiceStub(channel, callOptions);
        }
      };
    return ResetPasswordServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ResetPasswordServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResetPasswordServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResetPasswordServiceBlockingStub>() {
        @java.lang.Override
        public ResetPasswordServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResetPasswordServiceBlockingStub(channel, callOptions);
        }
      };
    return ResetPasswordServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ResetPasswordServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResetPasswordServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResetPasswordServiceFutureStub>() {
        @java.lang.Override
        public ResetPasswordServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResetPasswordServiceFutureStub(channel, callOptions);
        }
      };
    return ResetPasswordServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void processUpdateRequest(com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getProcessUpdateRequestMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ResetPasswordService.
   */
  public static abstract class ResetPasswordServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ResetPasswordServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ResetPasswordService.
   */
  public static final class ResetPasswordServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ResetPasswordServiceStub> {
    private ResetPasswordServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResetPasswordServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResetPasswordServiceStub(channel, callOptions);
    }

    /**
     */
    public void processUpdateRequest(com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getProcessUpdateRequestMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ResetPasswordService.
   */
  public static final class ResetPasswordServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ResetPasswordServiceBlockingStub> {
    private ResetPasswordServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResetPasswordServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResetPasswordServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse processUpdateRequest(com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getProcessUpdateRequestMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ResetPasswordService.
   */
  public static final class ResetPasswordServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ResetPasswordServiceFutureStub> {
    private ResetPasswordServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResetPasswordServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResetPasswordServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse> processUpdateRequest(
        com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getProcessUpdateRequestMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PROCESS_UPDATE_REQUEST = 0;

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
        case METHODID_PROCESS_UPDATE_REQUEST:
          serviceImpl.processUpdateRequest((com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse>) responseObserver);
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
          getProcessUpdateRequestMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordRequest,
              com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.ResetPasswordResponse>(
                service, METHODID_PROCESS_UPDATE_REQUEST)))
        .build();
  }

  private static abstract class ResetPasswordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ResetPasswordServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.ResetPasswordServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ResetPasswordService");
    }
  }

  private static final class ResetPasswordServiceFileDescriptorSupplier
      extends ResetPasswordServiceBaseDescriptorSupplier {
    ResetPasswordServiceFileDescriptorSupplier() {}
  }

  private static final class ResetPasswordServiceMethodDescriptorSupplier
      extends ResetPasswordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ResetPasswordServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ResetPasswordServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ResetPasswordServiceFileDescriptorSupplier())
              .addMethod(getProcessUpdateRequestMethod())
              .build();
        }
      }
    }
    return result;
  }
}
