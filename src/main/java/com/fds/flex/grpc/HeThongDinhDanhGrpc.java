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
    comments = "Source: HeThongDinhDanh.proto")
public final class HeThongDinhDanhGrpc {

  private HeThongDinhDanhGrpc() {}

  public static final String SERVICE_NAME = "HeThongDinhDanh";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest,
      com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse> getFindByTrangThaiDuLieuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByTrangThaiDuLieu",
      requestType = com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest.class,
      responseType = com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest,
      com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse> getFindByTrangThaiDuLieuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest, com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse> getFindByTrangThaiDuLieuMethod;
    if ((getFindByTrangThaiDuLieuMethod = HeThongDinhDanhGrpc.getFindByTrangThaiDuLieuMethod) == null) {
      synchronized (HeThongDinhDanhGrpc.class) {
        if ((getFindByTrangThaiDuLieuMethod = HeThongDinhDanhGrpc.getFindByTrangThaiDuLieuMethod) == null) {
          HeThongDinhDanhGrpc.getFindByTrangThaiDuLieuMethod = getFindByTrangThaiDuLieuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest, com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HeThongDinhDanh", "findByTrangThaiDuLieu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HeThongDinhDanhMethodDescriptorSupplier("findByTrangThaiDuLieu"))
                  .build();
          }
        }
     }
     return getFindByTrangThaiDuLieuMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HeThongDinhDanhStub newStub(io.grpc.Channel channel) {
    return new HeThongDinhDanhStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HeThongDinhDanhBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new HeThongDinhDanhBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HeThongDinhDanhFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new HeThongDinhDanhFutureStub(channel);
  }

  /**
   */
  public static abstract class HeThongDinhDanhImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByTrangThaiDuLieu(com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByTrangThaiDuLieuMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByTrangThaiDuLieuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest,
                com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_TRANG_THAI_DU_LIEU)))
          .build();
    }
  }

  /**
   */
  public static final class HeThongDinhDanhStub extends io.grpc.stub.AbstractStub<HeThongDinhDanhStub> {
    private HeThongDinhDanhStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HeThongDinhDanhStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HeThongDinhDanhStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HeThongDinhDanhStub(channel, callOptions);
    }

    /**
     */
    public void findByTrangThaiDuLieu(com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByTrangThaiDuLieuMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HeThongDinhDanhBlockingStub extends io.grpc.stub.AbstractStub<HeThongDinhDanhBlockingStub> {
    private HeThongDinhDanhBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HeThongDinhDanhBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HeThongDinhDanhBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HeThongDinhDanhBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse findByTrangThaiDuLieu(com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByTrangThaiDuLieuMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HeThongDinhDanhFutureStub extends io.grpc.stub.AbstractStub<HeThongDinhDanhFutureStub> {
    private HeThongDinhDanhFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HeThongDinhDanhFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HeThongDinhDanhFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HeThongDinhDanhFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse> findByTrangThaiDuLieu(
        com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByTrangThaiDuLieuMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_TRANG_THAI_DU_LIEU = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HeThongDinhDanhImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HeThongDinhDanhImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_TRANG_THAI_DU_LIEU:
          serviceImpl.findByTrangThaiDuLieu((com.fds.flex.grpc.HeThongDinhDanhOuterClass.MaMucRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HeThongDinhDanhOuterClass.APIResponse>) responseObserver);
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

  private static abstract class HeThongDinhDanhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HeThongDinhDanhBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.HeThongDinhDanhOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HeThongDinhDanh");
    }
  }

  private static final class HeThongDinhDanhFileDescriptorSupplier
      extends HeThongDinhDanhBaseDescriptorSupplier {
    HeThongDinhDanhFileDescriptorSupplier() {}
  }

  private static final class HeThongDinhDanhMethodDescriptorSupplier
      extends HeThongDinhDanhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HeThongDinhDanhMethodDescriptorSupplier(String methodName) {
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
      synchronized (HeThongDinhDanhGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HeThongDinhDanhFileDescriptorSupplier())
              .addMethod(getFindByTrangThaiDuLieuMethod())
              .build();
        }
      }
    }
    return result;
  }
}
