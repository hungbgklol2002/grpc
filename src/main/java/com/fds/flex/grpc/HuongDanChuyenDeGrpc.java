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
    comments = "Source: HuongDanChuyenDe.proto")
public final class HuongDanChuyenDeGrpc {

  private HuongDanChuyenDeGrpc() {}

  public static final String SERVICE_NAME = "HuongDanChuyenDe";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest,
      com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse> getFindByNVTKMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByNVTK",
      requestType = com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest.class,
      responseType = com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest,
      com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse> getFindByNVTKMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest, com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse> getFindByNVTKMethod;
    if ((getFindByNVTKMethod = HuongDanChuyenDeGrpc.getFindByNVTKMethod) == null) {
      synchronized (HuongDanChuyenDeGrpc.class) {
        if ((getFindByNVTKMethod = HuongDanChuyenDeGrpc.getFindByNVTKMethod) == null) {
          HuongDanChuyenDeGrpc.getFindByNVTKMethod = getFindByNVTKMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest, com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HuongDanChuyenDe", "findByNVTK"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HuongDanChuyenDeMethodDescriptorSupplier("findByNVTK"))
                  .build();
          }
        }
     }
     return getFindByNVTKMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HuongDanChuyenDeStub newStub(io.grpc.Channel channel) {
    return new HuongDanChuyenDeStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HuongDanChuyenDeBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new HuongDanChuyenDeBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HuongDanChuyenDeFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new HuongDanChuyenDeFutureStub(channel);
  }

  /**
   */
  public static abstract class HuongDanChuyenDeImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByNVTK(com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByNVTKMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByNVTKMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest,
                com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_NVTK)))
          .build();
    }
  }

  /**
   */
  public static final class HuongDanChuyenDeStub extends io.grpc.stub.AbstractStub<HuongDanChuyenDeStub> {
    private HuongDanChuyenDeStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HuongDanChuyenDeStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HuongDanChuyenDeStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HuongDanChuyenDeStub(channel, callOptions);
    }

    /**
     */
    public void findByNVTK(com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByNVTKMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HuongDanChuyenDeBlockingStub extends io.grpc.stub.AbstractStub<HuongDanChuyenDeBlockingStub> {
    private HuongDanChuyenDeBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HuongDanChuyenDeBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HuongDanChuyenDeBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HuongDanChuyenDeBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse findByNVTK(com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByNVTKMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HuongDanChuyenDeFutureStub extends io.grpc.stub.AbstractStub<HuongDanChuyenDeFutureStub> {
    private HuongDanChuyenDeFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HuongDanChuyenDeFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HuongDanChuyenDeFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HuongDanChuyenDeFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse> findByNVTK(
        com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByNVTKMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_NVTK = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HuongDanChuyenDeImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HuongDanChuyenDeImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_NVTK:
          serviceImpl.findByNVTK((com.fds.flex.grpc.HuongDanChuyenDeOuterClass.findByNVTKRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HuongDanChuyenDeOuterClass.APIResponse>) responseObserver);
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

  private static abstract class HuongDanChuyenDeBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HuongDanChuyenDeBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.HuongDanChuyenDeOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HuongDanChuyenDe");
    }
  }

  private static final class HuongDanChuyenDeFileDescriptorSupplier
      extends HuongDanChuyenDeBaseDescriptorSupplier {
    HuongDanChuyenDeFileDescriptorSupplier() {}
  }

  private static final class HuongDanChuyenDeMethodDescriptorSupplier
      extends HuongDanChuyenDeBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HuongDanChuyenDeMethodDescriptorSupplier(String methodName) {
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
      synchronized (HuongDanChuyenDeGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HuongDanChuyenDeFileDescriptorSupplier())
              .addMethod(getFindByNVTKMethod())
              .build();
        }
      }
    }
    return result;
  }
}
