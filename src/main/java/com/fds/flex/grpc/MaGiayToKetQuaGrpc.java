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
    comments = "Source: MaGiayToKetQua.proto")
public final class MaGiayToKetQuaGrpc {

  private MaGiayToKetQuaGrpc() {}

  public static final String SERVICE_NAME = "MaGiayToKetQua";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest,
      com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse> getSyncMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "sync",
      requestType = com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest.class,
      responseType = com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest,
      com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse> getSyncMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest, com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse> getSyncMethod;
    if ((getSyncMethod = MaGiayToKetQuaGrpc.getSyncMethod) == null) {
      synchronized (MaGiayToKetQuaGrpc.class) {
        if ((getSyncMethod = MaGiayToKetQuaGrpc.getSyncMethod) == null) {
          MaGiayToKetQuaGrpc.getSyncMethod = getSyncMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest, com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "MaGiayToKetQua", "sync"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new MaGiayToKetQuaMethodDescriptorSupplier("sync"))
                  .build();
          }
        }
     }
     return getSyncMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MaGiayToKetQuaStub newStub(io.grpc.Channel channel) {
    return new MaGiayToKetQuaStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MaGiayToKetQuaBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new MaGiayToKetQuaBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MaGiayToKetQuaFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new MaGiayToKetQuaFutureStub(channel);
  }

  /**
   */
  public static abstract class MaGiayToKetQuaImplBase implements io.grpc.BindableService {

    /**
     */
    public void sync(com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getSyncMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSyncMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest,
                com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse>(
                  this, METHODID_SYNC)))
          .build();
    }
  }

  /**
   */
  public static final class MaGiayToKetQuaStub extends io.grpc.stub.AbstractStub<MaGiayToKetQuaStub> {
    private MaGiayToKetQuaStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MaGiayToKetQuaStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MaGiayToKetQuaStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MaGiayToKetQuaStub(channel, callOptions);
    }

    /**
     */
    public void sync(com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getSyncMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MaGiayToKetQuaBlockingStub extends io.grpc.stub.AbstractStub<MaGiayToKetQuaBlockingStub> {
    private MaGiayToKetQuaBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MaGiayToKetQuaBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MaGiayToKetQuaBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MaGiayToKetQuaBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse sync(com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getSyncMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MaGiayToKetQuaFutureStub extends io.grpc.stub.AbstractStub<MaGiayToKetQuaFutureStub> {
    private MaGiayToKetQuaFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private MaGiayToKetQuaFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MaGiayToKetQuaFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new MaGiayToKetQuaFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse> sync(
        com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest request) {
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
    private final MaGiayToKetQuaImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MaGiayToKetQuaImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SYNC:
          serviceImpl.sync((com.fds.flex.grpc.MaGiayToKetQuaOuterClass.SyncObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.MaGiayToKetQuaOuterClass.APIResponse>) responseObserver);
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

  private static abstract class MaGiayToKetQuaBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MaGiayToKetQuaBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.MaGiayToKetQuaOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MaGiayToKetQua");
    }
  }

  private static final class MaGiayToKetQuaFileDescriptorSupplier
      extends MaGiayToKetQuaBaseDescriptorSupplier {
    MaGiayToKetQuaFileDescriptorSupplier() {}
  }

  private static final class MaGiayToKetQuaMethodDescriptorSupplier
      extends MaGiayToKetQuaBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MaGiayToKetQuaMethodDescriptorSupplier(String methodName) {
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
      synchronized (MaGiayToKetQuaGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MaGiayToKetQuaFileDescriptorSupplier())
              .addMethod(getSyncMethod())
              .build();
        }
      }
    }
    return result;
  }
}
