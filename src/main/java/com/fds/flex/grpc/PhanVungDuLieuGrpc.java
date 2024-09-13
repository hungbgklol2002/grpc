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
    comments = "Source: PhanVungDuLieu.proto")
public final class PhanVungDuLieuGrpc {

  private PhanVungDuLieuGrpc() {}

  public static final String SERVICE_NAME = "PhanVungDuLieu";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest,
      com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> getSyncMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "sync",
      requestType = com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest.class,
      responseType = com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest,
      com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> getSyncMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest, com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> getSyncMethod;
    if ((getSyncMethod = PhanVungDuLieuGrpc.getSyncMethod) == null) {
      synchronized (PhanVungDuLieuGrpc.class) {
        if ((getSyncMethod = PhanVungDuLieuGrpc.getSyncMethod) == null) {
          PhanVungDuLieuGrpc.getSyncMethod = getSyncMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest, com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "PhanVungDuLieu", "sync"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new PhanVungDuLieuMethodDescriptorSupplier("sync"))
                  .build();
          }
        }
     }
     return getSyncMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest,
      com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> getGetDanhSachMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getDanhSach",
      requestType = com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest.class,
      responseType = com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest,
      com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> getGetDanhSachMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest, com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> getGetDanhSachMethod;
    if ((getGetDanhSachMethod = PhanVungDuLieuGrpc.getGetDanhSachMethod) == null) {
      synchronized (PhanVungDuLieuGrpc.class) {
        if ((getGetDanhSachMethod = PhanVungDuLieuGrpc.getGetDanhSachMethod) == null) {
          PhanVungDuLieuGrpc.getGetDanhSachMethod = getGetDanhSachMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest, com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "PhanVungDuLieu", "getDanhSach"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new PhanVungDuLieuMethodDescriptorSupplier("getDanhSach"))
                  .build();
          }
        }
     }
     return getGetDanhSachMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PhanVungDuLieuStub newStub(io.grpc.Channel channel) {
    return new PhanVungDuLieuStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PhanVungDuLieuBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new PhanVungDuLieuBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PhanVungDuLieuFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new PhanVungDuLieuFutureStub(channel);
  }

  /**
   */
  public static abstract class PhanVungDuLieuImplBase implements io.grpc.BindableService {

    /**
     */
    public void sync(com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getSyncMethod(), responseObserver);
    }

    /**
     */
    public void getDanhSach(com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetDanhSachMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSyncMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest,
                com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse>(
                  this, METHODID_SYNC)))
          .addMethod(
            getGetDanhSachMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest,
                com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse>(
                  this, METHODID_GET_DANH_SACH)))
          .build();
    }
  }

  /**
   */
  public static final class PhanVungDuLieuStub extends io.grpc.stub.AbstractStub<PhanVungDuLieuStub> {
    private PhanVungDuLieuStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PhanVungDuLieuStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PhanVungDuLieuStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PhanVungDuLieuStub(channel, callOptions);
    }

    /**
     */
    public void sync(com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getSyncMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getDanhSach(com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetDanhSachMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PhanVungDuLieuBlockingStub extends io.grpc.stub.AbstractStub<PhanVungDuLieuBlockingStub> {
    private PhanVungDuLieuBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PhanVungDuLieuBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PhanVungDuLieuBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PhanVungDuLieuBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse sync(com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getSyncMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse getDanhSach(com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetDanhSachMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PhanVungDuLieuFutureStub extends io.grpc.stub.AbstractStub<PhanVungDuLieuFutureStub> {
    private PhanVungDuLieuFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PhanVungDuLieuFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PhanVungDuLieuFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PhanVungDuLieuFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> sync(
        com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getSyncMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse> getDanhSach(
        com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetDanhSachMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SYNC = 0;
  private static final int METHODID_GET_DANH_SACH = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PhanVungDuLieuImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PhanVungDuLieuImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SYNC:
          serviceImpl.sync((com.fds.flex.grpc.PhanVungDuLieuOuterClass.SyncObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_DANH_SACH:
          serviceImpl.getDanhSach((com.fds.flex.grpc.PhanVungDuLieuOuterClass.PLCCRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhanVungDuLieuOuterClass.APIResponse>) responseObserver);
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

  private static abstract class PhanVungDuLieuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PhanVungDuLieuBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.PhanVungDuLieuOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PhanVungDuLieu");
    }
  }

  private static final class PhanVungDuLieuFileDescriptorSupplier
      extends PhanVungDuLieuBaseDescriptorSupplier {
    PhanVungDuLieuFileDescriptorSupplier() {}
  }

  private static final class PhanVungDuLieuMethodDescriptorSupplier
      extends PhanVungDuLieuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PhanVungDuLieuMethodDescriptorSupplier(String methodName) {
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
      synchronized (PhanVungDuLieuGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PhanVungDuLieuFileDescriptorSupplier())
              .addMethod(getSyncMethod())
              .addMethod(getGetDanhSachMethod())
              .build();
        }
      }
    }
    return result;
  }
}
