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
    comments = "Source: DuLieuDienTu.proto")
public final class DuLieuDienTuGrpc {

  private DuLieuDienTuGrpc() {}

  public static final String SERVICE_NAME = "DuLieuDienTu";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest,
      com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse> getCreateDuLieuDienTuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createDuLieuDienTu",
      requestType = com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest.class,
      responseType = com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest,
      com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse> getCreateDuLieuDienTuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest, com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse> getCreateDuLieuDienTuMethod;
    if ((getCreateDuLieuDienTuMethod = DuLieuDienTuGrpc.getCreateDuLieuDienTuMethod) == null) {
      synchronized (DuLieuDienTuGrpc.class) {
        if ((getCreateDuLieuDienTuMethod = DuLieuDienTuGrpc.getCreateDuLieuDienTuMethod) == null) {
          DuLieuDienTuGrpc.getCreateDuLieuDienTuMethod = getCreateDuLieuDienTuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest, com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DuLieuDienTu", "createDuLieuDienTu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DuLieuDienTuMethodDescriptorSupplier("createDuLieuDienTu"))
                  .build();
          }
        }
     }
     return getCreateDuLieuDienTuMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DuLieuDienTuStub newStub(io.grpc.Channel channel) {
    return new DuLieuDienTuStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DuLieuDienTuBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new DuLieuDienTuBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DuLieuDienTuFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new DuLieuDienTuFutureStub(channel);
  }

  /**
   */
  public static abstract class DuLieuDienTuImplBase implements io.grpc.BindableService {

    /**
     */
    public void createDuLieuDienTu(com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateDuLieuDienTuMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateDuLieuDienTuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest,
                com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse>(
                  this, METHODID_CREATE_DU_LIEU_DIEN_TU)))
          .build();
    }
  }

  /**
   */
  public static final class DuLieuDienTuStub extends io.grpc.stub.AbstractStub<DuLieuDienTuStub> {
    private DuLieuDienTuStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DuLieuDienTuStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DuLieuDienTuStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DuLieuDienTuStub(channel, callOptions);
    }

    /**
     */
    public void createDuLieuDienTu(com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateDuLieuDienTuMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DuLieuDienTuBlockingStub extends io.grpc.stub.AbstractStub<DuLieuDienTuBlockingStub> {
    private DuLieuDienTuBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DuLieuDienTuBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DuLieuDienTuBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DuLieuDienTuBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse createDuLieuDienTu(com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateDuLieuDienTuMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DuLieuDienTuFutureStub extends io.grpc.stub.AbstractStub<DuLieuDienTuFutureStub> {
    private DuLieuDienTuFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DuLieuDienTuFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DuLieuDienTuFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DuLieuDienTuFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse> createDuLieuDienTu(
        com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateDuLieuDienTuMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_DU_LIEU_DIEN_TU = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DuLieuDienTuImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DuLieuDienTuImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_DU_LIEU_DIEN_TU:
          serviceImpl.createDuLieuDienTu((com.fds.flex.grpc.DuLieuDienTuOuterClass.CreateRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DuLieuDienTuOuterClass.APIResponse>) responseObserver);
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

  private static abstract class DuLieuDienTuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DuLieuDienTuBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.DuLieuDienTuOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DuLieuDienTu");
    }
  }

  private static final class DuLieuDienTuFileDescriptorSupplier
      extends DuLieuDienTuBaseDescriptorSupplier {
    DuLieuDienTuFileDescriptorSupplier() {}
  }

  private static final class DuLieuDienTuMethodDescriptorSupplier
      extends DuLieuDienTuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DuLieuDienTuMethodDescriptorSupplier(String methodName) {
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
      synchronized (DuLieuDienTuGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DuLieuDienTuFileDescriptorSupplier())
              .addMethod(getCreateDuLieuDienTuMethod())
              .build();
        }
      }
    }
    return result;
  }
}
