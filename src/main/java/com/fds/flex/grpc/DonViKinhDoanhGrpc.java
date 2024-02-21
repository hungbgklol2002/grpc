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
    comments = "Source: DonViKinhDoanh.proto")
public final class DonViKinhDoanhGrpc {

  private DonViKinhDoanhGrpc() {}

  public static final String SERVICE_NAME = "DonViKinhDoanh";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = DonViKinhDoanhGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (DonViKinhDoanhGrpc.class) {
        if ((getFindByMaDinhDanhMethod = DonViKinhDoanhGrpc.getFindByMaDinhDanhMethod) == null) {
          DonViKinhDoanhGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest, com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DonViKinhDoanh", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DonViKinhDoanhMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest,
      com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getFindByMaSoThueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaSoThue",
      requestType = com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest.class,
      responseType = com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest,
      com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getFindByMaSoThueMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest, com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getFindByMaSoThueMethod;
    if ((getFindByMaSoThueMethod = DonViKinhDoanhGrpc.getFindByMaSoThueMethod) == null) {
      synchronized (DonViKinhDoanhGrpc.class) {
        if ((getFindByMaSoThueMethod = DonViKinhDoanhGrpc.getFindByMaSoThueMethod) == null) {
          DonViKinhDoanhGrpc.getFindByMaSoThueMethod = getFindByMaSoThueMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest, com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DonViKinhDoanh", "findByMaSoThue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DonViKinhDoanhMethodDescriptorSupplier("findByMaSoThue"))
                  .build();
          }
        }
     }
     return getFindByMaSoThueMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest,
      com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getSyncDonViKinhDoanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "syncDonViKinhDoanh",
      requestType = com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest.class,
      responseType = com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest,
      com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getSyncDonViKinhDoanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest, com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> getSyncDonViKinhDoanhMethod;
    if ((getSyncDonViKinhDoanhMethod = DonViKinhDoanhGrpc.getSyncDonViKinhDoanhMethod) == null) {
      synchronized (DonViKinhDoanhGrpc.class) {
        if ((getSyncDonViKinhDoanhMethod = DonViKinhDoanhGrpc.getSyncDonViKinhDoanhMethod) == null) {
          DonViKinhDoanhGrpc.getSyncDonViKinhDoanhMethod = getSyncDonViKinhDoanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest, com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DonViKinhDoanh", "syncDonViKinhDoanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DonViKinhDoanhMethodDescriptorSupplier("syncDonViKinhDoanh"))
                  .build();
          }
        }
     }
     return getSyncDonViKinhDoanhMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DonViKinhDoanhStub newStub(io.grpc.Channel channel) {
    return new DonViKinhDoanhStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DonViKinhDoanhBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new DonViKinhDoanhBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DonViKinhDoanhFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new DonViKinhDoanhFutureStub(channel);
  }

  /**
   */
  public static abstract class DonViKinhDoanhImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void findByMaSoThue(com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaSoThueMethod(), responseObserver);
    }

    /**
     */
    public void syncDonViKinhDoanh(com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getSyncDonViKinhDoanhMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getFindByMaSoThueMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest,
                com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_SO_THUE)))
          .addMethod(
            getSyncDonViKinhDoanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest,
                com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>(
                  this, METHODID_SYNC_DON_VI_KINH_DOANH)))
          .build();
    }
  }

  /**
   */
  public static final class DonViKinhDoanhStub extends io.grpc.stub.AbstractStub<DonViKinhDoanhStub> {
    private DonViKinhDoanhStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DonViKinhDoanhStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DonViKinhDoanhStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DonViKinhDoanhStub(channel, callOptions);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaSoThue(com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaSoThueMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void syncDonViKinhDoanh(com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getSyncDonViKinhDoanhMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DonViKinhDoanhBlockingStub extends io.grpc.stub.AbstractStub<DonViKinhDoanhBlockingStub> {
    private DonViKinhDoanhBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DonViKinhDoanhBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DonViKinhDoanhBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DonViKinhDoanhBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse findByMaSoThue(com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaSoThueMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse syncDonViKinhDoanh(com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest request) {
      return blockingUnaryCall(
          getChannel(), getSyncDonViKinhDoanhMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DonViKinhDoanhFutureStub extends io.grpc.stub.AbstractStub<DonViKinhDoanhFutureStub> {
    private DonViKinhDoanhFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DonViKinhDoanhFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DonViKinhDoanhFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DonViKinhDoanhFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> findByMaSoThue(
        com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaSoThueMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse> syncDonViKinhDoanh(
        com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getSyncDonViKinhDoanhMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_DINH_DANH = 0;
  private static final int METHODID_FIND_BY_MA_SO_THUE = 1;
  private static final int METHODID_SYNC_DON_VI_KINH_DOANH = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DonViKinhDoanhImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DonViKinhDoanhImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.DonViKinhDoanhOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_SO_THUE:
          serviceImpl.findByMaSoThue((com.fds.flex.grpc.DonViKinhDoanhOuterClass.MSTRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_SYNC_DON_VI_KINH_DOANH:
          serviceImpl.syncDonViKinhDoanh((com.fds.flex.grpc.DonViKinhDoanhOuterClass.SyncRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DonViKinhDoanhOuterClass.APIResponse>) responseObserver);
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

  private static abstract class DonViKinhDoanhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DonViKinhDoanhBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.DonViKinhDoanhOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DonViKinhDoanh");
    }
  }

  private static final class DonViKinhDoanhFileDescriptorSupplier
      extends DonViKinhDoanhBaseDescriptorSupplier {
    DonViKinhDoanhFileDescriptorSupplier() {}
  }

  private static final class DonViKinhDoanhMethodDescriptorSupplier
      extends DonViKinhDoanhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DonViKinhDoanhMethodDescriptorSupplier(String methodName) {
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
      synchronized (DonViKinhDoanhGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DonViKinhDoanhFileDescriptorSupplier())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getFindByMaSoThueMethod())
              .addMethod(getSyncDonViKinhDoanhMethod())
              .build();
        }
      }
    }
    return result;
  }
}
