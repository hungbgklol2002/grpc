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
    comments = "Source: TruyCapTaiNguyen.proto")
public final class TruyCapTaiNguyenGrpc {

  private TruyCapTaiNguyenGrpc() {}

  public static final String SERVICE_NAME = "TruyCapTaiNguyen";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getTaoTruyCapTaiNguyenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "taoTruyCapTaiNguyen",
      requestType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest.class,
      responseType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getTaoTruyCapTaiNguyenMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getTaoTruyCapTaiNguyenMethod;
    if ((getTaoTruyCapTaiNguyenMethod = TruyCapTaiNguyenGrpc.getTaoTruyCapTaiNguyenMethod) == null) {
      synchronized (TruyCapTaiNguyenGrpc.class) {
        if ((getTaoTruyCapTaiNguyenMethod = TruyCapTaiNguyenGrpc.getTaoTruyCapTaiNguyenMethod) == null) {
          TruyCapTaiNguyenGrpc.getTaoTruyCapTaiNguyenMethod = getTaoTruyCapTaiNguyenMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TruyCapTaiNguyen", "taoTruyCapTaiNguyen"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TruyCapTaiNguyenMethodDescriptorSupplier("taoTruyCapTaiNguyen"))
                  .build();
          }
        }
     }
     return getTaoTruyCapTaiNguyenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogDangNhapMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ghiLogDangNhap",
      requestType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest.class,
      responseType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogDangNhapMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogDangNhapMethod;
    if ((getGhiLogDangNhapMethod = TruyCapTaiNguyenGrpc.getGhiLogDangNhapMethod) == null) {
      synchronized (TruyCapTaiNguyenGrpc.class) {
        if ((getGhiLogDangNhapMethod = TruyCapTaiNguyenGrpc.getGhiLogDangNhapMethod) == null) {
          TruyCapTaiNguyenGrpc.getGhiLogDangNhapMethod = getGhiLogDangNhapMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TruyCapTaiNguyen", "ghiLogDangNhap"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TruyCapTaiNguyenMethodDescriptorSupplier("ghiLogDangNhap"))
                  .build();
          }
        }
     }
     return getGhiLogDangNhapMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogDangXuatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ghiLogDangXuat",
      requestType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest.class,
      responseType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogDangXuatMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogDangXuatMethod;
    if ((getGhiLogDangXuatMethod = TruyCapTaiNguyenGrpc.getGhiLogDangXuatMethod) == null) {
      synchronized (TruyCapTaiNguyenGrpc.class) {
        if ((getGhiLogDangXuatMethod = TruyCapTaiNguyenGrpc.getGhiLogDangXuatMethod) == null) {
          TruyCapTaiNguyenGrpc.getGhiLogDangXuatMethod = getGhiLogDangXuatMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TruyCapTaiNguyen", "ghiLogDangXuat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TruyCapTaiNguyenMethodDescriptorSupplier("ghiLogDangXuat"))
                  .build();
          }
        }
     }
     return getGhiLogDangXuatMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogTruyCapMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ghiLogTruyCap",
      requestType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest.class,
      responseType = com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest,
      com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogTruyCapMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> getGhiLogTruyCapMethod;
    if ((getGhiLogTruyCapMethod = TruyCapTaiNguyenGrpc.getGhiLogTruyCapMethod) == null) {
      synchronized (TruyCapTaiNguyenGrpc.class) {
        if ((getGhiLogTruyCapMethod = TruyCapTaiNguyenGrpc.getGhiLogTruyCapMethod) == null) {
          TruyCapTaiNguyenGrpc.getGhiLogTruyCapMethod = getGhiLogTruyCapMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest, com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TruyCapTaiNguyen", "ghiLogTruyCap"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TruyCapTaiNguyenMethodDescriptorSupplier("ghiLogTruyCap"))
                  .build();
          }
        }
     }
     return getGhiLogTruyCapMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TruyCapTaiNguyenStub newStub(io.grpc.Channel channel) {
    return new TruyCapTaiNguyenStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TruyCapTaiNguyenBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new TruyCapTaiNguyenBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TruyCapTaiNguyenFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new TruyCapTaiNguyenFutureStub(channel);
  }

  /**
   */
  public static abstract class TruyCapTaiNguyenImplBase implements io.grpc.BindableService {

    /**
     */
    public void taoTruyCapTaiNguyen(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getTaoTruyCapTaiNguyenMethod(), responseObserver);
    }

    /**
     */
    public void ghiLogDangNhap(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGhiLogDangNhapMethod(), responseObserver);
    }

    /**
     */
    public void ghiLogDangXuat(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGhiLogDangXuatMethod(), responseObserver);
    }

    /**
     */
    public void ghiLogTruyCap(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGhiLogTruyCapMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getTaoTruyCapTaiNguyenMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest,
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>(
                  this, METHODID_TAO_TRUY_CAP_TAI_NGUYEN)))
          .addMethod(
            getGhiLogDangNhapMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest,
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>(
                  this, METHODID_GHI_LOG_DANG_NHAP)))
          .addMethod(
            getGhiLogDangXuatMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest,
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>(
                  this, METHODID_GHI_LOG_DANG_XUAT)))
          .addMethod(
            getGhiLogTruyCapMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest,
                com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>(
                  this, METHODID_GHI_LOG_TRUY_CAP)))
          .build();
    }
  }

  /**
   */
  public static final class TruyCapTaiNguyenStub extends io.grpc.stub.AbstractStub<TruyCapTaiNguyenStub> {
    private TruyCapTaiNguyenStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TruyCapTaiNguyenStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TruyCapTaiNguyenStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TruyCapTaiNguyenStub(channel, callOptions);
    }

    /**
     */
    public void taoTruyCapTaiNguyen(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getTaoTruyCapTaiNguyenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void ghiLogDangNhap(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGhiLogDangNhapMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void ghiLogDangXuat(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGhiLogDangXuatMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void ghiLogTruyCap(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGhiLogTruyCapMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TruyCapTaiNguyenBlockingStub extends io.grpc.stub.AbstractStub<TruyCapTaiNguyenBlockingStub> {
    private TruyCapTaiNguyenBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TruyCapTaiNguyenBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TruyCapTaiNguyenBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TruyCapTaiNguyenBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse taoTruyCapTaiNguyen(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest request) {
      return blockingUnaryCall(
          getChannel(), getTaoTruyCapTaiNguyenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse ghiLogDangNhap(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request) {
      return blockingUnaryCall(
          getChannel(), getGhiLogDangNhapMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse ghiLogDangXuat(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request) {
      return blockingUnaryCall(
          getChannel(), getGhiLogDangXuatMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse ghiLogTruyCap(com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest request) {
      return blockingUnaryCall(
          getChannel(), getGhiLogTruyCapMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TruyCapTaiNguyenFutureStub extends io.grpc.stub.AbstractStub<TruyCapTaiNguyenFutureStub> {
    private TruyCapTaiNguyenFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TruyCapTaiNguyenFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TruyCapTaiNguyenFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TruyCapTaiNguyenFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> taoTruyCapTaiNguyen(
        com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getTaoTruyCapTaiNguyenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> ghiLogDangNhap(
        com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGhiLogDangNhapMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> ghiLogDangXuat(
        com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGhiLogDangXuatMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse> ghiLogTruyCap(
        com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGhiLogTruyCapMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_TAO_TRUY_CAP_TAI_NGUYEN = 0;
  private static final int METHODID_GHI_LOG_DANG_NHAP = 1;
  private static final int METHODID_GHI_LOG_DANG_XUAT = 2;
  private static final int METHODID_GHI_LOG_TRUY_CAP = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TruyCapTaiNguyenImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TruyCapTaiNguyenImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_TAO_TRUY_CAP_TAI_NGUYEN:
          serviceImpl.taoTruyCapTaiNguyen((com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapTaiNguyenRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GHI_LOG_DANG_NHAP:
          serviceImpl.ghiLogDangNhap((com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GHI_LOG_DANG_XUAT:
          serviceImpl.ghiLogDangXuat((com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.NoContentRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GHI_LOG_TRUY_CAP:
          serviceImpl.ghiLogTruyCap((com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.TruyCapRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.APIResponse>) responseObserver);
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

  private static abstract class TruyCapTaiNguyenBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TruyCapTaiNguyenBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.TruyCapTaiNguyenOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TruyCapTaiNguyen");
    }
  }

  private static final class TruyCapTaiNguyenFileDescriptorSupplier
      extends TruyCapTaiNguyenBaseDescriptorSupplier {
    TruyCapTaiNguyenFileDescriptorSupplier() {}
  }

  private static final class TruyCapTaiNguyenMethodDescriptorSupplier
      extends TruyCapTaiNguyenBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TruyCapTaiNguyenMethodDescriptorSupplier(String methodName) {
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
      synchronized (TruyCapTaiNguyenGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TruyCapTaiNguyenFileDescriptorSupplier())
              .addMethod(getTaoTruyCapTaiNguyenMethod())
              .addMethod(getGhiLogDangNhapMethod())
              .addMethod(getGhiLogDangXuatMethod())
              .addMethod(getGhiLogTruyCapMethod())
              .build();
        }
      }
    }
    return result;
  }
}
