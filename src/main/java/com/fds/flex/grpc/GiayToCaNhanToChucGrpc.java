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
    comments = "Source: GiayToCaNhanToChuc.proto")
public final class GiayToCaNhanToChucGrpc {

  private GiayToCaNhanToChucGrpc() {}

  public static final String SERVICE_NAME = "GiayToCaNhanToChuc";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "create",
      requestType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getCreateMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getCreateMethod;
    if ((getCreateMethod = GiayToCaNhanToChucGrpc.getCreateMethod) == null) {
      synchronized (GiayToCaNhanToChucGrpc.class) {
        if ((getCreateMethod = GiayToCaNhanToChucGrpc.getCreateMethod) == null) {
          GiayToCaNhanToChucGrpc.getCreateMethod = getCreateMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToCaNhanToChuc", "create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToCaNhanToChucMethodDescriptorSupplier("create"))
                  .build();
          }
        }
     }
     return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "update",
      requestType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getUpdateMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getUpdateMethod;
    if ((getUpdateMethod = GiayToCaNhanToChucGrpc.getUpdateMethod) == null) {
      synchronized (GiayToCaNhanToChucGrpc.class) {
        if ((getUpdateMethod = GiayToCaNhanToChucGrpc.getUpdateMethod) == null) {
          GiayToCaNhanToChucGrpc.getUpdateMethod = getUpdateMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToCaNhanToChuc", "update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToCaNhanToChucMethodDescriptorSupplier("update"))
                  .build();
          }
        }
     }
     return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "delete",
      requestType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getDeleteMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getDeleteMethod;
    if ((getDeleteMethod = GiayToCaNhanToChucGrpc.getDeleteMethod) == null) {
      synchronized (GiayToCaNhanToChucGrpc.class) {
        if ((getDeleteMethod = GiayToCaNhanToChucGrpc.getDeleteMethod) == null) {
          GiayToCaNhanToChucGrpc.getDeleteMethod = getDeleteMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToCaNhanToChuc", "delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToCaNhanToChucMethodDescriptorSupplier("delete"))
                  .build();
          }
        }
     }
     return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "detail",
      requestType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getDetailMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getDetailMethod;
    if ((getDetailMethod = GiayToCaNhanToChucGrpc.getDetailMethod) == null) {
      synchronized (GiayToCaNhanToChucGrpc.class) {
        if ((getDetailMethod = GiayToCaNhanToChucGrpc.getDetailMethod) == null) {
          GiayToCaNhanToChucGrpc.getDetailMethod = getDetailMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToCaNhanToChuc", "detail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToCaNhanToChucMethodDescriptorSupplier("detail"))
                  .build();
          }
        }
     }
     return getDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getTangGiamSLTSDMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "tangGiamSLTSD",
      requestType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest.class,
      responseType = com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest,
      com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getTangGiamSLTSDMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> getTangGiamSLTSDMethod;
    if ((getTangGiamSLTSDMethod = GiayToCaNhanToChucGrpc.getTangGiamSLTSDMethod) == null) {
      synchronized (GiayToCaNhanToChucGrpc.class) {
        if ((getTangGiamSLTSDMethod = GiayToCaNhanToChucGrpc.getTangGiamSLTSDMethod) == null) {
          GiayToCaNhanToChucGrpc.getTangGiamSLTSDMethod = getTangGiamSLTSDMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest, com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToCaNhanToChuc", "tangGiamSLTSD"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToCaNhanToChucMethodDescriptorSupplier("tangGiamSLTSD"))
                  .build();
          }
        }
     }
     return getTangGiamSLTSDMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GiayToCaNhanToChucStub newStub(io.grpc.Channel channel) {
    return new GiayToCaNhanToChucStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GiayToCaNhanToChucBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new GiayToCaNhanToChucBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GiayToCaNhanToChucFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new GiayToCaNhanToChucFutureStub(channel);
  }

  /**
   */
  public static abstract class GiayToCaNhanToChucImplBase implements io.grpc.BindableService {

    /**
     */
    public void create(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     */
    public void update(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     */
    public void delete(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     */
    public void detail(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDetailMethod(), responseObserver);
    }

    /**
     */
    public void tangGiamSLTSD(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getTangGiamSLTSDMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest,
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest,
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest,
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>(
                  this, METHODID_DELETE)))
          .addMethod(
            getDetailMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest,
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>(
                  this, METHODID_DETAIL)))
          .addMethod(
            getTangGiamSLTSDMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest,
                com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>(
                  this, METHODID_TANG_GIAM_SLTSD)))
          .build();
    }
  }

  /**
   */
  public static final class GiayToCaNhanToChucStub extends io.grpc.stub.AbstractStub<GiayToCaNhanToChucStub> {
    private GiayToCaNhanToChucStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GiayToCaNhanToChucStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GiayToCaNhanToChucStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GiayToCaNhanToChucStub(channel, callOptions);
    }

    /**
     */
    public void create(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void update(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void delete(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void detail(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void tangGiamSLTSD(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getTangGiamSLTSDMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class GiayToCaNhanToChucBlockingStub extends io.grpc.stub.AbstractStub<GiayToCaNhanToChucBlockingStub> {
    private GiayToCaNhanToChucBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GiayToCaNhanToChucBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GiayToCaNhanToChucBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GiayToCaNhanToChucBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse create(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse update(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse delete(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse detail(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getDetailMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse tangGiamSLTSD(com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest request) {
      return blockingUnaryCall(
          getChannel(), getTangGiamSLTSDMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class GiayToCaNhanToChucFutureStub extends io.grpc.stub.AbstractStub<GiayToCaNhanToChucFutureStub> {
    private GiayToCaNhanToChucFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GiayToCaNhanToChucFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GiayToCaNhanToChucFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GiayToCaNhanToChucFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> create(
        com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> update(
        com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> delete(
        com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> detail(
        com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDetailMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse> tangGiamSLTSD(
        com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getTangGiamSLTSDMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_UPDATE = 1;
  private static final int METHODID_DELETE = 2;
  private static final int METHODID_DETAIL = 3;
  private static final int METHODID_TANG_GIAM_SLTSD = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GiayToCaNhanToChucImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GiayToCaNhanToChucImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.CreateObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.UpdateObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DeleteObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DETAIL:
          serviceImpl.detail((com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.DetailObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_TANG_GIAM_SLTSD:
          serviceImpl.tangGiamSLTSD((com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.TangGiamRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.APIResponse>) responseObserver);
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

  private static abstract class GiayToCaNhanToChucBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GiayToCaNhanToChucBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.GiayToCaNhanToChucOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GiayToCaNhanToChuc");
    }
  }

  private static final class GiayToCaNhanToChucFileDescriptorSupplier
      extends GiayToCaNhanToChucBaseDescriptorSupplier {
    GiayToCaNhanToChucFileDescriptorSupplier() {}
  }

  private static final class GiayToCaNhanToChucMethodDescriptorSupplier
      extends GiayToCaNhanToChucBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GiayToCaNhanToChucMethodDescriptorSupplier(String methodName) {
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
      synchronized (GiayToCaNhanToChucGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GiayToCaNhanToChucFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getDetailMethod())
              .addMethod(getTangGiamSLTSDMethod())
              .build();
        }
      }
    }
    return result;
  }
}
