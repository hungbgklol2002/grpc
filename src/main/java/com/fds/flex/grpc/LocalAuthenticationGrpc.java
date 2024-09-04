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
    comments = "Source: LocalAuthentication.proto")
public final class LocalAuthenticationGrpc {

  private LocalAuthenticationGrpc() {}

  public static final String SERVICE_NAME = "LocalAuthentication";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getDoLoginMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "doLogin",
      requestType = com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest.class,
      responseType = com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getDoLoginMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getDoLoginMethod;
    if ((getDoLoginMethod = LocalAuthenticationGrpc.getDoLoginMethod) == null) {
      synchronized (LocalAuthenticationGrpc.class) {
        if ((getDoLoginMethod = LocalAuthenticationGrpc.getDoLoginMethod) == null) {
          LocalAuthenticationGrpc.getDoLoginMethod = getDoLoginMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "LocalAuthentication", "doLogin"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new LocalAuthenticationMethodDescriptorSupplier("doLogin"))
                  .build();
          }
        }
     }
     return getDoLoginMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getDoRefreshTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "doRefreshToken",
      requestType = com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest.class,
      responseType = com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getDoRefreshTokenMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getDoRefreshTokenMethod;
    if ((getDoRefreshTokenMethod = LocalAuthenticationGrpc.getDoRefreshTokenMethod) == null) {
      synchronized (LocalAuthenticationGrpc.class) {
        if ((getDoRefreshTokenMethod = LocalAuthenticationGrpc.getDoRefreshTokenMethod) == null) {
          LocalAuthenticationGrpc.getDoRefreshTokenMethod = getDoRefreshTokenMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "LocalAuthentication", "doRefreshToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new LocalAuthenticationMethodDescriptorSupplier("doRefreshToken"))
                  .build();
          }
        }
     }
     return getDoRefreshTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getCreateUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createUser",
      requestType = com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest.class,
      responseType = com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getCreateUserMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getCreateUserMethod;
    if ((getCreateUserMethod = LocalAuthenticationGrpc.getCreateUserMethod) == null) {
      synchronized (LocalAuthenticationGrpc.class) {
        if ((getCreateUserMethod = LocalAuthenticationGrpc.getCreateUserMethod) == null) {
          LocalAuthenticationGrpc.getCreateUserMethod = getCreateUserMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "LocalAuthentication", "createUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new LocalAuthenticationMethodDescriptorSupplier("createUser"))
                  .build();
          }
        }
     }
     return getCreateUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getUpdateUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateUser",
      requestType = com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest.class,
      responseType = com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest,
      com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getUpdateUserMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> getUpdateUserMethod;
    if ((getUpdateUserMethod = LocalAuthenticationGrpc.getUpdateUserMethod) == null) {
      synchronized (LocalAuthenticationGrpc.class) {
        if ((getUpdateUserMethod = LocalAuthenticationGrpc.getUpdateUserMethod) == null) {
          LocalAuthenticationGrpc.getUpdateUserMethod = getUpdateUserMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest, com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "LocalAuthentication", "updateUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new LocalAuthenticationMethodDescriptorSupplier("updateUser"))
                  .build();
          }
        }
     }
     return getUpdateUserMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LocalAuthenticationStub newStub(io.grpc.Channel channel) {
    return new LocalAuthenticationStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LocalAuthenticationBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new LocalAuthenticationBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LocalAuthenticationFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new LocalAuthenticationFutureStub(channel);
  }

  /**
   */
  public static abstract class LocalAuthenticationImplBase implements io.grpc.BindableService {

    /**
     */
    public void doLogin(com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDoLoginMethod(), responseObserver);
    }

    /**
     */
    public void doRefreshToken(com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDoRefreshTokenMethod(), responseObserver);
    }

    /**
     */
    public void createUser(com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateUserMethod(), responseObserver);
    }

    /**
     */
    public void updateUser(com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateUserMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getDoLoginMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest,
                com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>(
                  this, METHODID_DO_LOGIN)))
          .addMethod(
            getDoRefreshTokenMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest,
                com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>(
                  this, METHODID_DO_REFRESH_TOKEN)))
          .addMethod(
            getCreateUserMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest,
                com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>(
                  this, METHODID_CREATE_USER)))
          .addMethod(
            getUpdateUserMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest,
                com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>(
                  this, METHODID_UPDATE_USER)))
          .build();
    }
  }

  /**
   */
  public static final class LocalAuthenticationStub extends io.grpc.stub.AbstractStub<LocalAuthenticationStub> {
    private LocalAuthenticationStub(io.grpc.Channel channel) {
      super(channel);
    }

    private LocalAuthenticationStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LocalAuthenticationStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new LocalAuthenticationStub(channel, callOptions);
    }

    /**
     */
    public void doLogin(com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDoLoginMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void doRefreshToken(com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDoRefreshTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createUser(com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateUser(com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class LocalAuthenticationBlockingStub extends io.grpc.stub.AbstractStub<LocalAuthenticationBlockingStub> {
    private LocalAuthenticationBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private LocalAuthenticationBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LocalAuthenticationBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new LocalAuthenticationBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse doLogin(com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest request) {
      return blockingUnaryCall(
          getChannel(), getDoLoginMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse doRefreshToken(com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest request) {
      return blockingUnaryCall(
          getChannel(), getDoRefreshTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse createUser(com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateUserMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse updateUser(com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateUserMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class LocalAuthenticationFutureStub extends io.grpc.stub.AbstractStub<LocalAuthenticationFutureStub> {
    private LocalAuthenticationFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private LocalAuthenticationFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LocalAuthenticationFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new LocalAuthenticationFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> doLogin(
        com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDoLoginMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> doRefreshToken(
        com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDoRefreshTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> createUser(
        com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateUserMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse> updateUser(
        com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DO_LOGIN = 0;
  private static final int METHODID_DO_REFRESH_TOKEN = 1;
  private static final int METHODID_CREATE_USER = 2;
  private static final int METHODID_UPDATE_USER = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final LocalAuthenticationImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(LocalAuthenticationImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DO_LOGIN:
          serviceImpl.doLogin((com.fds.flex.grpc.LocalAuthenticationOuterClass.DoLoginRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DO_REFRESH_TOKEN:
          serviceImpl.doRefreshToken((com.fds.flex.grpc.LocalAuthenticationOuterClass.DoRefreshTokenRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_USER:
          serviceImpl.createUser((com.fds.flex.grpc.LocalAuthenticationOuterClass.CreateUserRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_USER:
          serviceImpl.updateUser((com.fds.flex.grpc.LocalAuthenticationOuterClass.UpdateUserRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.LocalAuthenticationOuterClass.APIResponse>) responseObserver);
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

  private static abstract class LocalAuthenticationBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LocalAuthenticationBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.LocalAuthenticationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LocalAuthentication");
    }
  }

  private static final class LocalAuthenticationFileDescriptorSupplier
      extends LocalAuthenticationBaseDescriptorSupplier {
    LocalAuthenticationFileDescriptorSupplier() {}
  }

  private static final class LocalAuthenticationMethodDescriptorSupplier
      extends LocalAuthenticationBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    LocalAuthenticationMethodDescriptorSupplier(String methodName) {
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
      synchronized (LocalAuthenticationGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LocalAuthenticationFileDescriptorSupplier())
              .addMethod(getDoLoginMethod())
              .addMethod(getDoRefreshTokenMethod())
              .addMethod(getCreateUserMethod())
              .addMethod(getUpdateUserMethod())
              .build();
        }
      }
    }
    return result;
  }
}
