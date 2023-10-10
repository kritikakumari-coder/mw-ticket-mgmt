package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: BankPaymentReversalService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ReversalServiceGrpc {

  private ReversalServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.ReversalService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto,
      com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto> getReversalTxnMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "reversalTxn",
      requestType = com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto.class,
      responseType = com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto,
      com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto> getReversalTxnMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto, com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto> getReversalTxnMethod;
    if ((getReversalTxnMethod = ReversalServiceGrpc.getReversalTxnMethod) == null) {
      synchronized (ReversalServiceGrpc.class) {
        if ((getReversalTxnMethod = ReversalServiceGrpc.getReversalTxnMethod) == null) {
          ReversalServiceGrpc.getReversalTxnMethod = getReversalTxnMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto, com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "reversalTxn"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto.getDefaultInstance()))
              .setSchemaDescriptor(new ReversalServiceMethodDescriptorSupplier("reversalTxn"))
              .build();
        }
      }
    }
    return getReversalTxnMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ReversalServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReversalServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReversalServiceStub>() {
        @java.lang.Override
        public ReversalServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReversalServiceStub(channel, callOptions);
        }
      };
    return ReversalServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ReversalServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReversalServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReversalServiceBlockingStub>() {
        @java.lang.Override
        public ReversalServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReversalServiceBlockingStub(channel, callOptions);
        }
      };
    return ReversalServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ReversalServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReversalServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReversalServiceFutureStub>() {
        @java.lang.Override
        public ReversalServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReversalServiceFutureStub(channel, callOptions);
        }
      };
    return ReversalServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void reversalTxn(com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReversalTxnMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ReversalService.
   */
  public static abstract class ReversalServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ReversalServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ReversalService.
   */
  public static final class ReversalServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ReversalServiceStub> {
    private ReversalServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReversalServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReversalServiceStub(channel, callOptions);
    }

    /**
     */
    public void reversalTxn(com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReversalTxnMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ReversalService.
   */
  public static final class ReversalServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ReversalServiceBlockingStub> {
    private ReversalServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReversalServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReversalServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto reversalTxn(com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReversalTxnMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReversalService.
   */
  public static final class ReversalServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ReversalServiceFutureStub> {
    private ReversalServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReversalServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReversalServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto> reversalTxn(
        com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReversalTxnMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_REVERSAL_TXN = 0;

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
        case METHODID_REVERSAL_TXN:
          serviceImpl.reversalTxn((com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto>) responseObserver);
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
          getReversalTxnMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalDto,
              com.finnomo.mw.grpc.config.BankPaymentReversalService.ReversalResponseDto>(
                service, METHODID_REVERSAL_TXN)))
        .build();
  }

  private static abstract class ReversalServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ReversalServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.BankPaymentReversalService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ReversalService");
    }
  }

  private static final class ReversalServiceFileDescriptorSupplier
      extends ReversalServiceBaseDescriptorSupplier {
    ReversalServiceFileDescriptorSupplier() {}
  }

  private static final class ReversalServiceMethodDescriptorSupplier
      extends ReversalServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ReversalServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ReversalServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ReversalServiceFileDescriptorSupplier())
              .addMethod(getReversalTxnMethod())
              .build();
        }
      }
    }
    return result;
  }
}
