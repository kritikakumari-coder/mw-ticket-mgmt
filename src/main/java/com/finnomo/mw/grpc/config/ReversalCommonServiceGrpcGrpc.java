package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: ReversalCommonServiceGrpc.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ReversalCommonServiceGrpcGrpc {

  private ReversalCommonServiceGrpcGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.ReversalCommonServiceGrpc";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest,
      com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse> getCompleteTxnReversalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "completeTxnReversal",
      requestType = com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest.class,
      responseType = com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest,
      com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse> getCompleteTxnReversalMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest, com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse> getCompleteTxnReversalMethod;
    if ((getCompleteTxnReversalMethod = ReversalCommonServiceGrpcGrpc.getCompleteTxnReversalMethod) == null) {
      synchronized (ReversalCommonServiceGrpcGrpc.class) {
        if ((getCompleteTxnReversalMethod = ReversalCommonServiceGrpcGrpc.getCompleteTxnReversalMethod) == null) {
          ReversalCommonServiceGrpcGrpc.getCompleteTxnReversalMethod = getCompleteTxnReversalMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest, com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "completeTxnReversal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReversalCommonServiceGrpcMethodDescriptorSupplier("completeTxnReversal"))
              .build();
        }
      }
    }
    return getCompleteTxnReversalMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ReversalCommonServiceGrpcStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReversalCommonServiceGrpcStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReversalCommonServiceGrpcStub>() {
        @java.lang.Override
        public ReversalCommonServiceGrpcStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReversalCommonServiceGrpcStub(channel, callOptions);
        }
      };
    return ReversalCommonServiceGrpcStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ReversalCommonServiceGrpcBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReversalCommonServiceGrpcBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReversalCommonServiceGrpcBlockingStub>() {
        @java.lang.Override
        public ReversalCommonServiceGrpcBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReversalCommonServiceGrpcBlockingStub(channel, callOptions);
        }
      };
    return ReversalCommonServiceGrpcBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ReversalCommonServiceGrpcFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReversalCommonServiceGrpcFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReversalCommonServiceGrpcFutureStub>() {
        @java.lang.Override
        public ReversalCommonServiceGrpcFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReversalCommonServiceGrpcFutureStub(channel, callOptions);
        }
      };
    return ReversalCommonServiceGrpcFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void completeTxnReversal(com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompleteTxnReversalMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ReversalCommonServiceGrpc.
   */
  public static abstract class ReversalCommonServiceGrpcImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ReversalCommonServiceGrpcGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ReversalCommonServiceGrpc.
   */
  public static final class ReversalCommonServiceGrpcStub
      extends io.grpc.stub.AbstractAsyncStub<ReversalCommonServiceGrpcStub> {
    private ReversalCommonServiceGrpcStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReversalCommonServiceGrpcStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReversalCommonServiceGrpcStub(channel, callOptions);
    }

    /**
     */
    public void completeTxnReversal(com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCompleteTxnReversalMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ReversalCommonServiceGrpc.
   */
  public static final class ReversalCommonServiceGrpcBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ReversalCommonServiceGrpcBlockingStub> {
    private ReversalCommonServiceGrpcBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReversalCommonServiceGrpcBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReversalCommonServiceGrpcBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse completeTxnReversal(com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCompleteTxnReversalMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReversalCommonServiceGrpc.
   */
  public static final class ReversalCommonServiceGrpcFutureStub
      extends io.grpc.stub.AbstractFutureStub<ReversalCommonServiceGrpcFutureStub> {
    private ReversalCommonServiceGrpcFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReversalCommonServiceGrpcFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReversalCommonServiceGrpcFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse> completeTxnReversal(
        com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCompleteTxnReversalMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_COMPLETE_TXN_REVERSAL = 0;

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
        case METHODID_COMPLETE_TXN_REVERSAL:
          serviceImpl.completeTxnReversal((com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse>) responseObserver);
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
          getCompleteTxnReversalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcRequest,
              com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.ReversalCommonServiceGrpcResponse>(
                service, METHODID_COMPLETE_TXN_REVERSAL)))
        .build();
  }

  private static abstract class ReversalCommonServiceGrpcBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ReversalCommonServiceGrpcBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.ReversalCommonServiceGrpcOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ReversalCommonServiceGrpc");
    }
  }

  private static final class ReversalCommonServiceGrpcFileDescriptorSupplier
      extends ReversalCommonServiceGrpcBaseDescriptorSupplier {
    ReversalCommonServiceGrpcFileDescriptorSupplier() {}
  }

  private static final class ReversalCommonServiceGrpcMethodDescriptorSupplier
      extends ReversalCommonServiceGrpcBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ReversalCommonServiceGrpcMethodDescriptorSupplier(String methodName) {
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
      synchronized (ReversalCommonServiceGrpcGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ReversalCommonServiceGrpcFileDescriptorSupplier())
              .addMethod(getCompleteTxnReversalMethod())
              .build();
        }
      }
    }
    return result;
  }
}
