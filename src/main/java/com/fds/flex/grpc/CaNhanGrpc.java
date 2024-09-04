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
    comments = "Source: CaNhan.proto")
public final class CaNhanGrpc {

  private CaNhanGrpc() {}

  public static final String SERVICE_NAME = "CaNhan";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.CaNhanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest, com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = CaNhanGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (CaNhanGrpc.class) {
        if ((getFindByMaDinhDanhMethod = CaNhanGrpc.getFindByMaDinhDanhMethod) == null) {
          CaNhanGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest, com.fds.flex.grpc.CaNhanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CaNhan", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CaNhanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CaNhanMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest,
      com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getFindByGiayToTuyThanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByGiayToTuyThan",
      requestType = com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest.class,
      responseType = com.fds.flex.grpc.CaNhanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest,
      com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getFindByGiayToTuyThanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest, com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getFindByGiayToTuyThanMethod;
    if ((getFindByGiayToTuyThanMethod = CaNhanGrpc.getFindByGiayToTuyThanMethod) == null) {
      synchronized (CaNhanGrpc.class) {
        if ((getFindByGiayToTuyThanMethod = CaNhanGrpc.getFindByGiayToTuyThanMethod) == null) {
          CaNhanGrpc.getFindByGiayToTuyThanMethod = getFindByGiayToTuyThanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest, com.fds.flex.grpc.CaNhanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CaNhan", "findByGiayToTuyThan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CaNhanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CaNhanMethodDescriptorSupplier("findByGiayToTuyThan"))
                  .build();
          }
        }
     }
     return getFindByGiayToTuyThanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.SyncRequest,
      com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getSyncCaNhanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "syncCaNhan",
      requestType = com.fds.flex.grpc.CaNhanOuterClass.SyncRequest.class,
      responseType = com.fds.flex.grpc.CaNhanOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.SyncRequest,
      com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getSyncCaNhanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CaNhanOuterClass.SyncRequest, com.fds.flex.grpc.CaNhanOuterClass.APIResponse> getSyncCaNhanMethod;
    if ((getSyncCaNhanMethod = CaNhanGrpc.getSyncCaNhanMethod) == null) {
      synchronized (CaNhanGrpc.class) {
        if ((getSyncCaNhanMethod = CaNhanGrpc.getSyncCaNhanMethod) == null) {
          CaNhanGrpc.getSyncCaNhanMethod = getSyncCaNhanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CaNhanOuterClass.SyncRequest, com.fds.flex.grpc.CaNhanOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CaNhan", "syncCaNhan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CaNhanOuterClass.SyncRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CaNhanOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CaNhanMethodDescriptorSupplier("syncCaNhan"))
                  .build();
          }
        }
     }
     return getSyncCaNhanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CaNhanStub newStub(io.grpc.Channel channel) {
    return new CaNhanStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CaNhanBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new CaNhanBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CaNhanFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new CaNhanFutureStub(channel);
  }

  /**
   */
  public static abstract class CaNhanImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void findByGiayToTuyThan(com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByGiayToTuyThanMethod(), responseObserver);
    }

    /**
     */
    public void syncCaNhan(com.fds.flex.grpc.CaNhanOuterClass.SyncRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getSyncCaNhanMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.CaNhanOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getFindByGiayToTuyThanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest,
                com.fds.flex.grpc.CaNhanOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_GIAY_TO_TUY_THAN)))
          .addMethod(
            getSyncCaNhanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CaNhanOuterClass.SyncRequest,
                com.fds.flex.grpc.CaNhanOuterClass.APIResponse>(
                  this, METHODID_SYNC_CA_NHAN)))
          .build();
    }
  }

  /**
   */
  public static final class CaNhanStub extends io.grpc.stub.AbstractStub<CaNhanStub> {
    private CaNhanStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CaNhanStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CaNhanStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CaNhanStub(channel, callOptions);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByGiayToTuyThan(com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByGiayToTuyThanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void syncCaNhan(com.fds.flex.grpc.CaNhanOuterClass.SyncRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getSyncCaNhanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CaNhanBlockingStub extends io.grpc.stub.AbstractStub<CaNhanBlockingStub> {
    private CaNhanBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CaNhanBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CaNhanBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CaNhanBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.CaNhanOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CaNhanOuterClass.APIResponse findByGiayToTuyThan(com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByGiayToTuyThanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CaNhanOuterClass.APIResponse syncCaNhan(com.fds.flex.grpc.CaNhanOuterClass.SyncRequest request) {
      return blockingUnaryCall(
          getChannel(), getSyncCaNhanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CaNhanFutureStub extends io.grpc.stub.AbstractStub<CaNhanFutureStub> {
    private CaNhanFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CaNhanFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CaNhanFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CaNhanFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> findByGiayToTuyThan(
        com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByGiayToTuyThanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CaNhanOuterClass.APIResponse> syncCaNhan(
        com.fds.flex.grpc.CaNhanOuterClass.SyncRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getSyncCaNhanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_DINH_DANH = 0;
  private static final int METHODID_FIND_BY_GIAY_TO_TUY_THAN = 1;
  private static final int METHODID_SYNC_CA_NHAN = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CaNhanImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CaNhanImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.CaNhanOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_GIAY_TO_TUY_THAN:
          serviceImpl.findByGiayToTuyThan((com.fds.flex.grpc.CaNhanOuterClass.SoGiayRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_SYNC_CA_NHAN:
          serviceImpl.syncCaNhan((com.fds.flex.grpc.CaNhanOuterClass.SyncRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CaNhanOuterClass.APIResponse>) responseObserver);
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

  private static abstract class CaNhanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CaNhanBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.CaNhanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CaNhan");
    }
  }

  private static final class CaNhanFileDescriptorSupplier
      extends CaNhanBaseDescriptorSupplier {
    CaNhanFileDescriptorSupplier() {}
  }

  private static final class CaNhanMethodDescriptorSupplier
      extends CaNhanBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CaNhanMethodDescriptorSupplier(String methodName) {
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
      synchronized (CaNhanGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CaNhanFileDescriptorSupplier())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getFindByGiayToTuyThanMethod())
              .addMethod(getSyncCaNhanMethod())
              .build();
        }
      }
    }
    return result;
  }
}
