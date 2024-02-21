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
    comments = "Source: BoLocThuMuc.proto")
public final class BoLocThuMucGrpc {

  private BoLocThuMucGrpc() {}

  public static final String SERVICE_NAME = "BoLocThuMuc";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest,
      com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse> getFindByLGTLTLVBCQBHMGTMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByLGTLT_LVB_CQBH_MGT",
      requestType = com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest.class,
      responseType = com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest,
      com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse> getFindByLGTLTLVBCQBHMGTMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest, com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse> getFindByLGTLTLVBCQBHMGTMethod;
    if ((getFindByLGTLTLVBCQBHMGTMethod = BoLocThuMucGrpc.getFindByLGTLTLVBCQBHMGTMethod) == null) {
      synchronized (BoLocThuMucGrpc.class) {
        if ((getFindByLGTLTLVBCQBHMGTMethod = BoLocThuMucGrpc.getFindByLGTLTLVBCQBHMGTMethod) == null) {
          BoLocThuMucGrpc.getFindByLGTLTLVBCQBHMGTMethod = getFindByLGTLTLVBCQBHMGTMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest, com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "BoLocThuMuc", "findByLGTLT_LVB_CQBH_MGT"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new BoLocThuMucMethodDescriptorSupplier("findByLGTLT_LVB_CQBH_MGT"))
                  .build();
          }
        }
     }
     return getFindByLGTLTLVBCQBHMGTMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BoLocThuMucStub newStub(io.grpc.Channel channel) {
    return new BoLocThuMucStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BoLocThuMucBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new BoLocThuMucBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BoLocThuMucFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new BoLocThuMucFutureStub(channel);
  }

  /**
   */
  public static abstract class BoLocThuMucImplBase implements io.grpc.BindableService {

    /**
     */
    public void findByLGTLTLVBCQBHMGT(com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByLGTLTLVBCQBHMGTMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByLGTLTLVBCQBHMGTMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest,
                com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_LGTLT_LVB_CQBH_MGT)))
          .build();
    }
  }

  /**
   */
  public static final class BoLocThuMucStub extends io.grpc.stub.AbstractStub<BoLocThuMucStub> {
    private BoLocThuMucStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BoLocThuMucStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BoLocThuMucStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BoLocThuMucStub(channel, callOptions);
    }

    /**
     */
    public void findByLGTLTLVBCQBHMGT(com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByLGTLTLVBCQBHMGTMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class BoLocThuMucBlockingStub extends io.grpc.stub.AbstractStub<BoLocThuMucBlockingStub> {
    private BoLocThuMucBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BoLocThuMucBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BoLocThuMucBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BoLocThuMucBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse findByLGTLTLVBCQBHMGT(com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByLGTLTLVBCQBHMGTMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BoLocThuMucFutureStub extends io.grpc.stub.AbstractStub<BoLocThuMucFutureStub> {
    private BoLocThuMucFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private BoLocThuMucFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BoLocThuMucFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new BoLocThuMucFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse> findByLGTLTLVBCQBHMGT(
        com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByLGTLTLVBCQBHMGTMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_LGTLT_LVB_CQBH_MGT = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BoLocThuMucImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BoLocThuMucImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_LGTLT_LVB_CQBH_MGT:
          serviceImpl.findByLGTLTLVBCQBHMGT((com.fds.flex.grpc.BoLocThuMucOuterClass.FilterRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.BoLocThuMucOuterClass.APIResponse>) responseObserver);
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

  private static abstract class BoLocThuMucBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BoLocThuMucBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.BoLocThuMucOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BoLocThuMuc");
    }
  }

  private static final class BoLocThuMucFileDescriptorSupplier
      extends BoLocThuMucBaseDescriptorSupplier {
    BoLocThuMucFileDescriptorSupplier() {}
  }

  private static final class BoLocThuMucMethodDescriptorSupplier
      extends BoLocThuMucBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BoLocThuMucMethodDescriptorSupplier(String methodName) {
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
      synchronized (BoLocThuMucGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BoLocThuMucFileDescriptorSupplier())
              .addMethod(getFindByLGTLTLVBCQBHMGTMethod())
              .build();
        }
      }
    }
    return result;
  }
}
