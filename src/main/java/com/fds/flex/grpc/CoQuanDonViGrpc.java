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
    comments = "Source: CoQuanDonVi.proto")
public final class CoQuanDonViGrpc {

  private CoQuanDonViGrpc() {}

  public static final String SERVICE_NAME = "CoQuanDonVi";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = CoQuanDonViGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (CoQuanDonViGrpc.class) {
        if ((getFindByMaDinhDanhMethod = CoQuanDonViGrpc.getFindByMaDinhDanhMethod) == null) {
          CoQuanDonViGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CoQuanDonVi", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CoQuanDonViMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetPhanLoaiCacCapMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getPhanLoaiCacCap",
      requestType = com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetPhanLoaiCacCapMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetPhanLoaiCacCapMethod;
    if ((getGetPhanLoaiCacCapMethod = CoQuanDonViGrpc.getGetPhanLoaiCacCapMethod) == null) {
      synchronized (CoQuanDonViGrpc.class) {
        if ((getGetPhanLoaiCacCapMethod = CoQuanDonViGrpc.getGetPhanLoaiCacCapMethod) == null) {
          CoQuanDonViGrpc.getGetPhanLoaiCacCapMethod = getGetPhanLoaiCacCapMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CoQuanDonVi", "getPhanLoaiCacCap"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CoQuanDonViMethodDescriptorSupplier("getPhanLoaiCacCap"))
                  .build();
          }
        }
     }
     return getGetPhanLoaiCacCapMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getSyncCoQuanDonViMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "syncCoQuanDonVi",
      requestType = com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest.class,
      responseType = com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getSyncCoQuanDonViMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getSyncCoQuanDonViMethod;
    if ((getSyncCoQuanDonViMethod = CoQuanDonViGrpc.getSyncCoQuanDonViMethod) == null) {
      synchronized (CoQuanDonViGrpc.class) {
        if ((getSyncCoQuanDonViMethod = CoQuanDonViGrpc.getSyncCoQuanDonViMethod) == null) {
          CoQuanDonViGrpc.getSyncCoQuanDonViMethod = getSyncCoQuanDonViMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CoQuanDonVi", "syncCoQuanDonVi"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CoQuanDonViMethodDescriptorSupplier("syncCoQuanDonVi"))
                  .build();
          }
        }
     }
     return getSyncCoQuanDonViMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAll",
      requestType = com.fds.flex.grpc.CoQuanDonViOuterClass.Empty.class,
      responseType = com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetAllMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetAllMethod;
    if ((getGetAllMethod = CoQuanDonViGrpc.getGetAllMethod) == null) {
      synchronized (CoQuanDonViGrpc.class) {
        if ((getGetAllMethod = CoQuanDonViGrpc.getGetAllMethod) == null) {
          CoQuanDonViGrpc.getGetAllMethod = getGetAllMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CoQuanDonVi", "getAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CoQuanDonViMethodDescriptorSupplier("getAll"))
                  .build();
          }
        }
     }
     return getGetAllMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetCoQuanTheoPhanVungTruyCapMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getCoQuanTheoPhanVungTruyCap",
      requestType = com.fds.flex.grpc.CoQuanDonViOuterClass.Empty.class,
      responseType = com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty,
      com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetCoQuanTheoPhanVungTruyCapMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getGetCoQuanTheoPhanVungTruyCapMethod;
    if ((getGetCoQuanTheoPhanVungTruyCapMethod = CoQuanDonViGrpc.getGetCoQuanTheoPhanVungTruyCapMethod) == null) {
      synchronized (CoQuanDonViGrpc.class) {
        if ((getGetCoQuanTheoPhanVungTruyCapMethod = CoQuanDonViGrpc.getGetCoQuanTheoPhanVungTruyCapMethod) == null) {
          CoQuanDonViGrpc.getGetCoQuanTheoPhanVungTruyCapMethod = getGetCoQuanTheoPhanVungTruyCapMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CoQuanDonViOuterClass.Empty, com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CoQuanDonVi", "getCoQuanTheoPhanVungTruyCap"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CoQuanDonViMethodDescriptorSupplier("getCoQuanTheoPhanVungTruyCap"))
                  .build();
          }
        }
     }
     return getGetCoQuanTheoPhanVungTruyCapMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CoQuanDonViStub newStub(io.grpc.Channel channel) {
    return new CoQuanDonViStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CoQuanDonViBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new CoQuanDonViBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CoQuanDonViFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new CoQuanDonViFutureStub(channel);
  }

  /**
   */
  public static abstract class CoQuanDonViImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void getPhanLoaiCacCap(com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetPhanLoaiCacCapMethod(), responseObserver);
    }

    /**
     */
    public void syncCoQuanDonVi(com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getSyncCoQuanDonViMethod(), responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetAllMethod(), responseObserver);
    }

    /**
     */
    public void getCoQuanTheoPhanVungTruyCap(com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetCoQuanTheoPhanVungTruyCapMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getGetPhanLoaiCacCapMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>(
                  this, METHODID_GET_PHAN_LOAI_CAC_CAP)))
          .addMethod(
            getSyncCoQuanDonViMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest,
                com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>(
                  this, METHODID_SYNC_CO_QUAN_DON_VI)))
          .addMethod(
            getGetAllMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CoQuanDonViOuterClass.Empty,
                com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>(
                  this, METHODID_GET_ALL)))
          .addMethod(
            getGetCoQuanTheoPhanVungTruyCapMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CoQuanDonViOuterClass.Empty,
                com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>(
                  this, METHODID_GET_CO_QUAN_THEO_PHAN_VUNG_TRUY_CAP)))
          .build();
    }
  }

  /**
   */
  public static final class CoQuanDonViStub extends io.grpc.stub.AbstractStub<CoQuanDonViStub> {
    private CoQuanDonViStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CoQuanDonViStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CoQuanDonViStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CoQuanDonViStub(channel, callOptions);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getPhanLoaiCacCap(com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetPhanLoaiCacCapMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void syncCoQuanDonVi(com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getSyncCoQuanDonViMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCoQuanTheoPhanVungTruyCap(com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetCoQuanTheoPhanVungTruyCapMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CoQuanDonViBlockingStub extends io.grpc.stub.AbstractStub<CoQuanDonViBlockingStub> {
    private CoQuanDonViBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CoQuanDonViBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CoQuanDonViBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CoQuanDonViBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse getPhanLoaiCacCap(com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetPhanLoaiCacCapMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse syncCoQuanDonVi(com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest request) {
      return blockingUnaryCall(
          getChannel(), getSyncCoQuanDonViMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse getAll(com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetAllMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse getCoQuanTheoPhanVungTruyCap(com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetCoQuanTheoPhanVungTruyCapMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CoQuanDonViFutureStub extends io.grpc.stub.AbstractStub<CoQuanDonViFutureStub> {
    private CoQuanDonViFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CoQuanDonViFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CoQuanDonViFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CoQuanDonViFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getPhanLoaiCacCap(
        com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetPhanLoaiCacCapMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> syncCoQuanDonVi(
        com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getSyncCoQuanDonViMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getAll(
        com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse> getCoQuanTheoPhanVungTruyCap(
        com.fds.flex.grpc.CoQuanDonViOuterClass.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetCoQuanTheoPhanVungTruyCapMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_DINH_DANH = 0;
  private static final int METHODID_GET_PHAN_LOAI_CAC_CAP = 1;
  private static final int METHODID_SYNC_CO_QUAN_DON_VI = 2;
  private static final int METHODID_GET_ALL = 3;
  private static final int METHODID_GET_CO_QUAN_THEO_PHAN_VUNG_TRUY_CAP = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CoQuanDonViImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CoQuanDonViImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_PHAN_LOAI_CAC_CAP:
          serviceImpl.getPhanLoaiCacCap((com.fds.flex.grpc.CoQuanDonViOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_SYNC_CO_QUAN_DON_VI:
          serviceImpl.syncCoQuanDonVi((com.fds.flex.grpc.CoQuanDonViOuterClass.SyncRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_ALL:
          serviceImpl.getAll((com.fds.flex.grpc.CoQuanDonViOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_CO_QUAN_THEO_PHAN_VUNG_TRUY_CAP:
          serviceImpl.getCoQuanTheoPhanVungTruyCap((com.fds.flex.grpc.CoQuanDonViOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CoQuanDonViOuterClass.APIResponse>) responseObserver);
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

  private static abstract class CoQuanDonViBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CoQuanDonViBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.CoQuanDonViOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CoQuanDonVi");
    }
  }

  private static final class CoQuanDonViFileDescriptorSupplier
      extends CoQuanDonViBaseDescriptorSupplier {
    CoQuanDonViFileDescriptorSupplier() {}
  }

  private static final class CoQuanDonViMethodDescriptorSupplier
      extends CoQuanDonViBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CoQuanDonViMethodDescriptorSupplier(String methodName) {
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
      synchronized (CoQuanDonViGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CoQuanDonViFileDescriptorSupplier())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getGetPhanLoaiCacCapMethod())
              .addMethod(getSyncCoQuanDonViMethod())
              .addMethod(getGetAllMethod())
              .addMethod(getGetCoQuanTheoPhanVungTruyCapMethod())
              .build();
        }
      }
    }
    return result;
  }
}
