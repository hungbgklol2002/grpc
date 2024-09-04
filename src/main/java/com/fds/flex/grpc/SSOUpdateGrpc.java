package com.fds.flex.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.15.0)",
    comments = "Source: SSOUpdate.proto")
public final class SSOUpdateGrpc {

  private SSOUpdateGrpc() {}

  public static final String SERVICE_NAME = "SSOUpdate";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest,
      com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse> getUpdateTimeoutAccessTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateTimeoutAccessToken",
      requestType = com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest.class,
      responseType = com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest,
      com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse> getUpdateTimeoutAccessTokenMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest, com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse> getUpdateTimeoutAccessTokenMethod;
    if ((getUpdateTimeoutAccessTokenMethod = SSOUpdateGrpc.getUpdateTimeoutAccessTokenMethod) == null) {
      synchronized (SSOUpdateGrpc.class) {
        if ((getUpdateTimeoutAccessTokenMethod = SSOUpdateGrpc.getUpdateTimeoutAccessTokenMethod) == null) {
          SSOUpdateGrpc.getUpdateTimeoutAccessTokenMethod = getUpdateTimeoutAccessTokenMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest, com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "SSOUpdate", "updateTimeoutAccessToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new SSOUpdateMethodDescriptorSupplier("updateTimeoutAccessToken"))
                  .build();
          }
        }
     }
     return getUpdateTimeoutAccessTokenMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SSOUpdateStub newStub(io.grpc.Channel channel) {
    return new SSOUpdateStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SSOUpdateBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new SSOUpdateBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SSOUpdateFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new SSOUpdateFutureStub(channel);
  }

  /**
   */
  public static abstract class SSOUpdateImplBase implements io.grpc.BindableService {

    /**
     */
    public void updateTimeoutAccessToken(com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateTimeoutAccessTokenMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getUpdateTimeoutAccessTokenMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest,
                com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse>(
                  this, METHODID_UPDATE_TIMEOUT_ACCESS_TOKEN)))
          .build();
    }
  }

  /**
   */
  public static final class SSOUpdateStub extends io.grpc.stub.AbstractStub<SSOUpdateStub> {
    private SSOUpdateStub(io.grpc.Channel channel) {
      super(channel);
    }

    private SSOUpdateStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SSOUpdateStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new SSOUpdateStub(channel, callOptions);
    }

    /**
     */
    public void updateTimeoutAccessToken(com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateTimeoutAccessTokenMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SSOUpdateBlockingStub extends io.grpc.stub.AbstractStub<SSOUpdateBlockingStub> {
    private SSOUpdateBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private SSOUpdateBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SSOUpdateBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new SSOUpdateBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse updateTimeoutAccessToken(com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateTimeoutAccessTokenMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SSOUpdateFutureStub extends io.grpc.stub.AbstractStub<SSOUpdateFutureStub> {
    private SSOUpdateFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private SSOUpdateFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SSOUpdateFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new SSOUpdateFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse> updateTimeoutAccessToken(
        com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateTimeoutAccessTokenMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_UPDATE_TIMEOUT_ACCESS_TOKEN = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SSOUpdateImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SSOUpdateImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_UPDATE_TIMEOUT_ACCESS_TOKEN:
          serviceImpl.updateTimeoutAccessToken((com.fds.flex.grpc.SSOUpdateOuterClass.TimeoutAccessTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.SSOUpdateOuterClass.APIResponse>) responseObserver);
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

  private static abstract class SSOUpdateBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SSOUpdateBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.SSOUpdateOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SSOUpdate");
    }
  }

  private static final class SSOUpdateFileDescriptorSupplier
      extends SSOUpdateBaseDescriptorSupplier {
    SSOUpdateFileDescriptorSupplier() {}
  }

  private static final class SSOUpdateMethodDescriptorSupplier
      extends SSOUpdateBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SSOUpdateMethodDescriptorSupplier(String methodName) {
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
      synchronized (SSOUpdateGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SSOUpdateFileDescriptorSupplier())
              .addMethod(getUpdateTimeoutAccessTokenMethod())
              .build();
        }
      }
    }
    return result;
  }
}
