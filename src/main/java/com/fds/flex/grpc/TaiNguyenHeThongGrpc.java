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
    comments = "Source: TaiNguyenHeThong.proto")
public final class TaiNguyenHeThongGrpc {

  private TaiNguyenHeThongGrpc() {}

  public static final String SERVICE_NAME = "TaiNguyenHeThong";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest,
      com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getFindByLopDoiTuongMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByLopDoiTuong",
      requestType = com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest.class,
      responseType = com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest,
      com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getFindByLopDoiTuongMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest, com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getFindByLopDoiTuongMethod;
    if ((getFindByLopDoiTuongMethod = TaiNguyenHeThongGrpc.getFindByLopDoiTuongMethod) == null) {
      synchronized (TaiNguyenHeThongGrpc.class) {
        if ((getFindByLopDoiTuongMethod = TaiNguyenHeThongGrpc.getFindByLopDoiTuongMethod) == null) {
          TaiNguyenHeThongGrpc.getFindByLopDoiTuongMethod = getFindByLopDoiTuongMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest, com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TaiNguyenHeThong", "findByLopDoiTuong"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TaiNguyenHeThongMethodDescriptorSupplier("findByLopDoiTuong"))
                  .build();
          }
        }
     }
     return getFindByLopDoiTuongMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty,
      com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getGetAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAll",
      requestType = com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty.class,
      responseType = com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty,
      com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getGetAllMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty, com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getGetAllMethod;
    if ((getGetAllMethod = TaiNguyenHeThongGrpc.getGetAllMethod) == null) {
      synchronized (TaiNguyenHeThongGrpc.class) {
        if ((getGetAllMethod = TaiNguyenHeThongGrpc.getGetAllMethod) == null) {
          TaiNguyenHeThongGrpc.getGetAllMethod = getGetAllMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty, com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TaiNguyenHeThong", "getAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TaiNguyenHeThongMethodDescriptorSupplier("getAll"))
                  .build();
          }
        }
     }
     return getGetAllMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty,
      com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getGetContextTimeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getContextTime",
      requestType = com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty.class,
      responseType = com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty,
      com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getGetContextTimeMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty, com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getGetContextTimeMethod;
    if ((getGetContextTimeMethod = TaiNguyenHeThongGrpc.getGetContextTimeMethod) == null) {
      synchronized (TaiNguyenHeThongGrpc.class) {
        if ((getGetContextTimeMethod = TaiNguyenHeThongGrpc.getGetContextTimeMethod) == null) {
          TaiNguyenHeThongGrpc.getGetContextTimeMethod = getGetContextTimeMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty, com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "TaiNguyenHeThong", "getContextTime"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new TaiNguyenHeThongMethodDescriptorSupplier("getContextTime"))
                  .build();
          }
        }
     }
     return getGetContextTimeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TaiNguyenHeThongStub newStub(io.grpc.Channel channel) {
    return new TaiNguyenHeThongStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TaiNguyenHeThongBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new TaiNguyenHeThongBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TaiNguyenHeThongFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new TaiNguyenHeThongFutureStub(channel);
  }

  /**
   */
  public static abstract class TaiNguyenHeThongImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByLopDoiTuong(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByLopDoiTuongMethod(), responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetAllMethod(), responseObserver);
    }

    /**
     */
    public void getContextTime(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetContextTimeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByLopDoiTuongMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest,
                com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_LOP_DOI_TUONG)))
          .addMethod(
            getGetAllMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty,
                com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>(
                  this, METHODID_GET_ALL)))
          .addMethod(
            getGetContextTimeMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty,
                com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>(
                  this, METHODID_GET_CONTEXT_TIME)))
          .build();
    }
  }

  /**
   */
  public static final class TaiNguyenHeThongStub extends io.grpc.stub.AbstractStub<TaiNguyenHeThongStub> {
    private TaiNguyenHeThongStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TaiNguyenHeThongStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TaiNguyenHeThongStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TaiNguyenHeThongStub(channel, callOptions);
    }

    /**
     */
    public void findByLopDoiTuong(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByLopDoiTuongMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getContextTime(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetContextTimeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TaiNguyenHeThongBlockingStub extends io.grpc.stub.AbstractStub<TaiNguyenHeThongBlockingStub> {
    private TaiNguyenHeThongBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TaiNguyenHeThongBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TaiNguyenHeThongBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TaiNguyenHeThongBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse findByLopDoiTuong(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByLopDoiTuongMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse getAll(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetAllMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse getContextTime(com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetContextTimeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TaiNguyenHeThongFutureStub extends io.grpc.stub.AbstractStub<TaiNguyenHeThongFutureStub> {
    private TaiNguyenHeThongFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private TaiNguyenHeThongFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TaiNguyenHeThongFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new TaiNguyenHeThongFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> findByLopDoiTuong(
        com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByLopDoiTuongMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getAll(
        com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse> getContextTime(
        com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetContextTimeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_LOP_DOI_TUONG = 0;
  private static final int METHODID_GET_ALL = 1;
  private static final int METHODID_GET_CONTEXT_TIME = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TaiNguyenHeThongImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TaiNguyenHeThongImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_LOP_DOI_TUONG:
          serviceImpl.findByLopDoiTuong((com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getByLDTRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_ALL:
          serviceImpl.getAll((com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_CONTEXT_TIME:
          serviceImpl.getContextTime((com.fds.flex.grpc.TaiNguyenHeThongOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.TaiNguyenHeThongOuterClass.APIResponse>) responseObserver);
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

  private static abstract class TaiNguyenHeThongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TaiNguyenHeThongBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.TaiNguyenHeThongOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TaiNguyenHeThong");
    }
  }

  private static final class TaiNguyenHeThongFileDescriptorSupplier
      extends TaiNguyenHeThongBaseDescriptorSupplier {
    TaiNguyenHeThongFileDescriptorSupplier() {}
  }

  private static final class TaiNguyenHeThongMethodDescriptorSupplier
      extends TaiNguyenHeThongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TaiNguyenHeThongMethodDescriptorSupplier(String methodName) {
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
      synchronized (TaiNguyenHeThongGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TaiNguyenHeThongFileDescriptorSupplier())
              .addMethod(getFindByLopDoiTuongMethod())
              .addMethod(getGetAllMethod())
              .addMethod(getGetContextTimeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
