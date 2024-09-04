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
    comments = "Source: VaiTroSuDung.proto")
public final class VaiTroSuDungGrpc {

  private VaiTroSuDungGrpc() {}

  public static final String SERVICE_NAME = "VaiTroSuDung";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest,
      com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse> getGetVaiTroByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getVaiTroByMaMuc",
      requestType = com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest.class,
      responseType = com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest,
      com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse> getGetVaiTroByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest, com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse> getGetVaiTroByMaMucMethod;
    if ((getGetVaiTroByMaMucMethod = VaiTroSuDungGrpc.getGetVaiTroByMaMucMethod) == null) {
      synchronized (VaiTroSuDungGrpc.class) {
        if ((getGetVaiTroByMaMucMethod = VaiTroSuDungGrpc.getGetVaiTroByMaMucMethod) == null) {
          VaiTroSuDungGrpc.getGetVaiTroByMaMucMethod = getGetVaiTroByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest, com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "VaiTroSuDung", "getVaiTroByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new VaiTroSuDungMethodDescriptorSupplier("getVaiTroByMaMuc"))
                  .build();
          }
        }
     }
     return getGetVaiTroByMaMucMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static VaiTroSuDungStub newStub(io.grpc.Channel channel) {
    return new VaiTroSuDungStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static VaiTroSuDungBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new VaiTroSuDungBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static VaiTroSuDungFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new VaiTroSuDungFutureStub(channel);
  }

  /**
   */
  public static abstract class VaiTroSuDungImplBase implements io.grpc.BindableService {

    /**
     */
    public void getVaiTroByMaMuc(com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetVaiTroByMaMucMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetVaiTroByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest,
                com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse>(
                  this, METHODID_GET_VAI_TRO_BY_MA_MUC)))
          .build();
    }
  }

  /**
   */
  public static final class VaiTroSuDungStub extends io.grpc.stub.AbstractStub<VaiTroSuDungStub> {
    private VaiTroSuDungStub(io.grpc.Channel channel) {
      super(channel);
    }

    private VaiTroSuDungStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VaiTroSuDungStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new VaiTroSuDungStub(channel, callOptions);
    }

    /**
     */
    public void getVaiTroByMaMuc(com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetVaiTroByMaMucMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class VaiTroSuDungBlockingStub extends io.grpc.stub.AbstractStub<VaiTroSuDungBlockingStub> {
    private VaiTroSuDungBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private VaiTroSuDungBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VaiTroSuDungBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new VaiTroSuDungBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse getVaiTroByMaMuc(com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetVaiTroByMaMucMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class VaiTroSuDungFutureStub extends io.grpc.stub.AbstractStub<VaiTroSuDungFutureStub> {
    private VaiTroSuDungFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private VaiTroSuDungFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected VaiTroSuDungFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new VaiTroSuDungFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse> getVaiTroByMaMuc(
        com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetVaiTroByMaMucMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_VAI_TRO_BY_MA_MUC = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final VaiTroSuDungImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(VaiTroSuDungImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_VAI_TRO_BY_MA_MUC:
          serviceImpl.getVaiTroByMaMuc((com.fds.flex.grpc.VaiTroSuDungOuterClass.MaMucRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.VaiTroSuDungOuterClass.APIResponse>) responseObserver);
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

  private static abstract class VaiTroSuDungBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    VaiTroSuDungBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.VaiTroSuDungOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("VaiTroSuDung");
    }
  }

  private static final class VaiTroSuDungFileDescriptorSupplier
      extends VaiTroSuDungBaseDescriptorSupplier {
    VaiTroSuDungFileDescriptorSupplier() {}
  }

  private static final class VaiTroSuDungMethodDescriptorSupplier
      extends VaiTroSuDungBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    VaiTroSuDungMethodDescriptorSupplier(String methodName) {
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
      synchronized (VaiTroSuDungGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new VaiTroSuDungFileDescriptorSupplier())
              .addMethod(getGetVaiTroByMaMucMethod())
              .build();
        }
      }
    }
    return result;
  }
}
