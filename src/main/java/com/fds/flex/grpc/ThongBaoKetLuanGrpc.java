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
    comments = "Source: ThongBaoKetLuan.proto")
public final class ThongBaoKetLuanGrpc {

  private ThongBaoKetLuanGrpc() {}

  public static final String SERVICE_NAME = "ThongBaoKetLuan";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getAddThamChieuHSNVMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addThamChieuHSNV",
      requestType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest.class,
      responseType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getAddThamChieuHSNVMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getAddThamChieuHSNVMethod;
    if ((getAddThamChieuHSNVMethod = ThongBaoKetLuanGrpc.getAddThamChieuHSNVMethod) == null) {
      synchronized (ThongBaoKetLuanGrpc.class) {
        if ((getAddThamChieuHSNVMethod = ThongBaoKetLuanGrpc.getAddThamChieuHSNVMethod) == null) {
          ThongBaoKetLuanGrpc.getAddThamChieuHSNVMethod = getAddThamChieuHSNVMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThongBaoKetLuan", "addThamChieuHSNV"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThongBaoKetLuanMethodDescriptorSupplier("addThamChieuHSNV"))
                  .build();
          }
        }
     }
     return getAddThamChieuHSNVMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getGiayToLuuTruSoFromKLTKTByDoanTKT",
      requestType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod;
    if ((getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = ThongBaoKetLuanGrpc.getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod) == null) {
      synchronized (ThongBaoKetLuanGrpc.class) {
        if ((getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = ThongBaoKetLuanGrpc.getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod) == null) {
          ThongBaoKetLuanGrpc.getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThongBaoKetLuan", "getGiayToLuuTruSoFromKLTKTByDoanTKT"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThongBaoKetLuanMethodDescriptorSupplier("getGiayToLuuTruSoFromKLTKTByDoanTKT"))
                  .build();
          }
        }
     }
     return getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getFilterThongBaoKetLuanByDoiTuongKetLuanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "filterThongBaoKetLuanByDoiTuongKetLuan",
      requestType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getFilterThongBaoKetLuanByDoiTuongKetLuanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getFilterThongBaoKetLuanByDoiTuongKetLuanMethod;
    if ((getFilterThongBaoKetLuanByDoiTuongKetLuanMethod = ThongBaoKetLuanGrpc.getFilterThongBaoKetLuanByDoiTuongKetLuanMethod) == null) {
      synchronized (ThongBaoKetLuanGrpc.class) {
        if ((getFilterThongBaoKetLuanByDoiTuongKetLuanMethod = ThongBaoKetLuanGrpc.getFilterThongBaoKetLuanByDoiTuongKetLuanMethod) == null) {
          ThongBaoKetLuanGrpc.getFilterThongBaoKetLuanByDoiTuongKetLuanMethod = getFilterThongBaoKetLuanByDoiTuongKetLuanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThongBaoKetLuan", "filterThongBaoKetLuanByDoiTuongKetLuan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThongBaoKetLuanMethodDescriptorSupplier("filterThongBaoKetLuanByDoiTuongKetLuan"))
                  .build();
          }
        }
     }
     return getFilterThongBaoKetLuanByDoiTuongKetLuanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest.class,
      responseType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = ThongBaoKetLuanGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (ThongBaoKetLuanGrpc.class) {
        if ((getFindByMaDinhDanhMethod = ThongBaoKetLuanGrpc.getFindByMaDinhDanhMethod) == null) {
          ThongBaoKetLuanGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThongBaoKetLuan", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThongBaoKetLuanMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getCheckPermissionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "checkPermission",
      requestType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest.class,
      responseType = com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest,
      com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getCheckPermissionMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getCheckPermissionMethod;
    if ((getCheckPermissionMethod = ThongBaoKetLuanGrpc.getCheckPermissionMethod) == null) {
      synchronized (ThongBaoKetLuanGrpc.class) {
        if ((getCheckPermissionMethod = ThongBaoKetLuanGrpc.getCheckPermissionMethod) == null) {
          ThongBaoKetLuanGrpc.getCheckPermissionMethod = getCheckPermissionMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest, com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThongBaoKetLuan", "checkPermission"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThongBaoKetLuanMethodDescriptorSupplier("checkPermission"))
                  .build();
          }
        }
     }
     return getCheckPermissionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ThongBaoKetLuanStub newStub(io.grpc.Channel channel) {
    return new ThongBaoKetLuanStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ThongBaoKetLuanBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ThongBaoKetLuanBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ThongBaoKetLuanFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ThongBaoKetLuanFutureStub(channel);
  }

  /**
   */
  public static abstract class ThongBaoKetLuanImplBase implements io.grpc.BindableService {

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddThamChieuHSNVMethod(), responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromKLTKTByDoanTKT(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), responseObserver);
    }

    /**
     */
    public void filterThongBaoKetLuanByDoiTuongKetLuan(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFilterThongBaoKetLuanByDoiTuongKetLuanMethod(), responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void checkPermission(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCheckPermissionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAddThamChieuHSNVMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest,
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>(
                  this, METHODID_ADD_THAM_CHIEU_HSNV)))
          .addMethod(
            getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>(
                  this, METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_KLTKTBY_DOAN_TKT)))
          .addMethod(
            getFilterThongBaoKetLuanByDoiTuongKetLuanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>(
                  this, METHODID_FILTER_THONG_BAO_KET_LUAN_BY_DOI_TUONG_KET_LUAN)))
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest,
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getCheckPermissionMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest,
                com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>(
                  this, METHODID_CHECK_PERMISSION)))
          .build();
    }
  }

  /**
   */
  public static final class ThongBaoKetLuanStub extends io.grpc.stub.AbstractStub<ThongBaoKetLuanStub> {
    private ThongBaoKetLuanStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThongBaoKetLuanStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThongBaoKetLuanStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThongBaoKetLuanStub(channel, callOptions);
    }

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromKLTKTByDoanTKT(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void filterThongBaoKetLuanByDoiTuongKetLuan(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFilterThongBaoKetLuanByDoiTuongKetLuanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void checkPermission(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCheckPermissionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ThongBaoKetLuanBlockingStub extends io.grpc.stub.AbstractStub<ThongBaoKetLuanBlockingStub> {
    private ThongBaoKetLuanBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThongBaoKetLuanBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThongBaoKetLuanBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThongBaoKetLuanBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse addThamChieuHSNV(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddThamChieuHSNVMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse getGiayToLuuTruSoFromKLTKTByDoanTKT(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse filterThongBaoKetLuanByDoiTuongKetLuan(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFilterThongBaoKetLuanByDoiTuongKetLuanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse checkPermission(com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getCheckPermissionMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ThongBaoKetLuanFutureStub extends io.grpc.stub.AbstractStub<ThongBaoKetLuanFutureStub> {
    private ThongBaoKetLuanFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThongBaoKetLuanFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThongBaoKetLuanFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThongBaoKetLuanFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> addThamChieuHSNV(
        com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> getGiayToLuuTruSoFromKLTKTByDoanTKT(
        com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> filterThongBaoKetLuanByDoiTuongKetLuan(
        com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFilterThongBaoKetLuanByDoiTuongKetLuanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse> checkPermission(
        com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCheckPermissionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ADD_THAM_CHIEU_HSNV = 0;
  private static final int METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_KLTKTBY_DOAN_TKT = 1;
  private static final int METHODID_FILTER_THONG_BAO_KET_LUAN_BY_DOI_TUONG_KET_LUAN = 2;
  private static final int METHODID_FIND_BY_MA_DINH_DANH = 3;
  private static final int METHODID_CHECK_PERMISSION = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ThongBaoKetLuanImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ThongBaoKetLuanImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ADD_THAM_CHIEU_HSNV:
          serviceImpl.addThamChieuHSNV((com.fds.flex.grpc.ThongBaoKetLuanOuterClass.ThamChieuHSNVRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_KLTKTBY_DOAN_TKT:
          serviceImpl.getGiayToLuuTruSoFromKLTKTByDoanTKT((com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FILTER_THONG_BAO_KET_LUAN_BY_DOI_TUONG_KET_LUAN:
          serviceImpl.filterThongBaoKetLuanByDoiTuongKetLuan((com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CHECK_PERMISSION:
          serviceImpl.checkPermission((com.fds.flex.grpc.ThongBaoKetLuanOuterClass.MDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThongBaoKetLuanOuterClass.APIResponse>) responseObserver);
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

  private static abstract class ThongBaoKetLuanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ThongBaoKetLuanBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.ThongBaoKetLuanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ThongBaoKetLuan");
    }
  }

  private static final class ThongBaoKetLuanFileDescriptorSupplier
      extends ThongBaoKetLuanBaseDescriptorSupplier {
    ThongBaoKetLuanFileDescriptorSupplier() {}
  }

  private static final class ThongBaoKetLuanMethodDescriptorSupplier
      extends ThongBaoKetLuanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ThongBaoKetLuanMethodDescriptorSupplier(String methodName) {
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
      synchronized (ThongBaoKetLuanGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ThongBaoKetLuanFileDescriptorSupplier())
              .addMethod(getAddThamChieuHSNVMethod())
              .addMethod(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod())
              .addMethod(getFilterThongBaoKetLuanByDoiTuongKetLuanMethod())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getCheckPermissionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
