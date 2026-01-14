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
    comments = "Source: DonViLienThong.proto")
public final class DonViLienThongGrpc {

  private DonViLienThongGrpc() {}

  public static final String SERVICE_NAME = "DonViLienThong";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest, com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = DonViLienThongGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (DonViLienThongGrpc.class) {
        if ((getFindByMaDinhDanhMethod = DonViLienThongGrpc.getFindByMaDinhDanhMethod) == null) {
          DonViLienThongGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest, com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DonViLienThong", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DonViLienThongMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DonViLienThongStub newStub(io.grpc.Channel channel) {
    return new DonViLienThongStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DonViLienThongBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new DonViLienThongBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DonViLienThongFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new DonViLienThongFutureStub(channel);
  }

  /**
   */
  public static abstract class DonViLienThongImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .build();
    }
  }

  /**
   */
  public static final class DonViLienThongStub extends io.grpc.stub.AbstractStub<DonViLienThongStub> {
    private DonViLienThongStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DonViLienThongStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DonViLienThongStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DonViLienThongStub(channel, callOptions);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DonViLienThongBlockingStub extends io.grpc.stub.AbstractStub<DonViLienThongBlockingStub> {
    private DonViLienThongBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DonViLienThongBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DonViLienThongBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DonViLienThongBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DonViLienThongFutureStub extends io.grpc.stub.AbstractStub<DonViLienThongFutureStub> {
    private DonViLienThongFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DonViLienThongFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DonViLienThongFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DonViLienThongFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_DINH_DANH = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DonViLienThongImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DonViLienThongImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.DonViLienThongOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViLienThongOuterClass.APIResponse>) responseObserver);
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

  private static abstract class DonViLienThongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DonViLienThongBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.DonViLienThongOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DonViLienThong");
    }
  }

  private static final class DonViLienThongFileDescriptorSupplier
      extends DonViLienThongBaseDescriptorSupplier {
    DonViLienThongFileDescriptorSupplier() {}
  }

  private static final class DonViLienThongMethodDescriptorSupplier
      extends DonViLienThongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DonViLienThongMethodDescriptorSupplier(String methodName) {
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
      synchronized (DonViLienThongGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DonViLienThongFileDescriptorSupplier())
              .addMethod(getFindByMaDinhDanhMethod())
              .build();
        }
      }
    }
    return result;
  }
}
