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
    comments = "Source: BoNhiemViTri.proto")
public final class BoNhiemViTriGrpc {

  private BoNhiemViTriGrpc() {}

  public static final String SERVICE_NAME = "BoNhiemViTri";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getGetByCanBoMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getByCanBoMaDinhDanh",
      requestType = com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getGetByCanBoMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getGetByCanBoMaDinhDanhMethod;
    if ((getGetByCanBoMaDinhDanhMethod = BoNhiemViTriGrpc.getGetByCanBoMaDinhDanhMethod) == null) {
      synchronized (BoNhiemViTriGrpc.class) {
        if ((getGetByCanBoMaDinhDanhMethod = BoNhiemViTriGrpc.getGetByCanBoMaDinhDanhMethod) == null) {
          BoNhiemViTriGrpc.getGetByCanBoMaDinhDanhMethod = getGetByCanBoMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "BoNhiemViTri", "getByCanBoMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new BoNhiemViTriMethodDescriptorSupplier("getByCanBoMaDinhDanh"))
                  .build();
          }
        }
     }
     return getGetByCanBoMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest,
      com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getFindCanBoByPhongBanChucVuCapBacMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findCanBoByPhongBan_ChucVuCapBac",
      requestType = com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest.class,
      responseType = com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest,
      com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getFindCanBoByPhongBanChucVuCapBacMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest, com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getFindCanBoByPhongBanChucVuCapBacMethod;
    if ((getFindCanBoByPhongBanChucVuCapBacMethod = BoNhiemViTriGrpc.getFindCanBoByPhongBanChucVuCapBacMethod) == null) {
      synchronized (BoNhiemViTriGrpc.class) {
        if ((getFindCanBoByPhongBanChucVuCapBacMethod = BoNhiemViTriGrpc.getFindCanBoByPhongBanChucVuCapBacMethod) == null) {
          BoNhiemViTriGrpc.getFindCanBoByPhongBanChucVuCapBacMethod = getFindCanBoByPhongBanChucVuCapBacMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest, com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "BoNhiemViTri", "findCanBoByPhongBan_ChucVuCapBac"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new BoNhiemViTriMethodDescriptorSupplier("findCanBoByPhongBan_ChucVuCapBac"))
                  .build();
          }
        }
     }
     return getFindCanBoByPhongBanChucVuCapBacMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getFindByCanBoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByCanBo",
      requestType = com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getFindByCanBoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest, com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getFindByCanBoMethod;
    if ((getFindByCanBoMethod = BoNhiemViTriGrpc.getFindByCanBoMethod) == null) {
      synchronized (BoNhiemViTriGrpc.class) {
        if ((getFindByCanBoMethod = BoNhiemViTriGrpc.getFindByCanBoMethod) == null) {
          BoNhiemViTriGrpc.getFindByCanBoMethod = getFindByCanBoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest, com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "BoNhiemViTri", "findByCanBo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new BoNhiemViTriMethodDescriptorSupplier("findByCanBo"))
                  .build();
          }
        }
     }
     return getFindByCanBoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BoNhiemViTriStub newStub(io.grpc.Channel channel) {
    return new BoNhiemViTriStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BoNhiemViTriBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new BoNhiemViTriBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BoNhiemViTriFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new BoNhiemViTriFutureStub(channel);
  }

  /**
   */
  public static abstract class BoNhiemViTriImplBase implements io.grpc.BindableService {

    /**
     */
    public void getByCanBoMaDinhDanh(com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetByCanBoMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void findCanBoByPhongBanChucVuCapBac(com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindCanBoByPhongBanChucVuCapBacMethod(), responseObserver);
    }

    /**
     */
    public void findByCanBo(com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByCanBoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetByCanBoMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>(
                  this, METHODID_GET_BY_CAN_BO_MA_DINH_DANH)))
          .addMethod(
            getFindCanBoByPhongBanChucVuCapBacMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest,
                com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>(
                  this, METHODID_FIND_CAN_BO_BY_PHONG_BAN_CHUC_VU_CAP_BAC)))
          .addMethod(
            getFindByCanBoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_CAN_BO)))
          .build();
    }
  }

  /**
   */
  public static final class BoNhiemViTriStub extends io.grpc.stub.AbstractStub<BoNhiemViTriStub> {
    private BoNhiemViTriStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BoNhiemViTriStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BoNhiemViTriStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BoNhiemViTriStub(channel, callOptions);
    }

    /**
     */
    public void getByCanBoMaDinhDanh(com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetByCanBoMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findCanBoByPhongBanChucVuCapBac(com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindCanBoByPhongBanChucVuCapBacMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByCanBo(com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByCanBoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class BoNhiemViTriBlockingStub extends io.grpc.stub.AbstractStub<BoNhiemViTriBlockingStub> {
    private BoNhiemViTriBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BoNhiemViTriBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BoNhiemViTriBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BoNhiemViTriBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse getByCanBoMaDinhDanh(com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetByCanBoMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse findCanBoByPhongBanChucVuCapBac(com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindCanBoByPhongBanChucVuCapBacMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse findByCanBo(com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByCanBoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BoNhiemViTriFutureStub extends io.grpc.stub.AbstractStub<BoNhiemViTriFutureStub> {
    private BoNhiemViTriFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BoNhiemViTriFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BoNhiemViTriFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BoNhiemViTriFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> getByCanBoMaDinhDanh(
        com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetByCanBoMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> findCanBoByPhongBanChucVuCapBac(
        com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindCanBoByPhongBanChucVuCapBacMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse> findByCanBo(
        com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByCanBoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_BY_CAN_BO_MA_DINH_DANH = 0;
  private static final int METHODID_FIND_CAN_BO_BY_PHONG_BAN_CHUC_VU_CAP_BAC = 1;
  private static final int METHODID_FIND_BY_CAN_BO = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BoNhiemViTriImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BoNhiemViTriImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_BY_CAN_BO_MA_DINH_DANH:
          serviceImpl.getByCanBoMaDinhDanh((com.fds.flex.grpc.BoNhiemViTriOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_CAN_BO_BY_PHONG_BAN_CHUC_VU_CAP_BAC:
          serviceImpl.findCanBoByPhongBanChucVuCapBac((com.fds.flex.grpc.BoNhiemViTriOuterClass.FindCanBoByPhongBan_ChucVuCapBacRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_CAN_BO:
          serviceImpl.findByCanBo((com.fds.flex.grpc.BoNhiemViTriOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoNhiemViTriOuterClass.APIResponse>) responseObserver);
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

  private static abstract class BoNhiemViTriBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BoNhiemViTriBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.BoNhiemViTriOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BoNhiemViTri");
    }
  }

  private static final class BoNhiemViTriFileDescriptorSupplier
      extends BoNhiemViTriBaseDescriptorSupplier {
    BoNhiemViTriFileDescriptorSupplier() {}
  }

  private static final class BoNhiemViTriMethodDescriptorSupplier
      extends BoNhiemViTriBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BoNhiemViTriMethodDescriptorSupplier(String methodName) {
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
      synchronized (BoNhiemViTriGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BoNhiemViTriFileDescriptorSupplier())
              .addMethod(getGetByCanBoMaDinhDanhMethod())
              .addMethod(getFindCanBoByPhongBanChucVuCapBacMethod())
              .addMethod(getFindByCanBoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
