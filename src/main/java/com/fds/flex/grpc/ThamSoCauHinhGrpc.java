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
    comments = "Source: ThamSoCauHinh.proto")
public final class ThamSoCauHinhGrpc {

  private ThamSoCauHinhGrpc() {}

  public static final String SERVICE_NAME = "ThamSoCauHinh";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getFindByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaMuc",
      requestType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest.class,
      responseType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getFindByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getFindByMaMucMethod;
    if ((getFindByMaMucMethod = ThamSoCauHinhGrpc.getFindByMaMucMethod) == null) {
      synchronized (ThamSoCauHinhGrpc.class) {
        if ((getFindByMaMucMethod = ThamSoCauHinhGrpc.getFindByMaMucMethod) == null) {
          ThamSoCauHinhGrpc.getFindByMaMucMethod = getFindByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThamSoCauHinh", "findByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThamSoCauHinhMethodDescriptorSupplier("findByMaMuc"))
                  .build();
          }
        }
     }
     return getFindByMaMucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getUpdateByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateByMaMuc",
      requestType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest.class,
      responseType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getUpdateByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getUpdateByMaMucMethod;
    if ((getUpdateByMaMucMethod = ThamSoCauHinhGrpc.getUpdateByMaMucMethod) == null) {
      synchronized (ThamSoCauHinhGrpc.class) {
        if ((getUpdateByMaMucMethod = ThamSoCauHinhGrpc.getUpdateByMaMucMethod) == null) {
          ThamSoCauHinhGrpc.getUpdateByMaMucMethod = getUpdateByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThamSoCauHinh", "updateByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThamSoCauHinhMethodDescriptorSupplier("updateByMaMuc"))
                  .build();
          }
        }
     }
     return getUpdateByMaMucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getUpdateGiaTriByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateGiaTriByMaMuc",
      requestType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest.class,
      responseType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getUpdateGiaTriByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getUpdateGiaTriByMaMucMethod;
    if ((getUpdateGiaTriByMaMucMethod = ThamSoCauHinhGrpc.getUpdateGiaTriByMaMucMethod) == null) {
      synchronized (ThamSoCauHinhGrpc.class) {
        if ((getUpdateGiaTriByMaMucMethod = ThamSoCauHinhGrpc.getUpdateGiaTriByMaMucMethod) == null) {
          ThamSoCauHinhGrpc.getUpdateGiaTriByMaMucMethod = getUpdateGiaTriByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThamSoCauHinh", "updateGiaTriByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThamSoCauHinhMethodDescriptorSupplier("updateGiaTriByMaMuc"))
                  .build();
          }
        }
     }
     return getUpdateGiaTriByMaMucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getGetGiaTriByMaMucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getGiaTriByMaMuc",
      requestType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest.class,
      responseType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getGetGiaTriByMaMucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getGetGiaTriByMaMucMethod;
    if ((getGetGiaTriByMaMucMethod = ThamSoCauHinhGrpc.getGetGiaTriByMaMucMethod) == null) {
      synchronized (ThamSoCauHinhGrpc.class) {
        if ((getGetGiaTriByMaMucMethod = ThamSoCauHinhGrpc.getGetGiaTriByMaMucMethod) == null) {
          ThamSoCauHinhGrpc.getGetGiaTriByMaMucMethod = getGetGiaTriByMaMucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThamSoCauHinh", "getGiaTriByMaMuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThamSoCauHinhMethodDescriptorSupplier("getGiaTriByMaMuc"))
                  .build();
          }
        }
     }
     return getGetGiaTriByMaMucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getGetByPrefixMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getByPrefix",
      requestType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest.class,
      responseType = com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest,
      com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getGetByPrefixMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getGetByPrefixMethod;
    if ((getGetByPrefixMethod = ThamSoCauHinhGrpc.getGetByPrefixMethod) == null) {
      synchronized (ThamSoCauHinhGrpc.class) {
        if ((getGetByPrefixMethod = ThamSoCauHinhGrpc.getGetByPrefixMethod) == null) {
          ThamSoCauHinhGrpc.getGetByPrefixMethod = getGetByPrefixMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest, com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "ThamSoCauHinh", "getByPrefix"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new ThamSoCauHinhMethodDescriptorSupplier("getByPrefix"))
                  .build();
          }
        }
     }
     return getGetByPrefixMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ThamSoCauHinhStub newStub(io.grpc.Channel channel) {
    return new ThamSoCauHinhStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ThamSoCauHinhBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new ThamSoCauHinhBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ThamSoCauHinhFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new ThamSoCauHinhFutureStub(channel);
  }

  /**
   */
  public static abstract class ThamSoCauHinhImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaMucMethod(), responseObserver);
    }

    /**
     */
    public void updateByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateByMaMucMethod(), responseObserver);
    }

    /**
     */
    public void updateGiaTriByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateGiaTriByMaMucMethod(), responseObserver);
    }

    /**
     */
    public void getGiaTriByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetGiaTriByMaMucMethod(), responseObserver);
    }

    /**
     */
    public void getByPrefix(com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetByPrefixMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest,
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_MUC)))
          .addMethod(
            getUpdateByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest,
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>(
                  this, METHODID_UPDATE_BY_MA_MUC)))
          .addMethod(
            getUpdateGiaTriByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest,
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>(
                  this, METHODID_UPDATE_GIA_TRI_BY_MA_MUC)))
          .addMethod(
            getGetGiaTriByMaMucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest,
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>(
                  this, METHODID_GET_GIA_TRI_BY_MA_MUC)))
          .addMethod(
            getGetByPrefixMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest,
                com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>(
                  this, METHODID_GET_BY_PREFIX)))
          .build();
    }
  }

  /**
   */
  public static final class ThamSoCauHinhStub extends io.grpc.stub.AbstractStub<ThamSoCauHinhStub> {
    private ThamSoCauHinhStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThamSoCauHinhStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThamSoCauHinhStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThamSoCauHinhStub(channel, callOptions);
    }

    /**
     */
    public void findByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaMucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateByMaMucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateGiaTriByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateGiaTriByMaMucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGiaTriByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetGiaTriByMaMucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getByPrefix(com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetByPrefixMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ThamSoCauHinhBlockingStub extends io.grpc.stub.AbstractStub<ThamSoCauHinhBlockingStub> {
    private ThamSoCauHinhBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThamSoCauHinhBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThamSoCauHinhBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThamSoCauHinhBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse findByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaMucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse updateByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateByMaMucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse updateGiaTriByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateGiaTriByMaMucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse getGiaTriByMaMuc(com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetGiaTriByMaMucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse getByPrefix(com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetByPrefixMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ThamSoCauHinhFutureStub extends io.grpc.stub.AbstractStub<ThamSoCauHinhFutureStub> {
    private ThamSoCauHinhFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private ThamSoCauHinhFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThamSoCauHinhFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new ThamSoCauHinhFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> findByMaMuc(
        com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaMucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> updateByMaMuc(
        com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateByMaMucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> updateGiaTriByMaMuc(
        com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateGiaTriByMaMucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getGiaTriByMaMuc(
        com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetGiaTriByMaMucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse> getByPrefix(
        com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetByPrefixMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_MA_MUC = 0;
  private static final int METHODID_UPDATE_BY_MA_MUC = 1;
  private static final int METHODID_UPDATE_GIA_TRI_BY_MA_MUC = 2;
  private static final int METHODID_GET_GIA_TRI_BY_MA_MUC = 3;
  private static final int METHODID_GET_BY_PREFIX = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ThamSoCauHinhImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ThamSoCauHinhImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_MA_MUC:
          serviceImpl.findByMaMuc((com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BY_MA_MUC:
          serviceImpl.updateByMaMuc((com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_GIA_TRI_BY_MA_MUC:
          serviceImpl.updateGiaTriByMaMuc((com.fds.flex.grpc.ThamSoCauHinhOuterClass.UpdateGiaTriRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_GIA_TRI_BY_MA_MUC:
          serviceImpl.getGiaTriByMaMuc((com.fds.flex.grpc.ThamSoCauHinhOuterClass.MaMucRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_GET_BY_PREFIX:
          serviceImpl.getByPrefix((com.fds.flex.grpc.ThamSoCauHinhOuterClass.PrefixRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.ThamSoCauHinhOuterClass.APIResponse>) responseObserver);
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

  private static abstract class ThamSoCauHinhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ThamSoCauHinhBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.ThamSoCauHinhOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ThamSoCauHinh");
    }
  }

  private static final class ThamSoCauHinhFileDescriptorSupplier
      extends ThamSoCauHinhBaseDescriptorSupplier {
    ThamSoCauHinhFileDescriptorSupplier() {}
  }

  private static final class ThamSoCauHinhMethodDescriptorSupplier
      extends ThamSoCauHinhBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ThamSoCauHinhMethodDescriptorSupplier(String methodName) {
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
      synchronized (ThamSoCauHinhGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ThamSoCauHinhFileDescriptorSupplier())
              .addMethod(getFindByMaMucMethod())
              .addMethod(getUpdateByMaMucMethod())
              .addMethod(getUpdateGiaTriByMaMucMethod())
              .addMethod(getGetGiaTriByMaMucMethod())
              .addMethod(getGetByPrefixMethod())
              .build();
        }
      }
    }
    return result;
  }
}
