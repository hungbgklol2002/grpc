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
    comments = "Source: BieuMauDienTu.proto")
public final class BieuMauDienTuGrpc {

  private BieuMauDienTuGrpc() {}

  public static final String SERVICE_NAME = "BieuMauDienTu";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest,
      com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse> getFindByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaMuc",
      requestType = com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest.class,
      responseType = com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest,
      com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse> getFindByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest, com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse> getFindByMaMucMethod;
    if ((getFindByMaMucMethod = BieuMauDienTuGrpc.getFindByMaMucMethod) == null) {
      synchronized (BieuMauDienTuGrpc.class) {
        if ((getFindByMaMucMethod = BieuMauDienTuGrpc.getFindByMaMucMethod) == null) {
          BieuMauDienTuGrpc.getFindByMaMucMethod = getFindByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest, com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "BieuMauDienTu", "findByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new BieuMauDienTuMethodDescriptorSupplier("findByMaMuc"))
                  .build();
          }
        }
     }
     return getFindByMaMucMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BieuMauDienTuStub newStub(io.grpc.Channel channel) {
    return new BieuMauDienTuStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BieuMauDienTuBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new BieuMauDienTuBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BieuMauDienTuFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new BieuMauDienTuFutureStub(channel);
  }

  /**
   */
  public static abstract class BieuMauDienTuImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaMuc(com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaMucMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest,
                com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_MUC)))
          .build();
    }
  }

  /**
   */
  public static final class BieuMauDienTuStub extends io.grpc.stub.AbstractStub<BieuMauDienTuStub> {
    private BieuMauDienTuStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BieuMauDienTuStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BieuMauDienTuStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BieuMauDienTuStub(channel, callOptions);
    }

    /**
     */
    public void findByMaMuc(com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaMucMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class BieuMauDienTuBlockingStub extends io.grpc.stub.AbstractStub<BieuMauDienTuBlockingStub> {
    private BieuMauDienTuBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BieuMauDienTuBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BieuMauDienTuBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BieuMauDienTuBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse findByMaMuc(com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaMucMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BieuMauDienTuFutureStub extends io.grpc.stub.AbstractStub<BieuMauDienTuFutureStub> {
    private BieuMauDienTuFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BieuMauDienTuFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BieuMauDienTuFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BieuMauDienTuFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse> findByMaMuc(
        com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaMucMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_MUC = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BieuMauDienTuImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BieuMauDienTuImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_MUC:
          serviceImpl.findByMaMuc((com.fds.flex.grpc.BieuMauDienTuOuterClass.FindByMMRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.BieuMauDienTuOuterClass.APIResponse>) responseObserver);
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

  private static abstract class BieuMauDienTuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BieuMauDienTuBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.BieuMauDienTuOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BieuMauDienTu");
    }
  }

  private static final class BieuMauDienTuFileDescriptorSupplier
      extends BieuMauDienTuBaseDescriptorSupplier {
    BieuMauDienTuFileDescriptorSupplier() {}
  }

  private static final class BieuMauDienTuMethodDescriptorSupplier
      extends BieuMauDienTuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BieuMauDienTuMethodDescriptorSupplier(String methodName) {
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
      synchronized (BieuMauDienTuGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BieuMauDienTuFileDescriptorSupplier())
              .addMethod(getFindByMaMucMethod())
              .build();
        }
      }
    }
    return result;
  }
}
