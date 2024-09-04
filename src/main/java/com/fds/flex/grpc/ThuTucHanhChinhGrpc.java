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
    comments = "Source: ThuTucHanhChinh.proto")
public final class ThuTucHanhChinhGrpc {

  private ThuTucHanhChinhGrpc() {}

  public static final String SERVICE_NAME = "ThuTucHanhChinh";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest,
      com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> getFindByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaMuc",
      requestType = com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest.class,
      responseType = com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest,
      com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> getFindByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest, com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> getFindByMaMucMethod;
    if ((getFindByMaMucMethod = ThuTucHanhChinhGrpc.getFindByMaMucMethod) == null) {
      synchronized (ThuTucHanhChinhGrpc.class) {
        if ((getFindByMaMucMethod = ThuTucHanhChinhGrpc.getFindByMaMucMethod) == null) {
          ThuTucHanhChinhGrpc.getFindByMaMucMethod = getFindByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest, com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThuTucHanhChinh", "findByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThuTucHanhChinhMethodDescriptorSupplier("findByMaMuc"))
                  .build();
          }
        }
     }
     return getFindByMaMucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty,
      com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> getGetAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAll",
      requestType = com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty.class,
      responseType = com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty,
      com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> getGetAllMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty, com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> getGetAllMethod;
    if ((getGetAllMethod = ThuTucHanhChinhGrpc.getGetAllMethod) == null) {
      synchronized (ThuTucHanhChinhGrpc.class) {
        if ((getGetAllMethod = ThuTucHanhChinhGrpc.getGetAllMethod) == null) {
          ThuTucHanhChinhGrpc.getGetAllMethod = getGetAllMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty, com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThuTucHanhChinh", "getAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThuTucHanhChinhMethodDescriptorSupplier("getAll"))
                  .build();
          }
        }
     }
     return getGetAllMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ThuTucHanhChinhStub newStub(io.grpc.Channel channel) {
    return new ThuTucHanhChinhStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ThuTucHanhChinhBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ThuTucHanhChinhBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ThuTucHanhChinhFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ThuTucHanhChinhFutureStub(channel);
  }

  /**
   */
  public static abstract class ThuTucHanhChinhImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaMuc(com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaMucMethod(), responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetAllMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest,
                com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_MUC)))
          .addMethod(
            getGetAllMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty,
                com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse>(
                  this, METHODID_GET_ALL)))
          .build();
    }
  }

  /**
   */
  public static final class ThuTucHanhChinhStub extends io.grpc.stub.AbstractStub<ThuTucHanhChinhStub> {
    private ThuTucHanhChinhStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThuTucHanhChinhStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThuTucHanhChinhStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThuTucHanhChinhStub(channel, callOptions);
    }

    /**
     */
    public void findByMaMuc(com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaMucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ThuTucHanhChinhBlockingStub extends io.grpc.stub.AbstractStub<ThuTucHanhChinhBlockingStub> {
    private ThuTucHanhChinhBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThuTucHanhChinhBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThuTucHanhChinhBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThuTucHanhChinhBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse findByMaMuc(com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaMucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse getAll(com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetAllMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ThuTucHanhChinhFutureStub extends io.grpc.stub.AbstractStub<ThuTucHanhChinhFutureStub> {
    private ThuTucHanhChinhFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThuTucHanhChinhFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThuTucHanhChinhFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThuTucHanhChinhFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> findByMaMuc(
        com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaMucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse> getAll(
        com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_MUC = 0;
  private static final int METHODID_GET_ALL = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ThuTucHanhChinhImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ThuTucHanhChinhImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_MUC:
          serviceImpl.findByMaMuc((com.fds.flex.grpc.ThuTucHanhChinhOuterClass.FindByMMRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_ALL:
          serviceImpl.getAll((com.fds.flex.grpc.ThuTucHanhChinhOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThuTucHanhChinhOuterClass.APIResponse>) responseObserver);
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

  private static abstract class ThuTucHanhChinhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ThuTucHanhChinhBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.ThuTucHanhChinhOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ThuTucHanhChinh");
    }
  }

  private static final class ThuTucHanhChinhFileDescriptorSupplier
      extends ThuTucHanhChinhBaseDescriptorSupplier {
    ThuTucHanhChinhFileDescriptorSupplier() {}
  }

  private static final class ThuTucHanhChinhMethodDescriptorSupplier
      extends ThuTucHanhChinhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ThuTucHanhChinhMethodDescriptorSupplier(String methodName) {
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
      synchronized (ThuTucHanhChinhGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ThuTucHanhChinhFileDescriptorSupplier())
              .addMethod(getFindByMaMucMethod())
              .addMethod(getGetAllMethod())
              .build();
        }
      }
    }
    return result;
  }
}
