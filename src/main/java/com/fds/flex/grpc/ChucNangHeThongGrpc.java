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
    comments = "Source: ChucNangHeThong.proto")
public final class ChucNangHeThongGrpc {

  private ChucNangHeThongGrpc() {}

  public static final String SERVICE_NAME = "ChucNangHeThong";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest,
      com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getGetPermissionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getPermission",
      requestType = com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest.class,
      responseType = com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest,
      com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getGetPermissionMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest, com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getGetPermissionMethod;
    if ((getGetPermissionMethod = ChucNangHeThongGrpc.getGetPermissionMethod) == null) {
      synchronized (ChucNangHeThongGrpc.class) {
        if ((getGetPermissionMethod = ChucNangHeThongGrpc.getGetPermissionMethod) == null) {
          ChucNangHeThongGrpc.getGetPermissionMethod = getGetPermissionMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest, com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ChucNangHeThong", "getPermission"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ChucNangHeThongMethodDescriptorSupplier("getPermission"))
                  .build();
          }
        }
     }
     return getGetPermissionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest,
      com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getGetRolesWithPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getRolesWithPage",
      requestType = com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest.class,
      responseType = com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest,
      com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getGetRolesWithPageMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest, com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getGetRolesWithPageMethod;
    if ((getGetRolesWithPageMethod = ChucNangHeThongGrpc.getGetRolesWithPageMethod) == null) {
      synchronized (ChucNangHeThongGrpc.class) {
        if ((getGetRolesWithPageMethod = ChucNangHeThongGrpc.getGetRolesWithPageMethod) == null) {
          ChucNangHeThongGrpc.getGetRolesWithPageMethod = getGetRolesWithPageMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest, com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ChucNangHeThong", "getRolesWithPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ChucNangHeThongMethodDescriptorSupplier("getRolesWithPage"))
                  .build();
          }
        }
     }
     return getGetRolesWithPageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ChucNangHeThongStub newStub(io.grpc.Channel channel) {
    return new ChucNangHeThongStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ChucNangHeThongBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ChucNangHeThongBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ChucNangHeThongFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ChucNangHeThongFutureStub(channel);
  }

  /**
   */
  public static abstract class ChucNangHeThongImplBase implements io.grpc.BindableService {

    /**
     */
    public void getPermission(com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetPermissionMethod(), responseObserver);
    }

    /**
     */
    public void getRolesWithPage(com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetRolesWithPageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetPermissionMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest,
                com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse>(
                  this, METHODID_GET_PERMISSION)))
          .addMethod(
            getGetRolesWithPageMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest,
                com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse>(
                  this, METHODID_GET_ROLES_WITH_PAGE)))
          .build();
    }
  }

  /**
   */
  public static final class ChucNangHeThongStub extends io.grpc.stub.AbstractStub<ChucNangHeThongStub> {
    private ChucNangHeThongStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ChucNangHeThongStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChucNangHeThongStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ChucNangHeThongStub(channel, callOptions);
    }

    /**
     */
    public void getPermission(com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetPermissionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getRolesWithPage(com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetRolesWithPageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ChucNangHeThongBlockingStub extends io.grpc.stub.AbstractStub<ChucNangHeThongBlockingStub> {
    private ChucNangHeThongBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ChucNangHeThongBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChucNangHeThongBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ChucNangHeThongBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse getPermission(com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetPermissionMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse getRolesWithPage(com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetRolesWithPageMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ChucNangHeThongFutureStub extends io.grpc.stub.AbstractStub<ChucNangHeThongFutureStub> {
    private ChucNangHeThongFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ChucNangHeThongFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChucNangHeThongFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ChucNangHeThongFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getPermission(
        com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetPermissionMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse> getRolesWithPage(
        com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetRolesWithPageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PERMISSION = 0;
  private static final int METHODID_GET_ROLES_WITH_PAGE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ChucNangHeThongImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ChucNangHeThongImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PERMISSION:
          serviceImpl.getPermission((com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_ROLES_WITH_PAGE:
          serviceImpl.getRolesWithPage((com.fds.flex.grpc.ChucNangHeThongOuterClass.EmptyRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ChucNangHeThongOuterClass.APIResponse>) responseObserver);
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

  private static abstract class ChucNangHeThongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ChucNangHeThongBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.ChucNangHeThongOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ChucNangHeThong");
    }
  }

  private static final class ChucNangHeThongFileDescriptorSupplier
      extends ChucNangHeThongBaseDescriptorSupplier {
    ChucNangHeThongFileDescriptorSupplier() {}
  }

  private static final class ChucNangHeThongMethodDescriptorSupplier
      extends ChucNangHeThongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ChucNangHeThongMethodDescriptorSupplier(String methodName) {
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
      synchronized (ChucNangHeThongGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ChucNangHeThongFileDescriptorSupplier())
              .addMethod(getGetPermissionMethod())
              .addMethod(getGetRolesWithPageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
