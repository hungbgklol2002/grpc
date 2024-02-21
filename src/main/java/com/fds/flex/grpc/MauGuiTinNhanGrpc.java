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
    comments = "Source: MauGuiTinNhan.proto")
public final class MauGuiTinNhanGrpc {

  private MauGuiTinNhanGrpc() {}

  public static final String SERVICE_NAME = "MauGuiTinNhan";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest,
      com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse> getGetByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getByMaMuc",
      requestType = com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest.class,
      responseType = com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest,
      com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse> getGetByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest, com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse> getGetByMaMucMethod;
    if ((getGetByMaMucMethod = MauGuiTinNhanGrpc.getGetByMaMucMethod) == null) {
      synchronized (MauGuiTinNhanGrpc.class) {
        if ((getGetByMaMucMethod = MauGuiTinNhanGrpc.getGetByMaMucMethod) == null) {
          MauGuiTinNhanGrpc.getGetByMaMucMethod = getGetByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest, com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "MauGuiTinNhan", "getByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new MauGuiTinNhanMethodDescriptorSupplier("getByMaMuc"))
                  .build();
          }
        }
     }
     return getGetByMaMucMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MauGuiTinNhanStub newStub(io.grpc.Channel channel) {
    return new MauGuiTinNhanStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MauGuiTinNhanBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new MauGuiTinNhanBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MauGuiTinNhanFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new MauGuiTinNhanFutureStub(channel);
  }

  /**
   */
  public static abstract class MauGuiTinNhanImplBase implements io.grpc.BindableService {

    /**
     */
    public void getByMaMuc(com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetByMaMucMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest,
                com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse>(
                  this, METHODID_GET_BY_MA_MUC)))
          .build();
    }
  }

  /**
   */
  public static final class MauGuiTinNhanStub extends io.grpc.stub.AbstractStub<MauGuiTinNhanStub> {
    private MauGuiTinNhanStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MauGuiTinNhanStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MauGuiTinNhanStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MauGuiTinNhanStub(channel, callOptions);
    }

    /**
     */
    public void getByMaMuc(com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetByMaMucMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MauGuiTinNhanBlockingStub extends io.grpc.stub.AbstractStub<MauGuiTinNhanBlockingStub> {
    private MauGuiTinNhanBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MauGuiTinNhanBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MauGuiTinNhanBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MauGuiTinNhanBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse getByMaMuc(com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetByMaMucMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MauGuiTinNhanFutureStub extends io.grpc.stub.AbstractStub<MauGuiTinNhanFutureStub> {
    private MauGuiTinNhanFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MauGuiTinNhanFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MauGuiTinNhanFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MauGuiTinNhanFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse> getByMaMuc(
        com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetByMaMucMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_BY_MA_MUC = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MauGuiTinNhanImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MauGuiTinNhanImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_BY_MA_MUC:
          serviceImpl.getByMaMuc((com.fds.flex.grpc.MauGuiTinNhanOuterClass.MaMucRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.MauGuiTinNhanOuterClass.APIResponse>) responseObserver);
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

  private static abstract class MauGuiTinNhanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MauGuiTinNhanBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.MauGuiTinNhanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MauGuiTinNhan");
    }
  }

  private static final class MauGuiTinNhanFileDescriptorSupplier
      extends MauGuiTinNhanBaseDescriptorSupplier {
    MauGuiTinNhanFileDescriptorSupplier() {}
  }

  private static final class MauGuiTinNhanMethodDescriptorSupplier
      extends MauGuiTinNhanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MauGuiTinNhanMethodDescriptorSupplier(String methodName) {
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
      synchronized (MauGuiTinNhanGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MauGuiTinNhanFileDescriptorSupplier())
              .addMethod(getGetByMaMucMethod())
              .build();
        }
      }
    }
    return result;
  }
}
