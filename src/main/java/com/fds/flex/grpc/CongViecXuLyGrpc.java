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
    comments = "Source: CongViecXuLy.proto")
public final class CongViecXuLyGrpc {

  private CongViecXuLyGrpc() {}

  public static final String SERVICE_NAME = "CongViecXuLy";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "create",
      requestType = com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest.class,
      responseType = com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse> getCreateMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest, com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse> getCreateMethod;
    if ((getCreateMethod = CongViecXuLyGrpc.getCreateMethod) == null) {
      synchronized (CongViecXuLyGrpc.class) {
        if ((getCreateMethod = CongViecXuLyGrpc.getCreateMethod) == null) {
          CongViecXuLyGrpc.getCreateMethod = getCreateMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest, com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CongViecXuLy", "create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CongViecXuLyMethodDescriptorSupplier("create"))
                  .build();
          }
        }
     }
     return getCreateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CongViecXuLyStub newStub(io.grpc.Channel channel) {
    return new CongViecXuLyStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CongViecXuLyBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new CongViecXuLyBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CongViecXuLyFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new CongViecXuLyFutureStub(channel);
  }

  /**
   */
  public static abstract class CongViecXuLyImplBase implements io.grpc.BindableService {

    /**
     */
    public void create(com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest,
                com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse>(
                  this, METHODID_CREATE)))
          .build();
    }
  }

  /**
   */
  public static final class CongViecXuLyStub extends io.grpc.stub.AbstractStub<CongViecXuLyStub> {
    private CongViecXuLyStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CongViecXuLyStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CongViecXuLyStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CongViecXuLyStub(channel, callOptions);
    }

    /**
     */
    public void create(com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CongViecXuLyBlockingStub extends io.grpc.stub.AbstractStub<CongViecXuLyBlockingStub> {
    private CongViecXuLyBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CongViecXuLyBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CongViecXuLyBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CongViecXuLyBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse create(com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CongViecXuLyFutureStub extends io.grpc.stub.AbstractStub<CongViecXuLyFutureStub> {
    private CongViecXuLyFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CongViecXuLyFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CongViecXuLyFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CongViecXuLyFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse> create(
        com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CongViecXuLyImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CongViecXuLyImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((com.fds.flex.grpc.CongViecXuLyOuterClass.CreateObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CongViecXuLyOuterClass.APIResponse>) responseObserver);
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

  private static abstract class CongViecXuLyBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CongViecXuLyBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.CongViecXuLyOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CongViecXuLy");
    }
  }

  private static final class CongViecXuLyFileDescriptorSupplier
      extends CongViecXuLyBaseDescriptorSupplier {
    CongViecXuLyFileDescriptorSupplier() {}
  }

  private static final class CongViecXuLyMethodDescriptorSupplier
      extends CongViecXuLyBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CongViecXuLyMethodDescriptorSupplier(String methodName) {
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
      synchronized (CongViecXuLyGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CongViecXuLyFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
