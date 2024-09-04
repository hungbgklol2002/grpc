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
    comments = "Source: PhongBan.proto")
public final class PhongBanGrpc {

  private PhongBanGrpc() {}

  public static final String SERVICE_NAME = "PhongBan";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "create",
      requestType = com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest.class,
      responseType = com.fds.flex.grpc.PhongBanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getCreateMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getCreateMethod;
    if ((getCreateMethod = PhongBanGrpc.getCreateMethod) == null) {
      synchronized (PhongBanGrpc.class) {
        if ((getCreateMethod = PhongBanGrpc.getCreateMethod) == null) {
          PhongBanGrpc.getCreateMethod = getCreateMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "PhongBan", "create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new PhongBanMethodDescriptorSupplier("create"))
                  .build();
          }
        }
     }
     return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "update",
      requestType = com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest.class,
      responseType = com.fds.flex.grpc.PhongBanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getUpdateMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getUpdateMethod;
    if ((getUpdateMethod = PhongBanGrpc.getUpdateMethod) == null) {
      synchronized (PhongBanGrpc.class) {
        if ((getUpdateMethod = PhongBanGrpc.getUpdateMethod) == null) {
          PhongBanGrpc.getUpdateMethod = getUpdateMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "PhongBan", "update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new PhongBanMethodDescriptorSupplier("update"))
                  .build();
          }
        }
     }
     return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.PhongBanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = PhongBanGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (PhongBanGrpc.class) {
        if ((getFindByMaDinhDanhMethod = PhongBanGrpc.getFindByMaDinhDanhMethod) == null) {
          PhongBanGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "PhongBan", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new PhongBanMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindByCanBoMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByCanBoMaDinhDanh",
      requestType = com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.PhongBanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindByCanBoMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindByCanBoMaDinhDanhMethod;
    if ((getFindByCanBoMaDinhDanhMethod = PhongBanGrpc.getFindByCanBoMaDinhDanhMethod) == null) {
      synchronized (PhongBanGrpc.class) {
        if ((getFindByCanBoMaDinhDanhMethod = PhongBanGrpc.getFindByCanBoMaDinhDanhMethod) == null) {
          PhongBanGrpc.getFindByCanBoMaDinhDanhMethod = getFindByCanBoMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "PhongBan", "findByCanBoMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new PhongBanMethodDescriptorSupplier("findByCanBoMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByCanBoMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindVaiTroSuDungByCanBoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findVaiTroSuDungByCanBo",
      requestType = com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.PhongBanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindVaiTroSuDungByCanBoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse> getFindVaiTroSuDungByCanBoMethod;
    if ((getFindVaiTroSuDungByCanBoMethod = PhongBanGrpc.getFindVaiTroSuDungByCanBoMethod) == null) {
      synchronized (PhongBanGrpc.class) {
        if ((getFindVaiTroSuDungByCanBoMethod = PhongBanGrpc.getFindVaiTroSuDungByCanBoMethod) == null) {
          PhongBanGrpc.getFindVaiTroSuDungByCanBoMethod = getFindVaiTroSuDungByCanBoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.PhongBanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "PhongBan", "findVaiTroSuDungByCanBo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.PhongBanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new PhongBanMethodDescriptorSupplier("findVaiTroSuDungByCanBo"))
                  .build();
          }
        }
     }
     return getFindVaiTroSuDungByCanBoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PhongBanStub newStub(io.grpc.Channel channel) {
    return new PhongBanStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PhongBanBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new PhongBanBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PhongBanFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new PhongBanFutureStub(channel);
  }

  /**
   */
  public static abstract class PhongBanImplBase implements io.grpc.BindableService {

    /**
     */
    public void create(com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     */
    public void update(com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void findByCanBoMaDinhDanh(com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByCanBoMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void findVaiTroSuDungByCanBo(com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindVaiTroSuDungByCanBoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest,
                com.fds.flex.grpc.PhongBanOuterClass.APIResponse>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest,
                com.fds.flex.grpc.PhongBanOuterClass.APIResponse>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest,
                com.fds.flex.grpc.PhongBanOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getFindByCanBoMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest,
                com.fds.flex.grpc.PhongBanOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_CAN_BO_MA_DINH_DANH)))
          .addMethod(
            getFindVaiTroSuDungByCanBoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.PhongBanOuterClass.APIResponse>(
                  this, METHODID_FIND_VAI_TRO_SU_DUNG_BY_CAN_BO)))
          .build();
    }
  }

  /**
   */
  public static final class PhongBanStub extends io.grpc.stub.AbstractStub<PhongBanStub> {
    private PhongBanStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PhongBanStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PhongBanStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PhongBanStub(channel, callOptions);
    }

    /**
     */
    public void create(com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void update(com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByCanBoMaDinhDanh(com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByCanBoMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findVaiTroSuDungByCanBo(com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindVaiTroSuDungByCanBoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PhongBanBlockingStub extends io.grpc.stub.AbstractStub<PhongBanBlockingStub> {
    private PhongBanBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PhongBanBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PhongBanBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PhongBanBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.PhongBanOuterClass.APIResponse create(com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.PhongBanOuterClass.APIResponse update(com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.PhongBanOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.PhongBanOuterClass.APIResponse findByCanBoMaDinhDanh(com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByCanBoMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.PhongBanOuterClass.APIResponse findVaiTroSuDungByCanBo(com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindVaiTroSuDungByCanBoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PhongBanFutureStub extends io.grpc.stub.AbstractStub<PhongBanFutureStub> {
    private PhongBanFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private PhongBanFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PhongBanFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new PhongBanFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> create(
        com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> update(
        com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> findByCanBoMaDinhDanh(
        com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByCanBoMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.PhongBanOuterClass.APIResponse> findVaiTroSuDungByCanBo(
        com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindVaiTroSuDungByCanBoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_UPDATE = 1;
  private static final int METHODID_FIND_BY_MA_DINH_DANH = 2;
  private static final int METHODID_FIND_BY_CAN_BO_MA_DINH_DANH = 3;
  private static final int METHODID_FIND_VAI_TRO_SU_DUNG_BY_CAN_BO = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PhongBanImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PhongBanImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((com.fds.flex.grpc.PhongBanOuterClass.CreateObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((com.fds.flex.grpc.PhongBanOuterClass.UpdateObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.PhongBanOuterClass.FindByMaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_CAN_BO_MA_DINH_DANH:
          serviceImpl.findByCanBoMaDinhDanh((com.fds.flex.grpc.PhongBanOuterClass.FindByCanBoMaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_VAI_TRO_SU_DUNG_BY_CAN_BO:
          serviceImpl.findVaiTroSuDungByCanBo((com.fds.flex.grpc.PhongBanOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.PhongBanOuterClass.APIResponse>) responseObserver);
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

  private static abstract class PhongBanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PhongBanBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.PhongBanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PhongBan");
    }
  }

  private static final class PhongBanFileDescriptorSupplier
      extends PhongBanBaseDescriptorSupplier {
    PhongBanFileDescriptorSupplier() {}
  }

  private static final class PhongBanMethodDescriptorSupplier
      extends PhongBanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PhongBanMethodDescriptorSupplier(String methodName) {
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
      synchronized (PhongBanGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PhongBanFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getFindByCanBoMaDinhDanhMethod())
              .addMethod(getFindVaiTroSuDungByCanBoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
