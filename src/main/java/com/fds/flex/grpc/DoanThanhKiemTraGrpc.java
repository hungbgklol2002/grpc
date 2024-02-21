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
    comments = "Source: DoanThanhKiemTra.proto")
public final class DoanThanhKiemTraGrpc {

  private DoanThanhKiemTraGrpc() {}

  public static final String SERVICE_NAME = "DoanThanhKiemTra";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getAddThamChieuHSNVMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addThamChieuHSNV",
      requestType = com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest.class,
      responseType = com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest,
      com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getAddThamChieuHSNVMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getAddThamChieuHSNVMethod;
    if ((getAddThamChieuHSNVMethod = DoanThanhKiemTraGrpc.getAddThamChieuHSNVMethod) == null) {
      synchronized (DoanThanhKiemTraGrpc.class) {
        if ((getAddThamChieuHSNVMethod = DoanThanhKiemTraGrpc.getAddThamChieuHSNVMethod) == null) {
          DoanThanhKiemTraGrpc.getAddThamChieuHSNVMethod = getAddThamChieuHSNVMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest, com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DoanThanhKiemTra", "addThamChieuHSNV"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DoanThanhKiemTraMethodDescriptorSupplier("addThamChieuHSNV"))
                  .build();
          }
        }
     }
     return getAddThamChieuHSNVMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromDTKTMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getGiayToLuuTruSoFromDTKT",
      requestType = com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromDTKTMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getGetGiayToLuuTruSoFromDTKTMethod;
    if ((getGetGiayToLuuTruSoFromDTKTMethod = DoanThanhKiemTraGrpc.getGetGiayToLuuTruSoFromDTKTMethod) == null) {
      synchronized (DoanThanhKiemTraGrpc.class) {
        if ((getGetGiayToLuuTruSoFromDTKTMethod = DoanThanhKiemTraGrpc.getGetGiayToLuuTruSoFromDTKTMethod) == null) {
          DoanThanhKiemTraGrpc.getGetGiayToLuuTruSoFromDTKTMethod = getGetGiayToLuuTruSoFromDTKTMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DoanThanhKiemTra", "getGiayToLuuTruSoFromDTKT"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DoanThanhKiemTraMethodDescriptorSupplier("getGiayToLuuTruSoFromDTKT"))
                  .build();
          }
        }
     }
     return getGetGiayToLuuTruSoFromDTKTMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getGetHSNVMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getHSNV",
      requestType = com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getGetHSNVMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getGetHSNVMethod;
    if ((getGetHSNVMethod = DoanThanhKiemTraGrpc.getGetHSNVMethod) == null) {
      synchronized (DoanThanhKiemTraGrpc.class) {
        if ((getGetHSNVMethod = DoanThanhKiemTraGrpc.getGetHSNVMethod) == null) {
          DoanThanhKiemTraGrpc.getGetHSNVMethod = getGetHSNVMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DoanThanhKiemTra", "getHSNV"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DoanThanhKiemTraMethodDescriptorSupplier("getHSNV"))
                  .build();
          }
        }
     }
     return getGetHSNVMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DoanThanhKiemTraStub newStub(io.grpc.Channel channel) {
    return new DoanThanhKiemTraStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DoanThanhKiemTraBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new DoanThanhKiemTraBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DoanThanhKiemTraFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new DoanThanhKiemTraFutureStub(channel);
  }

  /**
   */
  public static abstract class DoanThanhKiemTraImplBase implements io.grpc.BindableService {

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddThamChieuHSNVMethod(), responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromDTKT(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetGiayToLuuTruSoFromDTKTMethod(), responseObserver);
    }

    /**
     */
    public void getHSNV(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetHSNVMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAddThamChieuHSNVMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest,
                com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>(
                  this, METHODID_ADD_THAM_CHIEU_HSNV)))
          .addMethod(
            getGetGiayToLuuTruSoFromDTKTMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>(
                  this, METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_DTKT)))
          .addMethod(
            getGetHSNVMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>(
                  this, METHODID_GET_HSNV)))
          .build();
    }
  }

  /**
   */
  public static final class DoanThanhKiemTraStub extends io.grpc.stub.AbstractStub<DoanThanhKiemTraStub> {
    private DoanThanhKiemTraStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DoanThanhKiemTraStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoanThanhKiemTraStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DoanThanhKiemTraStub(channel, callOptions);
    }

    /**
     */
    public void addThamChieuHSNV(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGiayToLuuTruSoFromDTKT(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromDTKTMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getHSNV(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetHSNVMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DoanThanhKiemTraBlockingStub extends io.grpc.stub.AbstractStub<DoanThanhKiemTraBlockingStub> {
    private DoanThanhKiemTraBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DoanThanhKiemTraBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoanThanhKiemTraBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DoanThanhKiemTraBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse addThamChieuHSNV(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddThamChieuHSNVMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse getGiayToLuuTruSoFromDTKT(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetGiayToLuuTruSoFromDTKTMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse getHSNV(com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetHSNVMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DoanThanhKiemTraFutureStub extends io.grpc.stub.AbstractStub<DoanThanhKiemTraFutureStub> {
    private DoanThanhKiemTraFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DoanThanhKiemTraFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoanThanhKiemTraFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DoanThanhKiemTraFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> addThamChieuHSNV(
        com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddThamChieuHSNVMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getGiayToLuuTruSoFromDTKT(
        com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetGiayToLuuTruSoFromDTKTMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse> getHSNV(
        com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetHSNVMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ADD_THAM_CHIEU_HSNV = 0;
  private static final int METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_DTKT = 1;
  private static final int METHODID_GET_HSNV = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DoanThanhKiemTraImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DoanThanhKiemTraImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ADD_THAM_CHIEU_HSNV:
          serviceImpl.addThamChieuHSNV((com.fds.flex.grpc.DoanThanhKiemTraOuterClass.ThamChieuHSNVRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_GIAY_TO_LUU_TRU_SO_FROM_DTKT:
          serviceImpl.getGiayToLuuTruSoFromDTKT((com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_HSNV:
          serviceImpl.getHSNV((com.fds.flex.grpc.DoanThanhKiemTraOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DoanThanhKiemTraOuterClass.APIResponse>) responseObserver);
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

  private static abstract class DoanThanhKiemTraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DoanThanhKiemTraBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.DoanThanhKiemTraOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DoanThanhKiemTra");
    }
  }

  private static final class DoanThanhKiemTraFileDescriptorSupplier
      extends DoanThanhKiemTraBaseDescriptorSupplier {
    DoanThanhKiemTraFileDescriptorSupplier() {}
  }

  private static final class DoanThanhKiemTraMethodDescriptorSupplier
      extends DoanThanhKiemTraBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DoanThanhKiemTraMethodDescriptorSupplier(String methodName) {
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
      synchronized (DoanThanhKiemTraGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DoanThanhKiemTraFileDescriptorSupplier())
              .addMethod(getAddThamChieuHSNVMethod())
              .addMethod(getGetGiayToLuuTruSoFromDTKTMethod())
              .addMethod(getGetHSNVMethod())
              .build();
        }
      }
    }
    return result;
  }
}
