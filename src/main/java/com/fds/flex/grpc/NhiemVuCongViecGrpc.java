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
    comments = "Source: NhiemVuCongViec.proto")
public final class NhiemVuCongViecGrpc {

  private NhiemVuCongViecGrpc() {}

  public static final String SERVICE_NAME = "NhiemVuCongViec";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest,
      com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse> getGetByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getByMaDinhDanh",
      requestType = com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest,
      com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse> getGetByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest, com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse> getGetByMaDinhDanhMethod;
    if ((getGetByMaDinhDanhMethod = NhiemVuCongViecGrpc.getGetByMaDinhDanhMethod) == null) {
      synchronized (NhiemVuCongViecGrpc.class) {
        if ((getGetByMaDinhDanhMethod = NhiemVuCongViecGrpc.getGetByMaDinhDanhMethod) == null) {
          NhiemVuCongViecGrpc.getGetByMaDinhDanhMethod = getGetByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest, com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "NhiemVuCongViec", "getByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new NhiemVuCongViecMethodDescriptorSupplier("getByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getGetByMaDinhDanhMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static NhiemVuCongViecStub newStub(io.grpc.Channel channel) {
    return new NhiemVuCongViecStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static NhiemVuCongViecBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new NhiemVuCongViecBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static NhiemVuCongViecFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new NhiemVuCongViecFutureStub(channel);
  }

  /**
   */
  public static abstract class NhiemVuCongViecImplBase implements io.grpc.BindableService {

    /**
     */
    public void getByMaDinhDanh(com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetByMaDinhDanhMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest,
                com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse>(
                  this, METHODID_GET_BY_MA_DINH_DANH)))
          .build();
    }
  }

  /**
   */
  public static final class NhiemVuCongViecStub extends io.grpc.stub.AbstractStub<NhiemVuCongViecStub> {
    private NhiemVuCongViecStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NhiemVuCongViecStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NhiemVuCongViecStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NhiemVuCongViecStub(channel, callOptions);
    }

    /**
     */
    public void getByMaDinhDanh(com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class NhiemVuCongViecBlockingStub extends io.grpc.stub.AbstractStub<NhiemVuCongViecBlockingStub> {
    private NhiemVuCongViecBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NhiemVuCongViecBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NhiemVuCongViecBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NhiemVuCongViecBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse getByMaDinhDanh(com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetByMaDinhDanhMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class NhiemVuCongViecFutureStub extends io.grpc.stub.AbstractStub<NhiemVuCongViecFutureStub> {
    private NhiemVuCongViecFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NhiemVuCongViecFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NhiemVuCongViecFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NhiemVuCongViecFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse> getByMaDinhDanh(
        com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetByMaDinhDanhMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_BY_MA_DINH_DANH = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final NhiemVuCongViecImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(NhiemVuCongViecImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_BY_MA_DINH_DANH:
          serviceImpl.getByMaDinhDanh((com.fds.flex.grpc.NhiemVuCongViecOuterClass.FindByMaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.NhiemVuCongViecOuterClass.APIResponse>) responseObserver);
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

  private static abstract class NhiemVuCongViecBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    NhiemVuCongViecBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.NhiemVuCongViecOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("NhiemVuCongViec");
    }
  }

  private static final class NhiemVuCongViecFileDescriptorSupplier
      extends NhiemVuCongViecBaseDescriptorSupplier {
    NhiemVuCongViecFileDescriptorSupplier() {}
  }

  private static final class NhiemVuCongViecMethodDescriptorSupplier
      extends NhiemVuCongViecBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    NhiemVuCongViecMethodDescriptorSupplier(String methodName) {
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
      synchronized (NhiemVuCongViecGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new NhiemVuCongViecFileDescriptorSupplier())
              .addMethod(getGetByMaDinhDanhMethod())
              .build();
        }
      }
    }
    return result;
  }
}
