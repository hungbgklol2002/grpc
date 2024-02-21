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
    comments = "Source: NgayNghiLe.proto")
public final class NgayNghiLeGrpc {

  private NgayNghiLeGrpc() {}

  public static final String SERVICE_NAME = "NgayNghiLe";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest,
      com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> getCountByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "countByMaMuc",
      requestType = com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest.class,
      responseType = com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest,
      com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> getCountByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest, com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> getCountByMaMucMethod;
    if ((getCountByMaMucMethod = NgayNghiLeGrpc.getCountByMaMucMethod) == null) {
      synchronized (NgayNghiLeGrpc.class) {
        if ((getCountByMaMucMethod = NgayNghiLeGrpc.getCountByMaMucMethod) == null) {
          NgayNghiLeGrpc.getCountByMaMucMethod = getCountByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest, com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "NgayNghiLe", "countByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new NgayNghiLeMethodDescriptorSupplier("countByMaMuc"))
                  .build();
          }
        }
     }
     return getCountByMaMucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.NgayNghiLeOuterClass.Empty,
      com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> getGetAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAll",
      requestType = com.fds.flex.grpc.NgayNghiLeOuterClass.Empty.class,
      responseType = com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.NgayNghiLeOuterClass.Empty,
      com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> getGetAllMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.NgayNghiLeOuterClass.Empty, com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> getGetAllMethod;
    if ((getGetAllMethod = NgayNghiLeGrpc.getGetAllMethod) == null) {
      synchronized (NgayNghiLeGrpc.class) {
        if ((getGetAllMethod = NgayNghiLeGrpc.getGetAllMethod) == null) {
          NgayNghiLeGrpc.getGetAllMethod = getGetAllMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.NgayNghiLeOuterClass.Empty, com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "NgayNghiLe", "getAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.NgayNghiLeOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new NgayNghiLeMethodDescriptorSupplier("getAll"))
                  .build();
          }
        }
     }
     return getGetAllMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static NgayNghiLeStub newStub(io.grpc.Channel channel) {
    return new NgayNghiLeStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static NgayNghiLeBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new NgayNghiLeBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static NgayNghiLeFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new NgayNghiLeFutureStub(channel);
  }

  /**
   */
  public static abstract class NgayNghiLeImplBase implements io.grpc.BindableService {

    /**
     */
    public void countByMaMuc(com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCountByMaMucMethod(), responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.NgayNghiLeOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetAllMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCountByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest,
                com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse>(
                  this, METHODID_COUNT_BY_MA_MUC)))
          .addMethod(
            getGetAllMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.NgayNghiLeOuterClass.Empty,
                com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse>(
                  this, METHODID_GET_ALL)))
          .build();
    }
  }

  /**
   */
  public static final class NgayNghiLeStub extends io.grpc.stub.AbstractStub<NgayNghiLeStub> {
    private NgayNghiLeStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NgayNghiLeStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NgayNghiLeStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NgayNghiLeStub(channel, callOptions);
    }

    /**
     */
    public void countByMaMuc(com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCountByMaMucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAll(com.fds.flex.grpc.NgayNghiLeOuterClass.Empty request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class NgayNghiLeBlockingStub extends io.grpc.stub.AbstractStub<NgayNghiLeBlockingStub> {
    private NgayNghiLeBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NgayNghiLeBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NgayNghiLeBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NgayNghiLeBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse countByMaMuc(com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest request) {
      return blockingUnaryCall(
          getChannel(), getCountByMaMucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse getAll(com.fds.flex.grpc.NgayNghiLeOuterClass.Empty request) {
      return blockingUnaryCall(
          getChannel(), getGetAllMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class NgayNghiLeFutureStub extends io.grpc.stub.AbstractStub<NgayNghiLeFutureStub> {
    private NgayNghiLeFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private NgayNghiLeFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NgayNghiLeFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new NgayNghiLeFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> countByMaMuc(
        com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCountByMaMucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse> getAll(
        com.fds.flex.grpc.NgayNghiLeOuterClass.Empty request) {
      return futureUnaryCall(
          getChannel().newCall(getGetAllMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_COUNT_BY_MA_MUC = 0;
  private static final int METHODID_GET_ALL = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final NgayNghiLeImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(NgayNghiLeImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_COUNT_BY_MA_MUC:
          serviceImpl.countByMaMuc((com.fds.flex.grpc.NgayNghiLeOuterClass.MaMucLstRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_ALL:
          serviceImpl.getAll((com.fds.flex.grpc.NgayNghiLeOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.NgayNghiLeOuterClass.APIResponse>) responseObserver);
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

  private static abstract class NgayNghiLeBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    NgayNghiLeBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.NgayNghiLeOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("NgayNghiLe");
    }
  }

  private static final class NgayNghiLeFileDescriptorSupplier
      extends NgayNghiLeBaseDescriptorSupplier {
    NgayNghiLeFileDescriptorSupplier() {}
  }

  private static final class NgayNghiLeMethodDescriptorSupplier
      extends NgayNghiLeBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    NgayNghiLeMethodDescriptorSupplier(String methodName) {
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
      synchronized (NgayNghiLeGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new NgayNghiLeFileDescriptorSupplier())
              .addMethod(getCountByMaMucMethod())
              .addMethod(getGetAllMethod())
              .build();
        }
      }
    }
    return result;
  }
}
