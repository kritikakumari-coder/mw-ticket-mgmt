package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: LockingGridAuditRepositoryService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LockingGridAuditRepositoryServiceGrpc {

  private LockingGridAuditRepositoryServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.LockingGridAuditRepositoryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest,
      com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse> getSaveAndFlushMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "saveAndFlush",
      requestType = com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest.class,
      responseType = com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest,
      com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse> getSaveAndFlushMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest, com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse> getSaveAndFlushMethod;
    if ((getSaveAndFlushMethod = LockingGridAuditRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
      synchronized (LockingGridAuditRepositoryServiceGrpc.class) {
        if ((getSaveAndFlushMethod = LockingGridAuditRepositoryServiceGrpc.getSaveAndFlushMethod) == null) {
          LockingGridAuditRepositoryServiceGrpc.getSaveAndFlushMethod = getSaveAndFlushMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest, com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "saveAndFlush"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LockingGridAuditRepositoryServiceMethodDescriptorSupplier("saveAndFlush"))
              .build();
        }
      }
    }
    return getSaveAndFlushMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LockingGridAuditRepositoryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LockingGridAuditRepositoryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LockingGridAuditRepositoryServiceStub>() {
        @java.lang.Override
        public LockingGridAuditRepositoryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LockingGridAuditRepositoryServiceStub(channel, callOptions);
        }
      };
    return LockingGridAuditRepositoryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LockingGridAuditRepositoryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LockingGridAuditRepositoryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LockingGridAuditRepositoryServiceBlockingStub>() {
        @java.lang.Override
        public LockingGridAuditRepositoryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LockingGridAuditRepositoryServiceBlockingStub(channel, callOptions);
        }
      };
    return LockingGridAuditRepositoryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LockingGridAuditRepositoryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LockingGridAuditRepositoryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LockingGridAuditRepositoryServiceFutureStub>() {
        @java.lang.Override
        public LockingGridAuditRepositoryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LockingGridAuditRepositoryServiceFutureStub(channel, callOptions);
        }
      };
    return LockingGridAuditRepositoryServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void saveAndFlush(com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveAndFlushMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service LockingGridAuditRepositoryService.
   */
  public static abstract class LockingGridAuditRepositoryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return LockingGridAuditRepositoryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service LockingGridAuditRepositoryService.
   */
  public static final class LockingGridAuditRepositoryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<LockingGridAuditRepositoryServiceStub> {
    private LockingGridAuditRepositoryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LockingGridAuditRepositoryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LockingGridAuditRepositoryServiceStub(channel, callOptions);
    }

    /**
     */
    public void saveAndFlush(com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service LockingGridAuditRepositoryService.
   */
  public static final class LockingGridAuditRepositoryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<LockingGridAuditRepositoryServiceBlockingStub> {
    private LockingGridAuditRepositoryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LockingGridAuditRepositoryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LockingGridAuditRepositoryServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse saveAndFlush(com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveAndFlushMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service LockingGridAuditRepositoryService.
   */
  public static final class LockingGridAuditRepositoryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<LockingGridAuditRepositoryServiceFutureStub> {
    private LockingGridAuditRepositoryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LockingGridAuditRepositoryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LockingGridAuditRepositoryServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse> saveAndFlush(
        com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveAndFlushMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SAVE_AND_FLUSH = 0;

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
        case METHODID_SAVE_AND_FLUSH:
          serviceImpl.saveAndFlush((com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse>) responseObserver);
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
          getSaveAndFlushMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditRequest,
              com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.LockingGridAuditResponse>(
                service, METHODID_SAVE_AND_FLUSH)))
        .build();
  }

  private static abstract class LockingGridAuditRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LockingGridAuditRepositoryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.LockingGridAuditRepositoryServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LockingGridAuditRepositoryService");
    }
  }

  private static final class LockingGridAuditRepositoryServiceFileDescriptorSupplier
      extends LockingGridAuditRepositoryServiceBaseDescriptorSupplier {
    LockingGridAuditRepositoryServiceFileDescriptorSupplier() {}
  }

  private static final class LockingGridAuditRepositoryServiceMethodDescriptorSupplier
      extends LockingGridAuditRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    LockingGridAuditRepositoryServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (LockingGridAuditRepositoryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LockingGridAuditRepositoryServiceFileDescriptorSupplier())
              .addMethod(getSaveAndFlushMethod())
              .build();
        }
      }
    }
    return result;
  }
}
