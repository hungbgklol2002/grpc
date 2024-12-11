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
    comments = "Source: HoatDongThanhTra.proto")
public final class HoatDongThanhTraGrpc {

  private HoatDongThanhTraGrpc() {}

  public static final String SERVICE_NAME = "HoatDongThanhTra";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getAddThamChieuHSNVMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addThamChieuHSNV",
      requestType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest.class,
      responseType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getAddThamChieuHSNVMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getAddThamChieuHSNVMethod;
    if ((getAddThamChieuHSNVMethod = HoatDongThanhTraGrpc.getAddThamChieuHSNVMethod) == null) {
      synchronized (HoatDongThanhTraGrpc.class) {
        if ((getAddThamChieuHSNVMethod = HoatDongThanhTraGrpc.getAddThamChieuHSNVMethod) == null) {
          HoatDongThanhTraGrpc.getAddThamChieuHSNVMethod = getAddThamChieuHSNVMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoatDongThanhTra", "addThamChieuHSNV"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoatDongThanhTraMethodDescriptorSupplier("addThamChieuHSNV"))
                  .build();
          }
        }
     }
     return getAddThamChieuHSNVMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromDTKTMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getGiayToLuuTruSoFromDTKT",
      requestType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromDTKTMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromDTKTMethod;
    if ((getGetGiayToLuuTruSoFromDTKTMethod = HoatDongThanhTraGrpc.getGetGiayToLuuTruSoFromDTKTMethod) == null) {
      synchronized (HoatDongThanhTraGrpc.class) {
        if ((getGetGiayToLuuTruSoFromDTKTMethod = HoatDongThanhTraGrpc.getGetGiayToLuuTruSoFromDTKTMethod) == null) {
          HoatDongThanhTraGrpc.getGetGiayToLuuTruSoFromDTKTMethod = getGetGiayToLuuTruSoFromDTKTMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoatDongThanhTra", "getGiayToLuuTruSoFromDTKT"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoatDongThanhTraMethodDescriptorSupplier("getGiayToLuuTruSoFromDTKT"))
                  .build();
          }
        }
     }
     return getGetGiayToLuuTruSoFromDTKTMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getGetHSNVMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getHSNV",
      requestType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getGetHSNVMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getGetHSNVMethod;
    if ((getGetHSNVMethod = HoatDongThanhTraGrpc.getGetHSNVMethod) == null) {
      synchronized (HoatDongThanhTraGrpc.class) {
        if ((getGetHSNVMethod = HoatDongThanhTraGrpc.getGetHSNVMethod) == null) {
          HoatDongThanhTraGrpc.getGetHSNVMethod = getGetHSNVMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoatDongThanhTra", "getHSNV"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoatDongThanhTraMethodDescriptorSupplier("getHSNV"))
                  .build();
          }
        }
     }
     return getGetHSNVMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = HoatDongThanhTraGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (HoatDongThanhTraGrpc.class) {
        if ((getFindByMaDinhDanhMethod = HoatDongThanhTraGrpc.getFindByMaDinhDanhMethod) == null) {
          HoatDongThanhTraGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoatDongThanhTra", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoatDongThanhTraMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getCheckPermissionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "checkPermission",
      requestType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getCheckPermissionMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getCheckPermissionMethod;
    if ((getCheckPermissionMethod = HoatDongThanhTraGrpc.getCheckPermissionMethod) == null) {
      synchronized (HoatDongThanhTraGrpc.class) {
        if ((getCheckPermissionMethod = HoatDongThanhTraGrpc.getCheckPermissionMethod) == null) {
          HoatDongThanhTraGrpc.getCheckPermissionMethod = getCheckPermissionMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoatDongThanhTra", "checkPermission"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoatDongThanhTraMethodDescriptorSupplier("checkPermission"))
                  .build();
          }
        }
     }
     return getCheckPermissionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HoatDongThanhTraStub newStub(io.grpc.Channel channel) {
    return new HoatDongThanhTraStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HoatDongThanhTraBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new HoatDongThanhTraBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HoatDongThanhTraFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new HoatDongThanhTraFutureStub(channel);
  }

  /**
   */
  public static abstract class HoatDongThanhTraImplBase implements io.grpc.BindableService {

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddThamChieuHSNVMethod(), responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromDTKT(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetGiayToLuuTruSoFromDTKTMethod(), responseObserver);
    }

    /**
     */
    public void getHSNV(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetHSNVMethod(), responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void checkPermission(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCheckPermissionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAddThamChieuHSNVMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest,
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>(
                  this, METHODID_ADD_THAM_CHIEU_HSNV)))
          .addMethod(
            getGetGiayToLuuTruSoFromDTKTMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>(
                  this, METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_DTKT)))
          .addMethod(
            getGetHSNVMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>(
                  this, METHODID_GET_HSNV)))
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getCheckPermissionMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>(
                  this, METHODID_CHECK_PERMISSION)))
          .build();
    }
  }

  /**
   */
  public static final class HoatDongThanhTraStub extends io.grpc.stub.AbstractStub<HoatDongThanhTraStub> {
    private HoatDongThanhTraStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoatDongThanhTraStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoatDongThanhTraStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoatDongThanhTraStub(channel, callOptions);
    }

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromDTKT(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromDTKTMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getHSNV(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetHSNVMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void checkPermission(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCheckPermissionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HoatDongThanhTraBlockingStub extends io.grpc.stub.AbstractStub<HoatDongThanhTraBlockingStub> {
    private HoatDongThanhTraBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoatDongThanhTraBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoatDongThanhTraBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoatDongThanhTraBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse addThamChieuHSNV(com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddThamChieuHSNVMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse getGiayToLuuTruSoFromDTKT(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetGiayToLuuTruSoFromDTKTMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse getHSNV(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetHSNVMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse checkPermission(com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getCheckPermissionMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HoatDongThanhTraFutureStub extends io.grpc.stub.AbstractStub<HoatDongThanhTraFutureStub> {
    private HoatDongThanhTraFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoatDongThanhTraFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoatDongThanhTraFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoatDongThanhTraFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> addThamChieuHSNV(
        com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getGiayToLuuTruSoFromDTKT(
        com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromDTKTMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> getHSNV(
        com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetHSNVMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse> checkPermission(
        com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCheckPermissionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ADD_THAM_CHIEU_HSNV = 0;
  private static final int METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_DTKT = 1;
  private static final int METHODID_GET_HSNV = 2;
  private static final int METHODID_FIND_BY_MA_DINH_DANH = 3;
  private static final int METHODID_CHECK_PERMISSION = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HoatDongThanhTraImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HoatDongThanhTraImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ADD_THAM_CHIEU_HSNV:
          serviceImpl.addThamChieuHSNV((com.fds.flex.grpc.HoatDongThanhTraOuterClass.ThamChieuHSNVRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_DTKT:
          serviceImpl.getGiayToLuuTruSoFromDTKT((com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_HSNV:
          serviceImpl.getHSNV((com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CHECK_PERMISSION:
          serviceImpl.checkPermission((com.fds.flex.grpc.HoatDongThanhTraOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoatDongThanhTraOuterClass.APIResponse>) responseObserver);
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

  private static abstract class HoatDongThanhTraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HoatDongThanhTraBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.HoatDongThanhTraOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HoatDongThanhTra");
    }
  }

  private static final class HoatDongThanhTraFileDescriptorSupplier
      extends HoatDongThanhTraBaseDescriptorSupplier {
    HoatDongThanhTraFileDescriptorSupplier() {}
  }

  private static final class HoatDongThanhTraMethodDescriptorSupplier
      extends HoatDongThanhTraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HoatDongThanhTraMethodDescriptorSupplier(String methodName) {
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
      synchronized (HoatDongThanhTraGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HoatDongThanhTraFileDescriptorSupplier())
              .addMethod(getAddThamChieuHSNVMethod())
              .addMethod(getGetGiayToLuuTruSoFromDTKTMethod())
              .addMethod(getGetHSNVMethod())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getCheckPermissionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
