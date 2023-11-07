package com.finnomo.mw.grpc.config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(value = "by gRPC proto compiler (version 1.54.1)", comments = "Source: CompleteAtmTxnDispute.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CompleteAtmTxnDisputeServiceGrpc {

	private CompleteAtmTxnDisputeServiceGrpc() {
	}

	public static final String SERVICE_NAME = "com.finnomo.mw.grpc.config.CompleteAtmTxnDisputeService";

	// Static method descriptors that strictly reflect the proto.
	private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> getCompleteAtmTxnDisputeMethod;

	@io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/'
			+ "completeAtmTxnDispute", requestType = com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest.class, responseType = com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
	public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> getCompleteAtmTxnDisputeMethod() {
		io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> getCompleteAtmTxnDisputeMethod;
		if ((getCompleteAtmTxnDisputeMethod = CompleteAtmTxnDisputeServiceGrpc.getCompleteAtmTxnDisputeMethod) == null) {
			synchronized (CompleteAtmTxnDisputeServiceGrpc.class) {
				if ((getCompleteAtmTxnDisputeMethod = CompleteAtmTxnDisputeServiceGrpc.getCompleteAtmTxnDisputeMethod) == null) {
					CompleteAtmTxnDisputeServiceGrpc.getCompleteAtmTxnDisputeMethod = getCompleteAtmTxnDisputeMethod = io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse>newBuilder()
							.setType(io.grpc.MethodDescriptor.MethodType.UNARY)
							.setFullMethodName(generateFullMethodName(SERVICE_NAME, "completeAtmTxnDispute"))
							.setSampledToLocalTracing(true)
							.setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
									com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest
											.getDefaultInstance()))
							.setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
									com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse
											.getDefaultInstance()))
							.setSchemaDescriptor(
									new CompleteAtmTxnDisputeServiceMethodDescriptorSupplier("completeAtmTxnDispute"))
							.build();
				}
			}
		}
		return getCompleteAtmTxnDisputeMethod;
	}

	private static volatile io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> getCompleteAtmComissionPostingMethod;

	@io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/'
			+ "completeAtmComissionPosting", requestType = com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest.class, responseType = com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
	public static io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> getCompleteAtmComissionPostingMethod() {
		io.grpc.MethodDescriptor<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> getCompleteAtmComissionPostingMethod;
		if ((getCompleteAtmComissionPostingMethod = CompleteAtmTxnDisputeServiceGrpc.getCompleteAtmComissionPostingMethod) == null) {
			synchronized (CompleteAtmTxnDisputeServiceGrpc.class) {
				if ((getCompleteAtmComissionPostingMethod = CompleteAtmTxnDisputeServiceGrpc.getCompleteAtmComissionPostingMethod) == null) {
					CompleteAtmTxnDisputeServiceGrpc.getCompleteAtmComissionPostingMethod = getCompleteAtmComissionPostingMethod = io.grpc.MethodDescriptor.<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse>newBuilder()
							.setType(io.grpc.MethodDescriptor.MethodType.UNARY)
							.setFullMethodName(generateFullMethodName(SERVICE_NAME, "completeAtmComissionPosting"))
							.setSampledToLocalTracing(true)
							.setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
									com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest
											.getDefaultInstance()))
							.setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
									com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse
											.getDefaultInstance()))
							.setSchemaDescriptor(new CompleteAtmTxnDisputeServiceMethodDescriptorSupplier(
									"completeAtmComissionPosting"))
							.build();
				}
			}
		}
		return getCompleteAtmComissionPostingMethod;
	}

	/**
	 * Creates a new async stub that supports all call types for the service
	 */
	public static CompleteAtmTxnDisputeServiceStub newStub(io.grpc.Channel channel) {
		io.grpc.stub.AbstractStub.StubFactory<CompleteAtmTxnDisputeServiceStub> factory = new io.grpc.stub.AbstractStub.StubFactory<CompleteAtmTxnDisputeServiceStub>() {
			@java.lang.Override
			public CompleteAtmTxnDisputeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
				return new CompleteAtmTxnDisputeServiceStub(channel, callOptions);
			}
		};
		return CompleteAtmTxnDisputeServiceStub.newStub(factory, channel);
	}

	/**
	 * Creates a new blocking-style stub that supports unary and streaming output
	 * calls on the service
	 */
	public static CompleteAtmTxnDisputeServiceBlockingStub newBlockingStub(io.grpc.Channel channel) {
		io.grpc.stub.AbstractStub.StubFactory<CompleteAtmTxnDisputeServiceBlockingStub> factory = new io.grpc.stub.AbstractStub.StubFactory<CompleteAtmTxnDisputeServiceBlockingStub>() {
			@java.lang.Override
			public CompleteAtmTxnDisputeServiceBlockingStub newStub(io.grpc.Channel channel,
					io.grpc.CallOptions callOptions) {
				return new CompleteAtmTxnDisputeServiceBlockingStub(channel, callOptions);
			}
		};
		return CompleteAtmTxnDisputeServiceBlockingStub.newStub(factory, channel);
	}

	/**
	 * Creates a new ListenableFuture-style stub that supports unary calls on the
	 * service
	 */
	public static CompleteAtmTxnDisputeServiceFutureStub newFutureStub(io.grpc.Channel channel) {
		io.grpc.stub.AbstractStub.StubFactory<CompleteAtmTxnDisputeServiceFutureStub> factory = new io.grpc.stub.AbstractStub.StubFactory<CompleteAtmTxnDisputeServiceFutureStub>() {
			@java.lang.Override
			public CompleteAtmTxnDisputeServiceFutureStub newStub(io.grpc.Channel channel,
					io.grpc.CallOptions callOptions) {
				return new CompleteAtmTxnDisputeServiceFutureStub(channel, callOptions);
			}
		};
		return CompleteAtmTxnDisputeServiceFutureStub.newStub(factory, channel);
	}

	/**
	 */
	public interface AsyncService {

		/**
		 */
		default void completeAtmTxnDispute(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request,
				io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> responseObserver) {
			io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompleteAtmTxnDisputeMethod(), responseObserver);
		}

		/**
		 */
		default void completeAtmComissionPosting(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request,
				io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> responseObserver) {
			io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCompleteAtmComissionPostingMethod(),
					responseObserver);
		}
	}

	/**
	 * Base class for the server implementation of the service
	 * CompleteAtmTxnDisputeService.
	 */
	public static abstract class CompleteAtmTxnDisputeServiceImplBase implements io.grpc.BindableService, AsyncService {

		@java.lang.Override
		public final io.grpc.ServerServiceDefinition bindService() {
			return CompleteAtmTxnDisputeServiceGrpc.bindService(this);
		}
	}

	/**
	 * A stub to allow clients to do asynchronous rpc calls to service
	 * CompleteAtmTxnDisputeService.
	 */
	public static final class CompleteAtmTxnDisputeServiceStub
			extends io.grpc.stub.AbstractAsyncStub<CompleteAtmTxnDisputeServiceStub> {
		private CompleteAtmTxnDisputeServiceStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
			super(channel, callOptions);
		}

		@java.lang.Override
		protected CompleteAtmTxnDisputeServiceStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
			return new CompleteAtmTxnDisputeServiceStub(channel, callOptions);
		}

		/**
		 */
		public void completeAtmTxnDispute(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request,
				io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> responseObserver) {
			io.grpc.stub.ClientCalls.asyncUnaryCall(
					getChannel().newCall(getCompleteAtmTxnDisputeMethod(), getCallOptions()), request,
					responseObserver);
		}

		/**
		 */
		public void completeAtmComissionPosting(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request,
				io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> responseObserver) {
			io.grpc.stub.ClientCalls.asyncUnaryCall(
					getChannel().newCall(getCompleteAtmComissionPostingMethod(), getCallOptions()), request,
					responseObserver);
		}
	}

	/**
	 * A stub to allow clients to do synchronous rpc calls to service
	 * CompleteAtmTxnDisputeService.
	 */
	public static final class CompleteAtmTxnDisputeServiceBlockingStub
			extends io.grpc.stub.AbstractBlockingStub<CompleteAtmTxnDisputeServiceBlockingStub> {
		private CompleteAtmTxnDisputeServiceBlockingStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
			super(channel, callOptions);
		}

		@java.lang.Override
		protected CompleteAtmTxnDisputeServiceBlockingStub build(io.grpc.Channel channel,
				io.grpc.CallOptions callOptions) {
			return new CompleteAtmTxnDisputeServiceBlockingStub(channel, callOptions);
		}

		/**
		 */
		public com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse completeAtmTxnDispute(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request) {
			return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getCompleteAtmTxnDisputeMethod(),
					getCallOptions(), request);
		}

		/**
		 */
		public com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse completeAtmComissionPosting(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request) {
			return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getCompleteAtmComissionPostingMethod(),
					getCallOptions(), request);
		}
	}

	/**
	 * A stub to allow clients to do ListenableFuture-style rpc calls to service
	 * CompleteAtmTxnDisputeService.
	 */
	public static final class CompleteAtmTxnDisputeServiceFutureStub
			extends io.grpc.stub.AbstractFutureStub<CompleteAtmTxnDisputeServiceFutureStub> {
		private CompleteAtmTxnDisputeServiceFutureStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
			super(channel, callOptions);
		}

		@java.lang.Override
		protected CompleteAtmTxnDisputeServiceFutureStub build(io.grpc.Channel channel,
				io.grpc.CallOptions callOptions) {
			return new CompleteAtmTxnDisputeServiceFutureStub(channel, callOptions);
		}

		/**
		 */
		public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> completeAtmTxnDispute(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request) {
			return io.grpc.stub.ClientCalls
					.futureUnaryCall(getChannel().newCall(getCompleteAtmTxnDisputeMethod(), getCallOptions()), request);
		}

		/**
		 */
		public com.google.common.util.concurrent.ListenableFuture<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse> completeAtmComissionPosting(
				com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest request) {
			return io.grpc.stub.ClientCalls.futureUnaryCall(
					getChannel().newCall(getCompleteAtmComissionPostingMethod(), getCallOptions()), request);
		}
	}

	private static final int METHODID_COMPLETE_ATM_TXN_DISPUTE = 0;
	private static final int METHODID_COMPLETE_ATM_COMISSION_POSTING = 1;

	private static final class MethodHandlers<Req, Resp> implements io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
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
			case METHODID_COMPLETE_ATM_TXN_DISPUTE:
				serviceImpl.completeAtmTxnDispute(
						(com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest) request,
						(io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse>) responseObserver);
				break;
			case METHODID_COMPLETE_ATM_COMISSION_POSTING:
				serviceImpl.completeAtmComissionPosting(
						(com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest) request,
						(io.grpc.stub.StreamObserver<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse>) responseObserver);
				break;
			default:
				throw new AssertionError();
			}
		}

		@java.lang.Override
		@java.lang.SuppressWarnings("unchecked")
		public io.grpc.stub.StreamObserver<Req> invoke(io.grpc.stub.StreamObserver<Resp> responseObserver) {
			switch (methodId) {
			default:
				throw new AssertionError();
			}
		}
	}

	public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
		return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
				.addMethod(getCompleteAtmTxnDisputeMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(
						new MethodHandlers<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse>(
								service, METHODID_COMPLETE_ATM_TXN_DISPUTE)))
				.addMethod(getCompleteAtmComissionPostingMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(
						new MethodHandlers<com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeRequest, com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.CompleteAtmTxnDisputeResponse>(
								service, METHODID_COMPLETE_ATM_COMISSION_POSTING)))
				.build();
	}

	private static abstract class CompleteAtmTxnDisputeServiceBaseDescriptorSupplier
			implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
		CompleteAtmTxnDisputeServiceBaseDescriptorSupplier() {
		}

		@java.lang.Override
		public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
			return com.finnomo.mw.grpc.config.CompleteAtmTxnDispute.getDescriptor();
		}

		@java.lang.Override
		public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
			return getFileDescriptor().findServiceByName("CompleteAtmTxnDisputeService");
		}
	}

	private static final class CompleteAtmTxnDisputeServiceFileDescriptorSupplier
			extends CompleteAtmTxnDisputeServiceBaseDescriptorSupplier {
		CompleteAtmTxnDisputeServiceFileDescriptorSupplier() {
		}
	}

	private static final class CompleteAtmTxnDisputeServiceMethodDescriptorSupplier
			extends CompleteAtmTxnDisputeServiceBaseDescriptorSupplier
			implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
		private final String methodName;

		CompleteAtmTxnDisputeServiceMethodDescriptorSupplier(String methodName) {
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
			synchronized (CompleteAtmTxnDisputeServiceGrpc.class) {
				result = serviceDescriptor;
				if (result == null) {
					serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
							.setSchemaDescriptor(new CompleteAtmTxnDisputeServiceFileDescriptorSupplier())
							.addMethod(getCompleteAtmTxnDisputeMethod())
							.addMethod(getCompleteAtmComissionPostingMethod()).build();
				}
			}
		}
		return result;
	}
}
