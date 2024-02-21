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
    comments = "Source: HoSoNghiepVu.proto")
public final class HoSoNghiepVuGrpc {

  private HoSoNghiepVuGrpc() {}

  public static final String SERVICE_NAME = "HoSoNghiepVu";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getAddDanhMucGiayToMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addDanhMucGiayTo",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getAddDanhMucGiayToMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getAddDanhMucGiayToMethod;
    if ((getAddDanhMucGiayToMethod = HoSoNghiepVuGrpc.getAddDanhMucGiayToMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getAddDanhMucGiayToMethod = HoSoNghiepVuGrpc.getAddDanhMucGiayToMethod) == null) {
          HoSoNghiepVuGrpc.getAddDanhMucGiayToMethod = getAddDanhMucGiayToMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "addDanhMucGiayTo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("addDanhMucGiayTo"))
                  .build();
          }
        }
     }
     return getAddDanhMucGiayToMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HoSoNghiepVuStub newStub(io.grpc.Channel channel) {
    return new HoSoNghiepVuStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HoSoNghiepVuBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new HoSoNghiepVuBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HoSoNghiepVuFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new HoSoNghiepVuFutureStub(channel);
  }

  /**
   */
  public static abstract class HoSoNghiepVuImplBase implements io.grpc.BindableService {

    /**
     */
    public void addDanhMucGiayTo(com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddDanhMucGiayToMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAddDanhMucGiayToMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_ADD_DANH_MUC_GIAY_TO)))
          .build();
    }
  }

  /**
   */
  public static final class HoSoNghiepVuStub extends io.grpc.stub.AbstractStub<HoSoNghiepVuStub> {
    private HoSoNghiepVuStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoNghiepVuStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoNghiepVuStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoNghiepVuStub(channel, callOptions);
    }

    /**
     */
    public void addDanhMucGiayTo(com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddDanhMucGiayToMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HoSoNghiepVuBlockingStub extends io.grpc.stub.AbstractStub<HoSoNghiepVuBlockingStub> {
    private HoSoNghiepVuBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoNghiepVuBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoNghiepVuBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoNghiepVuBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse addDanhMucGiayTo(com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddDanhMucGiayToMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HoSoNghiepVuFutureStub extends io.grpc.stub.AbstractStub<HoSoNghiepVuFutureStub> {
    private HoSoNghiepVuFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoNghiepVuFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoNghiepVuFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoNghiepVuFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> addDanhMucGiayTo(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddDanhMucGiayToMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ADD_DANH_MUC_GIAY_TO = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HoSoNghiepVuImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HoSoNghiepVuImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ADD_DANH_MUC_GIAY_TO:
          serviceImpl.addDanhMucGiayTo((com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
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

  private static abstract class HoSoNghiepVuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HoSoNghiepVuBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.HoSoNghiepVuOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HoSoNghiepVu");
    }
  }

  private static final class HoSoNghiepVuFileDescriptorSupplier
      extends HoSoNghiepVuBaseDescriptorSupplier {
    HoSoNghiepVuFileDescriptorSupplier() {}
  }

  private static final class HoSoNghiepVuMethodDescriptorSupplier
      extends HoSoNghiepVuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HoSoNghiepVuMethodDescriptorSupplier(String methodName) {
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
      synchronized (HoSoNghiepVuGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HoSoNghiepVuFileDescriptorSupplier())
              .addMethod(getAddDanhMucGiayToMethod())
              .build();
        }
      }
    }
    return result;
  }
}
