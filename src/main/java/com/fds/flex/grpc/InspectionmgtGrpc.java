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
    comments = "Source: Inspectionmgt.proto")
public final class InspectionmgtGrpc {

  private InspectionmgtGrpc() {}

  public static final String SERVICE_NAME = "Inspectionmgt";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest,
      com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> getThongKeTongHopKetQuaThanhTraHanhChinhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "thongKeTongHopKetQuaThanhTraHanhChinh",
      requestType = com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest.class,
      responseType = com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest,
      com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> getThongKeTongHopKetQuaThanhTraHanhChinhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest, com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> getThongKeTongHopKetQuaThanhTraHanhChinhMethod;
    if ((getThongKeTongHopKetQuaThanhTraHanhChinhMethod = InspectionmgtGrpc.getThongKeTongHopKetQuaThanhTraHanhChinhMethod) == null) {
      synchronized (InspectionmgtGrpc.class) {
        if ((getThongKeTongHopKetQuaThanhTraHanhChinhMethod = InspectionmgtGrpc.getThongKeTongHopKetQuaThanhTraHanhChinhMethod) == null) {
          InspectionmgtGrpc.getThongKeTongHopKetQuaThanhTraHanhChinhMethod = getThongKeTongHopKetQuaThanhTraHanhChinhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest, com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "Inspectionmgt", "thongKeTongHopKetQuaThanhTraHanhChinh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new InspectionmgtMethodDescriptorSupplier("thongKeTongHopKetQuaThanhTraHanhChinh"))
                  .build();
          }
        }
     }
     return getThongKeTongHopKetQuaThanhTraHanhChinhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest,
      com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> getThongKeTongHopKetQuaThanhTraChuyenNganhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "thongKeTongHopKetQuaThanhTraChuyenNganh",
      requestType = com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest.class,
      responseType = com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest,
      com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> getThongKeTongHopKetQuaThanhTraChuyenNganhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest, com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> getThongKeTongHopKetQuaThanhTraChuyenNganhMethod;
    if ((getThongKeTongHopKetQuaThanhTraChuyenNganhMethod = InspectionmgtGrpc.getThongKeTongHopKetQuaThanhTraChuyenNganhMethod) == null) {
      synchronized (InspectionmgtGrpc.class) {
        if ((getThongKeTongHopKetQuaThanhTraChuyenNganhMethod = InspectionmgtGrpc.getThongKeTongHopKetQuaThanhTraChuyenNganhMethod) == null) {
          InspectionmgtGrpc.getThongKeTongHopKetQuaThanhTraChuyenNganhMethod = getThongKeTongHopKetQuaThanhTraChuyenNganhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest, com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "Inspectionmgt", "thongKeTongHopKetQuaThanhTraChuyenNganh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new InspectionmgtMethodDescriptorSupplier("thongKeTongHopKetQuaThanhTraChuyenNganh"))
                  .build();
          }
        }
     }
     return getThongKeTongHopKetQuaThanhTraChuyenNganhMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InspectionmgtStub newStub(io.grpc.Channel channel) {
    return new InspectionmgtStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InspectionmgtBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new InspectionmgtBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InspectionmgtFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new InspectionmgtFutureStub(channel);
  }

  /**
   */
  public static abstract class InspectionmgtImplBase implements io.grpc.BindableService {

    /**
     */
    public void thongKeTongHopKetQuaThanhTraHanhChinh(com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getThongKeTongHopKetQuaThanhTraHanhChinhMethod(), responseObserver);
    }

    /**
     */
    public void thongKeTongHopKetQuaThanhTraChuyenNganh(com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getThongKeTongHopKetQuaThanhTraChuyenNganhMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getThongKeTongHopKetQuaThanhTraHanhChinhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest,
                com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse>(
                  this, METHODID_THONG_KE_TONG_HOP_KET_QUA_THANH_TRA_HANH_CHINH)))
          .addMethod(
            getThongKeTongHopKetQuaThanhTraChuyenNganhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest,
                com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse>(
                  this, METHODID_THONG_KE_TONG_HOP_KET_QUA_THANH_TRA_CHUYEN_NGANH)))
          .build();
    }
  }

  /**
   */
  public static final class InspectionmgtStub extends io.grpc.stub.AbstractStub<InspectionmgtStub> {
    private InspectionmgtStub(io.grpc.Channel channel) {
      super(channel);
    }

    private InspectionmgtStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionmgtStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new InspectionmgtStub(channel, callOptions);
    }

    /**
     */
    public void thongKeTongHopKetQuaThanhTraHanhChinh(com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getThongKeTongHopKetQuaThanhTraHanhChinhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void thongKeTongHopKetQuaThanhTraChuyenNganh(com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getThongKeTongHopKetQuaThanhTraChuyenNganhMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InspectionmgtBlockingStub extends io.grpc.stub.AbstractStub<InspectionmgtBlockingStub> {
    private InspectionmgtBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private InspectionmgtBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionmgtBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new InspectionmgtBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse thongKeTongHopKetQuaThanhTraHanhChinh(com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request) {
      return blockingUnaryCall(
          getChannel(), getThongKeTongHopKetQuaThanhTraHanhChinhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse thongKeTongHopKetQuaThanhTraChuyenNganh(com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request) {
      return blockingUnaryCall(
          getChannel(), getThongKeTongHopKetQuaThanhTraChuyenNganhMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InspectionmgtFutureStub extends io.grpc.stub.AbstractStub<InspectionmgtFutureStub> {
    private InspectionmgtFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private InspectionmgtFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionmgtFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new InspectionmgtFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> thongKeTongHopKetQuaThanhTraHanhChinh(
        com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getThongKeTongHopKetQuaThanhTraHanhChinhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse> thongKeTongHopKetQuaThanhTraChuyenNganh(
        com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getThongKeTongHopKetQuaThanhTraChuyenNganhMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_THONG_KE_TONG_HOP_KET_QUA_THANH_TRA_HANH_CHINH = 0;
  private static final int METHODID_THONG_KE_TONG_HOP_KET_QUA_THANH_TRA_CHUYEN_NGANH = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InspectionmgtImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InspectionmgtImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_THONG_KE_TONG_HOP_KET_QUA_THANH_TRA_HANH_CHINH:
          serviceImpl.thongKeTongHopKetQuaThanhTraHanhChinh((com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_THONG_KE_TONG_HOP_KET_QUA_THANH_TRA_CHUYEN_NGANH:
          serviceImpl.thongKeTongHopKetQuaThanhTraChuyenNganh((com.fds.flex.grpc.InspectionmgtOuterClass.ThongKeRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.InspectionmgtOuterClass.APIResponse>) responseObserver);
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

  private static abstract class InspectionmgtBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InspectionmgtBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.InspectionmgtOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Inspectionmgt");
    }
  }

  private static final class InspectionmgtFileDescriptorSupplier
      extends InspectionmgtBaseDescriptorSupplier {
    InspectionmgtFileDescriptorSupplier() {}
  }

  private static final class InspectionmgtMethodDescriptorSupplier
      extends InspectionmgtBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InspectionmgtMethodDescriptorSupplier(String methodName) {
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
      synchronized (InspectionmgtGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InspectionmgtFileDescriptorSupplier())
              .addMethod(getThongKeTongHopKetQuaThanhTraHanhChinhMethod())
              .addMethod(getThongKeTongHopKetQuaThanhTraChuyenNganhMethod())
              .build();
        }
      }
    }
    return result;
  }
}
