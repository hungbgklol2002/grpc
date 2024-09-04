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
    comments = "Source: HoSoBaoCao.proto")
public final class HoSoBaoCaoGrpc {

  private HoSoBaoCaoGrpc() {}

  public static final String SERVICE_NAME = "HoSoBaoCao";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest,
      com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest.class,
      responseType = com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest,
      com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest, com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = HoSoBaoCaoGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (HoSoBaoCaoGrpc.class) {
        if ((getFindByMaDinhDanhMethod = HoSoBaoCaoGrpc.getFindByMaDinhDanhMethod) == null) {
          HoSoBaoCaoGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest, com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoBaoCao", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoBaoCaoMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HoSoBaoCaoStub newStub(io.grpc.Channel channel) {
    return new HoSoBaoCaoStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HoSoBaoCaoBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new HoSoBaoCaoBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HoSoBaoCaoFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new HoSoBaoCaoFutureStub(channel);
  }

  /**
   */
  public static abstract class HoSoBaoCaoImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest,
                com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .build();
    }
  }

  /**
   */
  public static final class HoSoBaoCaoStub extends io.grpc.stub.AbstractStub<HoSoBaoCaoStub> {
    private HoSoBaoCaoStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoBaoCaoStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoBaoCaoStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoBaoCaoStub(channel, callOptions);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HoSoBaoCaoBlockingStub extends io.grpc.stub.AbstractStub<HoSoBaoCaoBlockingStub> {
    private HoSoBaoCaoBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoBaoCaoBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoBaoCaoBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoBaoCaoBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HoSoBaoCaoFutureStub extends io.grpc.stub.AbstractStub<HoSoBaoCaoFutureStub> {
    private HoSoBaoCaoFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoBaoCaoFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoBaoCaoFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoBaoCaoFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest request) {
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
    private final HoSoBaoCaoImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HoSoBaoCaoImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.HoSoBaoCaoOuterClass.MaDinhDanhListRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoBaoCaoOuterClass.APIResponse>) responseObserver);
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

  private static abstract class HoSoBaoCaoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HoSoBaoCaoBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.HoSoBaoCaoOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HoSoBaoCao");
    }
  }

  private static final class HoSoBaoCaoFileDescriptorSupplier
      extends HoSoBaoCaoBaseDescriptorSupplier {
    HoSoBaoCaoFileDescriptorSupplier() {}
  }

  private static final class HoSoBaoCaoMethodDescriptorSupplier
      extends HoSoBaoCaoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HoSoBaoCaoMethodDescriptorSupplier(String methodName) {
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
      synchronized (HoSoBaoCaoGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HoSoBaoCaoFileDescriptorSupplier())
              .addMethod(getFindByMaDinhDanhMethod())
              .build();
        }
      }
    }
    return result;
  }
}
