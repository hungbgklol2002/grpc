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
    comments = "Source: MaThanhPhanHoSo.proto")
public final class MaThanhPhanHoSoGrpc {

  private MaThanhPhanHoSoGrpc() {}

  public static final String SERVICE_NAME = "MaThanhPhanHoSo";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest,
      com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse> getSyncMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "sync",
      requestType = com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest.class,
      responseType = com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest,
      com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse> getSyncMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest, com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse> getSyncMethod;
    if ((getSyncMethod = MaThanhPhanHoSoGrpc.getSyncMethod) == null) {
      synchronized (MaThanhPhanHoSoGrpc.class) {
        if ((getSyncMethod = MaThanhPhanHoSoGrpc.getSyncMethod) == null) {
          MaThanhPhanHoSoGrpc.getSyncMethod = getSyncMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest, com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "MaThanhPhanHoSo", "sync"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new MaThanhPhanHoSoMethodDescriptorSupplier("sync"))
                  .build();
          }
        }
     }
     return getSyncMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MaThanhPhanHoSoStub newStub(io.grpc.Channel channel) {
    return new MaThanhPhanHoSoStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MaThanhPhanHoSoBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new MaThanhPhanHoSoBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MaThanhPhanHoSoFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new MaThanhPhanHoSoFutureStub(channel);
  }

  /**
   */
  public static abstract class MaThanhPhanHoSoImplBase implements io.grpc.BindableService {

    /**
     */
    public void sync(com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getSyncMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSyncMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest,
                com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse>(
                  this, METHODID_SYNC)))
          .build();
    }
  }

  /**
   */
  public static final class MaThanhPhanHoSoStub extends io.grpc.stub.AbstractStub<MaThanhPhanHoSoStub> {
    private MaThanhPhanHoSoStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MaThanhPhanHoSoStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MaThanhPhanHoSoStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MaThanhPhanHoSoStub(channel, callOptions);
    }

    /**
     */
    public void sync(com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getSyncMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MaThanhPhanHoSoBlockingStub extends io.grpc.stub.AbstractStub<MaThanhPhanHoSoBlockingStub> {
    private MaThanhPhanHoSoBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MaThanhPhanHoSoBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MaThanhPhanHoSoBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MaThanhPhanHoSoBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse sync(com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getSyncMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MaThanhPhanHoSoFutureStub extends io.grpc.stub.AbstractStub<MaThanhPhanHoSoFutureStub> {
    private MaThanhPhanHoSoFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MaThanhPhanHoSoFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MaThanhPhanHoSoFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MaThanhPhanHoSoFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse> sync(
        com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getSyncMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SYNC = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MaThanhPhanHoSoImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MaThanhPhanHoSoImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SYNC:
          serviceImpl.sync((com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.SyncObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.APIResponse>) responseObserver);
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

  private static abstract class MaThanhPhanHoSoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MaThanhPhanHoSoBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.MaThanhPhanHoSoOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MaThanhPhanHoSo");
    }
  }

  private static final class MaThanhPhanHoSoFileDescriptorSupplier
      extends MaThanhPhanHoSoBaseDescriptorSupplier {
    MaThanhPhanHoSoFileDescriptorSupplier() {}
  }

  private static final class MaThanhPhanHoSoMethodDescriptorSupplier
      extends MaThanhPhanHoSoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MaThanhPhanHoSoMethodDescriptorSupplier(String methodName) {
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
      synchronized (MaThanhPhanHoSoGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MaThanhPhanHoSoFileDescriptorSupplier())
              .addMethod(getSyncMethod())
              .build();
        }
      }
    }
    return result;
  }
}
