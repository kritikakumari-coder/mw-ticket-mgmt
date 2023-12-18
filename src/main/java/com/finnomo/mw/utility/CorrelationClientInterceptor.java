package com.finnomo.mw.utility;

import static io.grpc.Metadata.ASCII_STRING_MARSHALLER;

import com.finnomo.mw.constants.ApplicationConstants;

import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.ClientInterceptor;
import io.grpc.ForwardingClientCall;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;

public class CorrelationClientInterceptor implements ClientInterceptor {

	private String correlationID;

	public CorrelationClientInterceptor(String correlationID) {
		this.correlationID = correlationID;
	}

	@Override
	 	public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> method,
	  			CallOptions callOptions, Channel next) {
	 		return new ForwardingClientCall.SimpleForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
	 			@Override
	 			public void start(Listener<RespT> responseListener, Metadata headers) {
	 				headers.put(Metadata.Key.of(ApplicationConstants.X_CORRELATION_ID, ASCII_STRING_MARSHALLER),
	 						correlationID);
					super.start(responseListener, headers);
				}
		};
	 }
	
}