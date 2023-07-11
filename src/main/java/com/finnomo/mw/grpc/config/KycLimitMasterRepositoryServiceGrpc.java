package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.54.1)",
    comments = "Source: KycLimitMasterRepositoryService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class KycLimitMasterRepositoryServiceGrpc {

  private KycLimitMasterRepositoryServiceGrpc() {}

  public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.KycLimitMasterRepositoryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest,
      com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse> getFindByUserTypeAndUserSubTypeAndKycTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByUserTypeAndUserSubTypeAndKycType",
      requestType = com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest.class,
      responseType = com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest,
      com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse> getFindByUserTypeAndUserSubTypeAndKycTypeMethod() {
    io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest, com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse> getFindByUserTypeAndUserSubTypeAndKycTypeMethod;
    if ((getFindByUserTypeAndUserSubTypeAndKycTypeMethod = KycLimitMasterRepositoryServiceGrpc.getFindByUserTypeAndUserSubTypeAndKycTypeMethod) == null) {
      synchronized (KycLimitMasterRepositoryServiceGrpc.class) {
        if ((getFindByUserTypeAndUserSubTypeAndKycTypeMethod = KycLimitMasterRepositoryServiceGrpc.getFindByUserTypeAndUserSubTypeAndKycTypeMethod) == null) {
          KycLimitMasterRepositoryServiceGrpc.getFindByUserTypeAndUserSubTypeAndKycTypeMethod = getFindByUserTypeAndUserSubTypeAndKycTypeMethod =
              io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest, com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "findByUserTypeAndUserSubTypeAndKycType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KycLimitMasterRepositoryServiceMethodDescriptorSupplier("findByUserTypeAndUserSubTypeAndKycType"))
              .build();
        }
      }
    }
    return getFindByUserTypeAndUserSubTypeAndKycTypeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KycLimitMasterRepositoryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KycLimitMasterRepositoryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KycLimitMasterRepositoryServiceStub>() {
        @java.lang.Override
        public KycLimitMasterRepositoryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KycLimitMasterRepositoryServiceStub(channel, callOptions);
        }
      };
    return KycLimitMasterRepositoryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KycLimitMasterRepositoryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KycLimitMasterRepositoryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KycLimitMasterRepositoryServiceBlockingStub>() {
        @java.lang.Override
        public KycLimitMasterRepositoryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KycLimitMasterRepositoryServiceBlockingStub(channel, callOptions);
        }
      };
    return KycLimitMasterRepositoryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KycLimitMasterRepositoryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KycLimitMasterRepositoryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KycLimitMasterRepositoryServiceFutureStub>() {
        @java.lang.Override
        public KycLimitMasterRepositoryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KycLimitMasterRepositoryServiceFutureStub(channel, callOptions);
        }
      };
    return KycLimitMasterRepositoryServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void findByUserTypeAndUserSubTypeAndKycType(com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFindByUserTypeAndUserSubTypeAndKycTypeMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KycLimitMasterRepositoryService.
   */
  public static abstract class KycLimitMasterRepositoryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KycLimitMasterRepositoryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KycLimitMasterRepositoryService.
   */
  public static final class KycLimitMasterRepositoryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KycLimitMasterRepositoryServiceStub> {
    private KycLimitMasterRepositoryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KycLimitMasterRepositoryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KycLimitMasterRepositoryServiceStub(channel, callOptions);
    }

    /**
     */
    public void findByUserTypeAndUserSubTypeAndKycType(com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest request,
        io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFindByUserTypeAndUserSubTypeAndKycTypeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KycLimitMasterRepositoryService.
   */
  public static final class KycLimitMasterRepositoryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KycLimitMasterRepositoryServiceBlockingStub> {
    private KycLimitMasterRepositoryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KycLimitMasterRepositoryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KycLimitMasterRepositoryServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse findByUserTypeAndUserSubTypeAndKycType(com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFindByUserTypeAndUserSubTypeAndKycTypeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KycLimitMasterRepositoryService.
   */
  public static final class KycLimitMasterRepositoryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KycLimitMasterRepositoryServiceFutureStub> {
    private KycLimitMasterRepositoryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KycLimitMasterRepositoryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KycLimitMasterRepositoryServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse> findByUserTypeAndUserSubTypeAndKycType(
        com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFindByUserTypeAndUserSubTypeAndKycTypeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_USER_TYPE_AND_USER_SUB_TYPE_AND_KYC_TYPE = 0;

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
        case METHODID_FIND_BY_USER_TYPE_AND_USER_SUB_TYPE_AND_KYC_TYPE:
          serviceImpl.findByUserTypeAndUserSubTypeAndKycType((com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest) request,
              (io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse>) responseObserver);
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
          getFindByUserTypeAndUserSubTypeAndKycTypeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterRequest,
              com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.KycLimitMasterResponse>(
                service, METHODID_FIND_BY_USER_TYPE_AND_USER_SUB_TYPE_AND_KYC_TYPE)))
        .build();
  }

  private static abstract class KycLimitMasterRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KycLimitMasterRepositoryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.finnomo.mw.grpc.config.KycLimitMasterRepositoryServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KycLimitMasterRepositoryService");
    }
  }

  private static final class KycLimitMasterRepositoryServiceFileDescriptorSupplier
      extends KycLimitMasterRepositoryServiceBaseDescriptorSupplier {
    KycLimitMasterRepositoryServiceFileDescriptorSupplier() {}
  }

  private static final class KycLimitMasterRepositoryServiceMethodDescriptorSupplier
      extends KycLimitMasterRepositoryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    KycLimitMasterRepositoryServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (KycLimitMasterRepositoryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KycLimitMasterRepositoryServiceFileDescriptorSupplier())
              .addMethod(getFindByUserTypeAndUserSubTypeAndKycTypeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
