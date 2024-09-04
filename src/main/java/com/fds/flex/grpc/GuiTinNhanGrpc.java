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
    comments = "Source: GuiTinNhan.proto")
public final class GuiTinNhanGrpc {

  private GuiTinNhanGrpc() {}

  public static final String SERVICE_NAME = "GuiTinNhan";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest,
      com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse> getCreateGuiTinNhanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createGuiTinNhan",
      requestType = com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest.class,
      responseType = com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest,
      com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse> getCreateGuiTinNhanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest, com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse> getCreateGuiTinNhanMethod;
    if ((getCreateGuiTinNhanMethod = GuiTinNhanGrpc.getCreateGuiTinNhanMethod) == null) {
      synchronized (GuiTinNhanGrpc.class) {
        if ((getCreateGuiTinNhanMethod = GuiTinNhanGrpc.getCreateGuiTinNhanMethod) == null) {
          GuiTinNhanGrpc.getCreateGuiTinNhanMethod = getCreateGuiTinNhanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest, com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GuiTinNhan", "createGuiTinNhan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GuiTinNhanMethodDescriptorSupplier("createGuiTinNhan"))
                  .build();
          }
        }
     }
     return getCreateGuiTinNhanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GuiTinNhanStub newStub(io.grpc.Channel channel) {
    return new GuiTinNhanStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GuiTinNhanBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new GuiTinNhanBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GuiTinNhanFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new GuiTinNhanFutureStub(channel);
  }

  /**
   */
  public static abstract class GuiTinNhanImplBase implements io.grpc.BindableService {

    /**
     */
    public void createGuiTinNhan(com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateGuiTinNhanMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateGuiTinNhanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest,
                com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse>(
                  this, METHODID_CREATE_GUI_TIN_NHAN)))
          .build();
    }
  }

  /**
   */
  public static final class GuiTinNhanStub extends io.grpc.stub.AbstractStub<GuiTinNhanStub> {
    private GuiTinNhanStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GuiTinNhanStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GuiTinNhanStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GuiTinNhanStub(channel, callOptions);
    }

    /**
     */
    public void createGuiTinNhan(com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateGuiTinNhanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class GuiTinNhanBlockingStub extends io.grpc.stub.AbstractStub<GuiTinNhanBlockingStub> {
    private GuiTinNhanBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GuiTinNhanBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GuiTinNhanBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GuiTinNhanBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse createGuiTinNhan(com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateGuiTinNhanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class GuiTinNhanFutureStub extends io.grpc.stub.AbstractStub<GuiTinNhanFutureStub> {
    private GuiTinNhanFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GuiTinNhanFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GuiTinNhanFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GuiTinNhanFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse> createGuiTinNhan(
        com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateGuiTinNhanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_GUI_TIN_NHAN = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GuiTinNhanImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GuiTinNhanImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_GUI_TIN_NHAN:
          serviceImpl.createGuiTinNhan((com.fds.flex.grpc.GuiTinNhanOuterClass.BodyRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GuiTinNhanOuterClass.APIResponse>) responseObserver);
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

  private static abstract class GuiTinNhanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GuiTinNhanBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.GuiTinNhanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GuiTinNhan");
    }
  }

  private static final class GuiTinNhanFileDescriptorSupplier
      extends GuiTinNhanBaseDescriptorSupplier {
    GuiTinNhanFileDescriptorSupplier() {}
  }

  private static final class GuiTinNhanMethodDescriptorSupplier
      extends GuiTinNhanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GuiTinNhanMethodDescriptorSupplier(String methodName) {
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
      synchronized (GuiTinNhanGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GuiTinNhanFileDescriptorSupplier())
              .addMethod(getCreateGuiTinNhanMethod())
              .build();
        }
      }
    }
    return result;
  }
}
