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
    comments = "Source: ViTriChucDanh.proto")
public final class ViTriChucDanhGrpc {

  private ViTriChucDanhGrpc() {}

  public static final String SERVICE_NAME = "ViTriChucDanh";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindVaiTroSuDungByCanBoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findVaiTroSuDungByCanBo",
      requestType = com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindVaiTroSuDungByCanBoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindVaiTroSuDungByCanBoMethod;
    if ((getFindVaiTroSuDungByCanBoMethod = ViTriChucDanhGrpc.getFindVaiTroSuDungByCanBoMethod) == null) {
      synchronized (ViTriChucDanhGrpc.class) {
        if ((getFindVaiTroSuDungByCanBoMethod = ViTriChucDanhGrpc.getFindVaiTroSuDungByCanBoMethod) == null) {
          ViTriChucDanhGrpc.getFindVaiTroSuDungByCanBoMethod = getFindVaiTroSuDungByCanBoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ViTriChucDanh", "findVaiTroSuDungByCanBo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ViTriChucDanhMethodDescriptorSupplier("findVaiTroSuDungByCanBo"))
                  .build();
          }
        }
     }
     return getFindVaiTroSuDungByCanBoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = ViTriChucDanhGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (ViTriChucDanhGrpc.class) {
        if ((getFindByMaDinhDanhMethod = ViTriChucDanhGrpc.getFindByMaDinhDanhMethod) == null) {
          ViTriChucDanhGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ViTriChucDanh", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ViTriChucDanhMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindCanBoByPhongBanChucVuCapBacMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findCanBoByPhongBan_ChucVuCapBac",
      requestType = com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest.class,
      responseType = com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindCanBoByPhongBanChucVuCapBacMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindCanBoByPhongBanChucVuCapBacMethod;
    if ((getFindCanBoByPhongBanChucVuCapBacMethod = ViTriChucDanhGrpc.getFindCanBoByPhongBanChucVuCapBacMethod) == null) {
      synchronized (ViTriChucDanhGrpc.class) {
        if ((getFindCanBoByPhongBanChucVuCapBacMethod = ViTriChucDanhGrpc.getFindCanBoByPhongBanChucVuCapBacMethod) == null) {
          ViTriChucDanhGrpc.getFindCanBoByPhongBanChucVuCapBacMethod = getFindCanBoByPhongBanChucVuCapBacMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ViTriChucDanh", "findCanBoByPhongBan_ChucVuCapBac"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ViTriChucDanhMethodDescriptorSupplier("findCanBoByPhongBan_ChucVuCapBac"))
                  .build();
          }
        }
     }
     return getFindCanBoByPhongBanChucVuCapBacMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindByCanBoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByCanBo",
      requestType = com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindByCanBoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindByCanBoMethod;
    if ((getFindByCanBoMethod = ViTriChucDanhGrpc.getFindByCanBoMethod) == null) {
      synchronized (ViTriChucDanhGrpc.class) {
        if ((getFindByCanBoMethod = ViTriChucDanhGrpc.getFindByCanBoMethod) == null) {
          ViTriChucDanhGrpc.getFindByCanBoMethod = getFindByCanBoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ViTriChucDanh", "findByCanBo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ViTriChucDanhMethodDescriptorSupplier("findByCanBo"))
                  .build();
          }
        }
     }
     return getFindByCanBoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindViTriChucDanhByCanBoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findViTriChucDanhByCanBo",
      requestType = com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindViTriChucDanhByCanBoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> getFindViTriChucDanhByCanBoMethod;
    if ((getFindViTriChucDanhByCanBoMethod = ViTriChucDanhGrpc.getFindViTriChucDanhByCanBoMethod) == null) {
      synchronized (ViTriChucDanhGrpc.class) {
        if ((getFindViTriChucDanhByCanBoMethod = ViTriChucDanhGrpc.getFindViTriChucDanhByCanBoMethod) == null) {
          ViTriChucDanhGrpc.getFindViTriChucDanhByCanBoMethod = getFindViTriChucDanhByCanBoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ViTriChucDanh", "findViTriChucDanhByCanBo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ViTriChucDanhMethodDescriptorSupplier("findViTriChucDanhByCanBo"))
                  .build();
          }
        }
     }
     return getFindViTriChucDanhByCanBoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ViTriChucDanhStub newStub(io.grpc.Channel channel) {
    return new ViTriChucDanhStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ViTriChucDanhBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ViTriChucDanhBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ViTriChucDanhFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ViTriChucDanhFutureStub(channel);
  }

  /**
   */
  public static abstract class ViTriChucDanhImplBase implements io.grpc.BindableService {

    /**
     */
    public void findVaiTroSuDungByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindVaiTroSuDungByCanBoMethod(), responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void findCanBoByPhongBanChucVuCapBac(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindCanBoByPhongBanChucVuCapBacMethod(), responseObserver);
    }

    /**
     */
    public void findByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByCanBoMethod(), responseObserver);
    }

    /**
     */
    public void findViTriChucDanhByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindViTriChucDanhByCanBoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindVaiTroSuDungByCanBoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>(
                  this, METHODID_FIND_VAI_TRO_SU_DUNG_BY_CAN_BO)))
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getFindCanBoByPhongBanChucVuCapBacMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest,
                com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>(
                  this, METHODID_FIND_CAN_BO_BY_PHONG_BAN_CHUC_VU_CAP_BAC)))
          .addMethod(
            getFindByCanBoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_CAN_BO)))
          .addMethod(
            getFindViTriChucDanhByCanBoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>(
                  this, METHODID_FIND_VI_TRI_CHUC_DANH_BY_CAN_BO)))
          .build();
    }
  }

  /**
   */
  public static final class ViTriChucDanhStub extends io.grpc.stub.AbstractStub<ViTriChucDanhStub> {
    private ViTriChucDanhStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ViTriChucDanhStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ViTriChucDanhStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ViTriChucDanhStub(channel, callOptions);
    }

    /**
     */
    public void findVaiTroSuDungByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindVaiTroSuDungByCanBoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findCanBoByPhongBanChucVuCapBac(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindCanBoByPhongBanChucVuCapBacMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByCanBoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findViTriChucDanhByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindViTriChucDanhByCanBoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ViTriChucDanhBlockingStub extends io.grpc.stub.AbstractStub<ViTriChucDanhBlockingStub> {
    private ViTriChucDanhBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ViTriChucDanhBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ViTriChucDanhBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ViTriChucDanhBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse findVaiTroSuDungByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindVaiTroSuDungByCanBoMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse findCanBoByPhongBanChucVuCapBac(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindCanBoByPhongBanChucVuCapBacMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse findByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByCanBoMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse findViTriChucDanhByCanBo(com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindViTriChucDanhByCanBoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ViTriChucDanhFutureStub extends io.grpc.stub.AbstractStub<ViTriChucDanhFutureStub> {
    private ViTriChucDanhFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ViTriChucDanhFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ViTriChucDanhFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ViTriChucDanhFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> findVaiTroSuDungByCanBo(
        com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindVaiTroSuDungByCanBoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> findCanBoByPhongBanChucVuCapBac(
        com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindCanBoByPhongBanChucVuCapBacMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> findByCanBo(
        com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByCanBoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse> findViTriChucDanhByCanBo(
        com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindViTriChucDanhByCanBoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_VAI_TRO_SU_DUNG_BY_CAN_BO = 0;
  private static final int METHODID_FIND_BY_MA_DINH_DANH = 1;
  private static final int METHODID_FIND_CAN_BO_BY_PHONG_BAN_CHUC_VU_CAP_BAC = 2;
  private static final int METHODID_FIND_BY_CAN_BO = 3;
  private static final int METHODID_FIND_VI_TRI_CHUC_DANH_BY_CAN_BO = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ViTriChucDanhImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ViTriChucDanhImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_VAI_TRO_SU_DUNG_BY_CAN_BO:
          serviceImpl.findVaiTroSuDungByCanBo((com.fds.flex.grpc.ViTriChucDanhOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_CAN_BO_BY_PHONG_BAN_CHUC_VU_CAP_BAC:
          serviceImpl.findCanBoByPhongBanChucVuCapBac((com.fds.flex.grpc.ViTriChucDanhOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_CAN_BO:
          serviceImpl.findByCanBo((com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_VI_TRI_CHUC_DANH_BY_CAN_BO:
          serviceImpl.findViTriChucDanhByCanBo((com.fds.flex.grpc.ViTriChucDanhOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ViTriChucDanhOuterClass.APIResponse>) responseObserver);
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

  private static abstract class ViTriChucDanhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ViTriChucDanhBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.ViTriChucDanhOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ViTriChucDanh");
    }
  }

  private static final class ViTriChucDanhFileDescriptorSupplier
      extends ViTriChucDanhBaseDescriptorSupplier {
    ViTriChucDanhFileDescriptorSupplier() {}
  }

  private static final class ViTriChucDanhMethodDescriptorSupplier
      extends ViTriChucDanhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ViTriChucDanhMethodDescriptorSupplier(String methodName) {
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
      synchronized (ViTriChucDanhGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ViTriChucDanhFileDescriptorSupplier())
              .addMethod(getFindVaiTroSuDungByCanBoMethod())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getFindCanBoByPhongBanChucVuCapBacMethod())
              .addMethod(getFindByCanBoMethod())
              .addMethod(getFindViTriChucDanhByCanBoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
