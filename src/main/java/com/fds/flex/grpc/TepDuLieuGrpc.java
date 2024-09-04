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
    comments = "Source: TepDuLieu.proto")
public final class TepDuLieuGrpc {

  private TepDuLieuGrpc() {}

  public static final String SERVICE_NAME = "TepDuLieu";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest,
      com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getActiveTepDuLieuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "activeTepDuLieu",
      requestType = com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest.class,
      responseType = com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest,
      com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getActiveTepDuLieuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest, com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getActiveTepDuLieuMethod;
    if ((getActiveTepDuLieuMethod = TepDuLieuGrpc.getActiveTepDuLieuMethod) == null) {
      synchronized (TepDuLieuGrpc.class) {
        if ((getActiveTepDuLieuMethod = TepDuLieuGrpc.getActiveTepDuLieuMethod) == null) {
          TepDuLieuGrpc.getActiveTepDuLieuMethod = getActiveTepDuLieuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest, com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TepDuLieu", "activeTepDuLieu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TepDuLieuMethodDescriptorSupplier("activeTepDuLieu"))
                  .build();
          }
        }
     }
     return getActiveTepDuLieuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest,
      com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getCreateTepDuLieuByURLMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createTepDuLieuByURL",
      requestType = com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest.class,
      responseType = com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest,
      com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getCreateTepDuLieuByURLMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest, com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getCreateTepDuLieuByURLMethod;
    if ((getCreateTepDuLieuByURLMethod = TepDuLieuGrpc.getCreateTepDuLieuByURLMethod) == null) {
      synchronized (TepDuLieuGrpc.class) {
        if ((getCreateTepDuLieuByURLMethod = TepDuLieuGrpc.getCreateTepDuLieuByURLMethod) == null) {
          TepDuLieuGrpc.getCreateTepDuLieuByURLMethod = getCreateTepDuLieuByURLMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest, com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TepDuLieu", "createTepDuLieuByURL"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TepDuLieuMethodDescriptorSupplier("createTepDuLieuByURL"))
                  .build();
          }
        }
     }
     return getCreateTepDuLieuByURLMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest,
      com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getDeleteTepDuLieuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "deleteTepDuLieu",
      requestType = com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest.class,
      responseType = com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest,
      com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getDeleteTepDuLieuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest, com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> getDeleteTepDuLieuMethod;
    if ((getDeleteTepDuLieuMethod = TepDuLieuGrpc.getDeleteTepDuLieuMethod) == null) {
      synchronized (TepDuLieuGrpc.class) {
        if ((getDeleteTepDuLieuMethod = TepDuLieuGrpc.getDeleteTepDuLieuMethod) == null) {
          TepDuLieuGrpc.getDeleteTepDuLieuMethod = getDeleteTepDuLieuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest, com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TepDuLieu", "deleteTepDuLieu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TepDuLieuMethodDescriptorSupplier("deleteTepDuLieu"))
                  .build();
          }
        }
     }
     return getDeleteTepDuLieuMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TepDuLieuStub newStub(io.grpc.Channel channel) {
    return new TepDuLieuStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TepDuLieuBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new TepDuLieuBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TepDuLieuFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new TepDuLieuFutureStub(channel);
  }

  /**
   */
  public static abstract class TepDuLieuImplBase implements io.grpc.BindableService {

    /**
     */
    public void activeTepDuLieu(com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getActiveTepDuLieuMethod(), responseObserver);
    }

    /**
     */
    public void createTepDuLieuByURL(com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateTepDuLieuByURLMethod(), responseObserver);
    }

    /**
     */
    public void deleteTepDuLieu(com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDeleteTepDuLieuMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getActiveTepDuLieuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest,
                com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>(
                  this, METHODID_ACTIVE_TEP_DU_LIEU)))
          .addMethod(
            getCreateTepDuLieuByURLMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest,
                com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>(
                  this, METHODID_CREATE_TEP_DU_LIEU_BY_URL)))
          .addMethod(
            getDeleteTepDuLieuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest,
                com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>(
                  this, METHODID_DELETE_TEP_DU_LIEU)))
          .build();
    }
  }

  /**
   */
  public static final class TepDuLieuStub extends io.grpc.stub.AbstractStub<TepDuLieuStub> {
    private TepDuLieuStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TepDuLieuStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TepDuLieuStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TepDuLieuStub(channel, callOptions);
    }

    /**
     */
    public void activeTepDuLieu(com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getActiveTepDuLieuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTepDuLieuByURL(com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateTepDuLieuByURLMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteTepDuLieu(com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDeleteTepDuLieuMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TepDuLieuBlockingStub extends io.grpc.stub.AbstractStub<TepDuLieuBlockingStub> {
    private TepDuLieuBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TepDuLieuBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TepDuLieuBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TepDuLieuBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse activeTepDuLieu(com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getActiveTepDuLieuMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse createTepDuLieuByURL(com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateTepDuLieuByURLMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse deleteTepDuLieu(com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getDeleteTepDuLieuMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TepDuLieuFutureStub extends io.grpc.stub.AbstractStub<TepDuLieuFutureStub> {
    private TepDuLieuFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TepDuLieuFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TepDuLieuFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TepDuLieuFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> activeTepDuLieu(
        com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getActiveTepDuLieuMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> createTepDuLieuByURL(
        com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateTepDuLieuByURLMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse> deleteTepDuLieu(
        com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDeleteTepDuLieuMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ACTIVE_TEP_DU_LIEU = 0;
  private static final int METHODID_CREATE_TEP_DU_LIEU_BY_URL = 1;
  private static final int METHODID_DELETE_TEP_DU_LIEU = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TepDuLieuImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TepDuLieuImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ACTIVE_TEP_DU_LIEU:
          serviceImpl.activeTepDuLieu((com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_TEP_DU_LIEU_BY_URL:
          serviceImpl.createTepDuLieuByURL((com.fds.flex.grpc.TepDuLieuOuterClass.URLRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DELETE_TEP_DU_LIEU:
          serviceImpl.deleteTepDuLieu((com.fds.flex.grpc.TepDuLieuOuterClass.MDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TepDuLieuOuterClass.APIResponse>) responseObserver);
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

  private static abstract class TepDuLieuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TepDuLieuBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.TepDuLieuOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TepDuLieu");
    }
  }

  private static final class TepDuLieuFileDescriptorSupplier
      extends TepDuLieuBaseDescriptorSupplier {
    TepDuLieuFileDescriptorSupplier() {}
  }

  private static final class TepDuLieuMethodDescriptorSupplier
      extends TepDuLieuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TepDuLieuMethodDescriptorSupplier(String methodName) {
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
      synchronized (TepDuLieuGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TepDuLieuFileDescriptorSupplier())
              .addMethod(getActiveTepDuLieuMethod())
              .addMethod(getCreateTepDuLieuByURLMethod())
              .addMethod(getDeleteTepDuLieuMethod())
              .build();
        }
      }
    }
    return result;
  }
}
