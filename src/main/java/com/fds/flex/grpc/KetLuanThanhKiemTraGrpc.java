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
    comments = "Source: KetLuanThanhKiemTra.proto")
public final class KetLuanThanhKiemTraGrpc {

  private KetLuanThanhKiemTraGrpc() {}

  public static final String SERVICE_NAME = "KetLuanThanhKiemTra";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> getAddThamChieuHSNVMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addThamChieuHSNV",
      requestType = com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest.class,
      responseType = com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> getAddThamChieuHSNVMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> getAddThamChieuHSNVMethod;
    if ((getAddThamChieuHSNVMethod = KetLuanThanhKiemTraGrpc.getAddThamChieuHSNVMethod) == null) {
      synchronized (KetLuanThanhKiemTraGrpc.class) {
        if ((getAddThamChieuHSNVMethod = KetLuanThanhKiemTraGrpc.getAddThamChieuHSNVMethod) == null) {
          KetLuanThanhKiemTraGrpc.getAddThamChieuHSNVMethod = getAddThamChieuHSNVMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "KetLuanThanhKiemTra", "addThamChieuHSNV"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new KetLuanThanhKiemTraMethodDescriptorSupplier("addThamChieuHSNV"))
                  .build();
          }
        }
     }
     return getAddThamChieuHSNVMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getGiayToLuuTruSoFromKLTKTByDoanTKT",
      requestType = com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod;
    if ((getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = KetLuanThanhKiemTraGrpc.getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod) == null) {
      synchronized (KetLuanThanhKiemTraGrpc.class) {
        if ((getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = KetLuanThanhKiemTraGrpc.getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod) == null) {
          KetLuanThanhKiemTraGrpc.getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "KetLuanThanhKiemTra", "getGiayToLuuTruSoFromKLTKTByDoanTKT"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new KetLuanThanhKiemTraMethodDescriptorSupplier("getGiayToLuuTruSoFromKLTKTByDoanTKT"))
                  .build();
          }
        }
     }
     return getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KetLuanThanhKiemTraStub newStub(io.grpc.Channel channel) {
    return new KetLuanThanhKiemTraStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KetLuanThanhKiemTraBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new KetLuanThanhKiemTraBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KetLuanThanhKiemTraFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new KetLuanThanhKiemTraFutureStub(channel);
  }

  /**
   */
  public static abstract class KetLuanThanhKiemTraImplBase implements io.grpc.BindableService {

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddThamChieuHSNVMethod(), responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromKLTKTByDoanTKT(com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAddThamChieuHSNVMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest,
                com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse>(
                  this, METHODID_ADD_THAM_CHIEU_HSNV)))
          .addMethod(
            getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse>(
                  this, METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_KLTKTBY_DOAN_TKT)))
          .build();
    }
  }

  /**
   */
  public static final class KetLuanThanhKiemTraStub extends io.grpc.stub.AbstractStub<KetLuanThanhKiemTraStub> {
    private KetLuanThanhKiemTraStub(io.grpc.Channel channel) {
      super(channel);
    }

    private KetLuanThanhKiemTraStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KetLuanThanhKiemTraStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new KetLuanThanhKiemTraStub(channel, callOptions);
    }

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromKLTKTByDoanTKT(com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class KetLuanThanhKiemTraBlockingStub extends io.grpc.stub.AbstractStub<KetLuanThanhKiemTraBlockingStub> {
    private KetLuanThanhKiemTraBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private KetLuanThanhKiemTraBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KetLuanThanhKiemTraBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new KetLuanThanhKiemTraBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse addThamChieuHSNV(com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddThamChieuHSNVMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse getGiayToLuuTruSoFromKLTKTByDoanTKT(com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class KetLuanThanhKiemTraFutureStub extends io.grpc.stub.AbstractStub<KetLuanThanhKiemTraFutureStub> {
    private KetLuanThanhKiemTraFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private KetLuanThanhKiemTraFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KetLuanThanhKiemTraFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new KetLuanThanhKiemTraFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> addThamChieuHSNV(
        com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse> getGiayToLuuTruSoFromKLTKTByDoanTKT(
        com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ADD_THAM_CHIEU_HSNV = 0;
  private static final int METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_KLTKTBY_DOAN_TKT = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final KetLuanThanhKiemTraImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(KetLuanThanhKiemTraImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ADD_THAM_CHIEU_HSNV:
          serviceImpl.addThamChieuHSNV((com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.ThamChieuHSNVRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_KLTKTBY_DOAN_TKT:
          serviceImpl.getGiayToLuuTruSoFromKLTKTByDoanTKT((com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.APIResponse>) responseObserver);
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

  private static abstract class KetLuanThanhKiemTraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KetLuanThanhKiemTraBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.KetLuanThanhKiemTraOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KetLuanThanhKiemTra");
    }
  }

  private static final class KetLuanThanhKiemTraFileDescriptorSupplier
      extends KetLuanThanhKiemTraBaseDescriptorSupplier {
    KetLuanThanhKiemTraFileDescriptorSupplier() {}
  }

  private static final class KetLuanThanhKiemTraMethodDescriptorSupplier
      extends KetLuanThanhKiemTraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    KetLuanThanhKiemTraMethodDescriptorSupplier(String methodName) {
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
      synchronized (KetLuanThanhKiemTraGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KetLuanThanhKiemTraFileDescriptorSupplier())
              .addMethod(getAddThamChieuHSNVMethod())
              .addMethod(getGetGiayToLuuTruSoFromKLTKTByDoanTKTMethod())
              .build();
        }
      }
    }
    return result;
  }
}
