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
    comments = "Source: CanBo.proto")
public final class CanBoGrpc {

  private CanBoGrpc() {}

  public static final String SERVICE_NAME = "CanBo";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest.class,
      responseType = com.fds.flex.grpc.CanBoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = CanBoGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (CanBoGrpc.class) {
        if ((getFindByMaDinhDanhMethod = CanBoGrpc.getFindByMaDinhDanhMethod) == null) {
          CanBoGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CanBo", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CanBoMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getChangeLogsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "changeLogs",
      requestType = com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest.class,
      responseType = com.fds.flex.grpc.CanBoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getChangeLogsMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse> getChangeLogsMethod;
    if ((getChangeLogsMethod = CanBoGrpc.getChangeLogsMethod) == null) {
      synchronized (CanBoGrpc.class) {
        if ((getChangeLogsMethod = CanBoGrpc.getChangeLogsMethod) == null) {
          CanBoGrpc.getChangeLogsMethod = getChangeLogsMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CanBo", "changeLogs"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CanBoMethodDescriptorSupplier("changeLogs"))
                  .build();
          }
        }
     }
     return getChangeLogsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getFindByMaDinhDanhAndMaPhienBanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanhAndMaPhienBan",
      requestType = com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest.class,
      responseType = com.fds.flex.grpc.CanBoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getFindByMaDinhDanhAndMaPhienBanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse> getFindByMaDinhDanhAndMaPhienBanMethod;
    if ((getFindByMaDinhDanhAndMaPhienBanMethod = CanBoGrpc.getFindByMaDinhDanhAndMaPhienBanMethod) == null) {
      synchronized (CanBoGrpc.class) {
        if ((getFindByMaDinhDanhAndMaPhienBanMethod = CanBoGrpc.getFindByMaDinhDanhAndMaPhienBanMethod) == null) {
          CanBoGrpc.getFindByMaDinhDanhAndMaPhienBanMethod = getFindByMaDinhDanhAndMaPhienBanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CanBo", "findByMaDinhDanhAndMaPhienBan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CanBoMethodDescriptorSupplier("findByMaDinhDanhAndMaPhienBan"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhAndMaPhienBanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getAddCanBoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addCanBo",
      requestType = com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest.class,
      responseType = com.fds.flex.grpc.CanBoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest,
      com.fds.flex.grpc.CanBoOuterClass.APIResponse> getAddCanBoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse> getAddCanBoMethod;
    if ((getAddCanBoMethod = CanBoGrpc.getAddCanBoMethod) == null) {
      synchronized (CanBoGrpc.class) {
        if ((getAddCanBoMethod = CanBoGrpc.getAddCanBoMethod) == null) {
          CanBoGrpc.getAddCanBoMethod = getAddCanBoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest, com.fds.flex.grpc.CanBoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "CanBo", "addCanBo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.CanBoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new CanBoMethodDescriptorSupplier("addCanBo"))
                  .build();
          }
        }
     }
     return getAddCanBoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CanBoStub newStub(io.grpc.Channel channel) {
    return new CanBoStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CanBoBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new CanBoBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CanBoFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new CanBoFutureStub(channel);
  }

  /**
   */
  public static abstract class CanBoImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void changeLogs(com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getChangeLogsMethod(), responseObserver);
    }

    /**
     */
    public void findByMaDinhDanhAndMaPhienBan(com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhAndMaPhienBanMethod(), responseObserver);
    }

    /**
     */
    public void addCanBo(com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddCanBoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest,
                com.fds.flex.grpc.CanBoOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getChangeLogsMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest,
                com.fds.flex.grpc.CanBoOuterClass.APIResponse>(
                  this, METHODID_CHANGE_LOGS)))
          .addMethod(
            getFindByMaDinhDanhAndMaPhienBanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest,
                com.fds.flex.grpc.CanBoOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH_AND_MA_PHIEN_BAN)))
          .addMethod(
            getAddCanBoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest,
                com.fds.flex.grpc.CanBoOuterClass.APIResponse>(
                  this, METHODID_ADD_CAN_BO)))
          .build();
    }
  }

  /**
   */
  public static final class CanBoStub extends io.grpc.stub.AbstractStub<CanBoStub> {
    private CanBoStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CanBoStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CanBoStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CanBoStub(channel, callOptions);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void changeLogs(com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getChangeLogsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaDinhDanhAndMaPhienBan(com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhAndMaPhienBanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addCanBo(com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddCanBoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CanBoBlockingStub extends io.grpc.stub.AbstractStub<CanBoBlockingStub> {
    private CanBoBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CanBoBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CanBoBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CanBoBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.CanBoOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CanBoOuterClass.APIResponse changeLogs(com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest request) {
      return blockingUnaryCall(
          getChannel(), getChangeLogsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CanBoOuterClass.APIResponse findByMaDinhDanhAndMaPhienBan(com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhAndMaPhienBanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.CanBoOuterClass.APIResponse addCanBo(com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddCanBoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CanBoFutureStub extends io.grpc.stub.AbstractStub<CanBoFutureStub> {
    private CanBoFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private CanBoFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CanBoFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new CanBoFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CanBoOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CanBoOuterClass.APIResponse> changeLogs(
        com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getChangeLogsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CanBoOuterClass.APIResponse> findByMaDinhDanhAndMaPhienBan(
        com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhAndMaPhienBanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.CanBoOuterClass.APIResponse> addCanBo(
        com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddCanBoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_DINH_DANH = 0;
  private static final int METHODID_CHANGE_LOGS = 1;
  private static final int METHODID_FIND_BY_MA_DINH_DANH_AND_MA_PHIEN_BAN = 2;
  private static final int METHODID_ADD_CAN_BO = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CanBoImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CanBoImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.CanBoOuterClass.FindByMDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CHANGE_LOGS:
          serviceImpl.changeLogs((com.fds.flex.grpc.CanBoOuterClass.changeLogsRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_DINH_DANH_AND_MA_PHIEN_BAN:
          serviceImpl.findByMaDinhDanhAndMaPhienBan((com.fds.flex.grpc.CanBoOuterClass.FindByMDD_MPBRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_ADD_CAN_BO:
          serviceImpl.addCanBo((com.fds.flex.grpc.CanBoOuterClass.AddCanBoRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.CanBoOuterClass.APIResponse>) responseObserver);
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

  private static abstract class CanBoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CanBoBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.CanBoOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CanBo");
    }
  }

  private static final class CanBoFileDescriptorSupplier
      extends CanBoBaseDescriptorSupplier {
    CanBoFileDescriptorSupplier() {}
  }

  private static final class CanBoMethodDescriptorSupplier
      extends CanBoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CanBoMethodDescriptorSupplier(String methodName) {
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
      synchronized (CanBoGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CanBoFileDescriptorSupplier())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getChangeLogsMethod())
              .addMethod(getFindByMaDinhDanhAndMaPhienBanMethod())
              .addMethod(getAddCanBoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
