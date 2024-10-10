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
    comments = "Source: DanhTinhDienTu.proto")
public final class DanhTinhDienTuGrpc {

  private DanhTinhDienTuGrpc() {}

  public static final String SERVICE_NAME = "DanhTinhDienTu";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findById",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByIdMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByIdMethod;
    if ((getFindByIdMethod = DanhTinhDienTuGrpc.getFindByIdMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getFindByIdMethod = DanhTinhDienTuGrpc.getFindByIdMethod) == null) {
          DanhTinhDienTuGrpc.getFindByIdMethod = getFindByIdMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "findById"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("findById"))
                  .build();
          }
        }
     }
     return getFindByIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDTXTMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByDTXT",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDTXTMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDTXTMethod;
    if ((getFindByDTXTMethod = DanhTinhDienTuGrpc.getFindByDTXTMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getFindByDTXTMethod = DanhTinhDienTuGrpc.getFindByDTXTMethod) == null) {
          DanhTinhDienTuGrpc.getFindByDTXTMethod = getFindByDTXTMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "findByDTXT"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("findByDTXT"))
                  .build();
          }
        }
     }
     return getFindByDTXTMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDTXTHTDTMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByDTXTHTDT",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDTXTHTDTMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDTXTHTDTMethod;
    if ((getFindByDTXTHTDTMethod = DanhTinhDienTuGrpc.getFindByDTXTHTDTMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getFindByDTXTHTDTMethod = DanhTinhDienTuGrpc.getFindByDTXTHTDTMethod) == null) {
          DanhTinhDienTuGrpc.getFindByDTXTHTDTMethod = getFindByDTXTHTDTMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "findByDTXTHTDT"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("findByDTXTHTDT"))
                  .build();
          }
        }
     }
     return getFindByDTXTHTDTMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByMaSoIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaSoId",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByMaSoIdMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByMaSoIdMethod;
    if ((getFindByMaSoIdMethod = DanhTinhDienTuGrpc.getFindByMaSoIdMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getFindByMaSoIdMethod = DanhTinhDienTuGrpc.getFindByMaSoIdMethod) == null) {
          DanhTinhDienTuGrpc.getFindByMaSoIdMethod = getFindByMaSoIdMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "findByMaSoId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("findByMaSoId"))
                  .build();
          }
        }
     }
     return getFindByMaSoIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getAddDanhTinhDienTuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addDanhTinhDienTu",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getAddDanhTinhDienTuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getAddDanhTinhDienTuMethod;
    if ((getAddDanhTinhDienTuMethod = DanhTinhDienTuGrpc.getAddDanhTinhDienTuMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getAddDanhTinhDienTuMethod = DanhTinhDienTuGrpc.getAddDanhTinhDienTuMethod) == null) {
          DanhTinhDienTuGrpc.getAddDanhTinhDienTuMethod = getAddDanhTinhDienTuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "addDanhTinhDienTu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("addDanhTinhDienTu"))
                  .build();
          }
        }
     }
     return getAddDanhTinhDienTuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByTDDHTDDMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByTDDHTDD",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByTDDHTDDMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByTDDHTDDMethod;
    if ((getFindByTDDHTDDMethod = DanhTinhDienTuGrpc.getFindByTDDHTDDMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getFindByTDDHTDDMethod = DanhTinhDienTuGrpc.getFindByTDDHTDDMethod) == null) {
          DanhTinhDienTuGrpc.getFindByTDDHTDDMethod = getFindByTDDHTDDMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "findByTDDHTDD"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("findByTDDHTDD"))
                  .build();
          }
        }
     }
     return getFindByTDDHTDDMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getUpdateDanhTinhDienTuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateDanhTinhDienTu",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getUpdateDanhTinhDienTuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getUpdateDanhTinhDienTuMethod;
    if ((getUpdateDanhTinhDienTuMethod = DanhTinhDienTuGrpc.getUpdateDanhTinhDienTuMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getUpdateDanhTinhDienTuMethod = DanhTinhDienTuGrpc.getUpdateDanhTinhDienTuMethod) == null) {
          DanhTinhDienTuGrpc.getUpdateDanhTinhDienTuMethod = getUpdateDanhTinhDienTuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "updateDanhTinhDienTu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("updateDanhTinhDienTu"))
                  .build();
          }
        }
     }
     return getUpdateDanhTinhDienTuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getChangePwdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "changePwd",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getChangePwdMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getChangePwdMethod;
    if ((getChangePwdMethod = DanhTinhDienTuGrpc.getChangePwdMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getChangePwdMethod = DanhTinhDienTuGrpc.getChangePwdMethod) == null) {
          DanhTinhDienTuGrpc.getChangePwdMethod = getChangePwdMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "changePwd"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("changePwd"))
                  .build();
          }
        }
     }
     return getChangePwdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getResetPwdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "resetPwd",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getResetPwdMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getResetPwdMethod;
    if ((getResetPwdMethod = DanhTinhDienTuGrpc.getResetPwdMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getResetPwdMethod = DanhTinhDienTuGrpc.getResetPwdMethod) == null) {
          DanhTinhDienTuGrpc.getResetPwdMethod = getResetPwdMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "resetPwd"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("resetPwd"))
                  .build();
          }
        }
     }
     return getResetPwdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getActiveAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "activeAccount",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getActiveAccountMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getActiveAccountMethod;
    if ((getActiveAccountMethod = DanhTinhDienTuGrpc.getActiveAccountMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getActiveAccountMethod = DanhTinhDienTuGrpc.getActiveAccountMethod) == null) {
          DanhTinhDienTuGrpc.getActiveAccountMethod = getActiveAccountMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "activeAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("activeAccount"))
                  .build();
          }
        }
     }
     return getActiveAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getLockAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "lockAccount",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getLockAccountMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getLockAccountMethod;
    if ((getLockAccountMethod = DanhTinhDienTuGrpc.getLockAccountMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getLockAccountMethod = DanhTinhDienTuGrpc.getLockAccountMethod) == null) {
          DanhTinhDienTuGrpc.getLockAccountMethod = getLockAccountMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "lockAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("lockAccount"))
                  .build();
          }
        }
     }
     return getLockAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getUnlockAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "unlockAccount",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getUnlockAccountMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getUnlockAccountMethod;
    if ((getUnlockAccountMethod = DanhTinhDienTuGrpc.getUnlockAccountMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getUnlockAccountMethod = DanhTinhDienTuGrpc.getUnlockAccountMethod) == null) {
          DanhTinhDienTuGrpc.getUnlockAccountMethod = getUnlockAccountMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "unlockAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("unlockAccount"))
                  .build();
          }
        }
     }
     return getUnlockAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getDeleteAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "deleteAccount",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getDeleteAccountMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getDeleteAccountMethod;
    if ((getDeleteAccountMethod = DanhTinhDienTuGrpc.getDeleteAccountMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getDeleteAccountMethod = DanhTinhDienTuGrpc.getDeleteAccountMethod) == null) {
          DanhTinhDienTuGrpc.getDeleteAccountMethod = getDeleteAccountMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "deleteAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("deleteAccount"))
                  .build();
          }
        }
     }
     return getDeleteAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getRestoreAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "restoreAccount",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getRestoreAccountMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getRestoreAccountMethod;
    if ((getRestoreAccountMethod = DanhTinhDienTuGrpc.getRestoreAccountMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getRestoreAccountMethod = DanhTinhDienTuGrpc.getRestoreAccountMethod) == null) {
          DanhTinhDienTuGrpc.getRestoreAccountMethod = getRestoreAccountMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "restoreAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("restoreAccount"))
                  .build();
          }
        }
     }
     return getRestoreAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getRandomMaXacThucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "randomMaXacThuc",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getRandomMaXacThucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getRandomMaXacThucMethod;
    if ((getRandomMaXacThucMethod = DanhTinhDienTuGrpc.getRandomMaXacThucMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getRandomMaXacThucMethod = DanhTinhDienTuGrpc.getRandomMaXacThucMethod) == null) {
          DanhTinhDienTuGrpc.getRandomMaXacThucMethod = getRandomMaXacThucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "randomMaXacThuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("randomMaXacThuc"))
                  .build();
          }
        }
     }
     return getRandomMaXacThucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getResetPasswordByMaXacThucMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "resetPasswordByMaXacThuc",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getResetPasswordByMaXacThucMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getResetPasswordByMaXacThucMethod;
    if ((getResetPasswordByMaXacThucMethod = DanhTinhDienTuGrpc.getResetPasswordByMaXacThucMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getResetPasswordByMaXacThucMethod = DanhTinhDienTuGrpc.getResetPasswordByMaXacThucMethod) == null) {
          DanhTinhDienTuGrpc.getResetPasswordByMaXacThucMethod = getResetPasswordByMaXacThucMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "resetPasswordByMaXacThuc"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("resetPasswordByMaXacThuc"))
                  .build();
          }
        }
     }
     return getResetPasswordByMaXacThucMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getSyncDanhTinhDienTuByCCCDMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "syncDanhTinhDienTuByCCCD",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getSyncDanhTinhDienTuByCCCDMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getSyncDanhTinhDienTuByCCCDMethod;
    if ((getSyncDanhTinhDienTuByCCCDMethod = DanhTinhDienTuGrpc.getSyncDanhTinhDienTuByCCCDMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getSyncDanhTinhDienTuByCCCDMethod = DanhTinhDienTuGrpc.getSyncDanhTinhDienTuByCCCDMethod) == null) {
          DanhTinhDienTuGrpc.getSyncDanhTinhDienTuByCCCDMethod = getSyncDanhTinhDienTuByCCCDMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "syncDanhTinhDienTuByCCCD"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("syncDanhTinhDienTuByCCCD"))
                  .build();
          }
        }
     }
     return getSyncDanhTinhDienTuByCCCDMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindCanBoByVaiTroSuDungMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findCanBoByVaiTroSuDung",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindCanBoByVaiTroSuDungMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindCanBoByVaiTroSuDungMethod;
    if ((getFindCanBoByVaiTroSuDungMethod = DanhTinhDienTuGrpc.getFindCanBoByVaiTroSuDungMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getFindCanBoByVaiTroSuDungMethod = DanhTinhDienTuGrpc.getFindCanBoByVaiTroSuDungMethod) == null) {
          DanhTinhDienTuGrpc.getFindCanBoByVaiTroSuDungMethod = getFindCanBoByVaiTroSuDungMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "findCanBoByVaiTroSuDung"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("findCanBoByVaiTroSuDung"))
                  .build();
          }
        }
     }
     return getFindCanBoByVaiTroSuDungMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDoiTuongXacThucMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByDoiTuongXacThuc_MaDinhDanh",
      requestType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDoiTuongXacThucMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> getFindByDoiTuongXacThucMaDinhDanhMethod;
    if ((getFindByDoiTuongXacThucMaDinhDanhMethod = DanhTinhDienTuGrpc.getFindByDoiTuongXacThucMaDinhDanhMethod) == null) {
      synchronized (DanhTinhDienTuGrpc.class) {
        if ((getFindByDoiTuongXacThucMaDinhDanhMethod = DanhTinhDienTuGrpc.getFindByDoiTuongXacThucMaDinhDanhMethod) == null) {
          DanhTinhDienTuGrpc.getFindByDoiTuongXacThucMaDinhDanhMethod = getFindByDoiTuongXacThucMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "DanhTinhDienTu", "findByDoiTuongXacThuc_MaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new DanhTinhDienTuMethodDescriptorSupplier("findByDoiTuongXacThuc_MaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByDoiTuongXacThucMaDinhDanhMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DanhTinhDienTuStub newStub(io.grpc.Channel channel) {
    return new DanhTinhDienTuStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DanhTinhDienTuBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new DanhTinhDienTuBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DanhTinhDienTuFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new DanhTinhDienTuFutureStub(channel);
  }

  /**
   */
  public static abstract class DanhTinhDienTuImplBase implements io.grpc.BindableService {

    /**
     */
    public void findById(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByIdMethod(), responseObserver);
    }

    /**
     */
    public void findByDTXT(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByDTXTMethod(), responseObserver);
    }

    /**
     */
    public void findByDTXTHTDT(com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByDTXTHTDTMethod(), responseObserver);
    }

    /**
     */
    public void findByMaSoId(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaSoIdMethod(), responseObserver);
    }

    /**
     */
    public void addDanhTinhDienTu(com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddDanhTinhDienTuMethod(), responseObserver);
    }

    /**
     */
    public void findByTDDHTDD(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByTDDHTDDMethod(), responseObserver);
    }

    /**
     */
    public void updateDanhTinhDienTu(com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateDanhTinhDienTuMethod(), responseObserver);
    }

    /**
     */
    public void changePwd(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getChangePwdMethod(), responseObserver);
    }

    /**
     */
    public void resetPwd(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getResetPwdMethod(), responseObserver);
    }

    /**
     */
    public void activeAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getActiveAccountMethod(), responseObserver);
    }

    /**
     */
    public void lockAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getLockAccountMethod(), responseObserver);
    }

    /**
     */
    public void unlockAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUnlockAccountMethod(), responseObserver);
    }

    /**
     */
    public void deleteAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDeleteAccountMethod(), responseObserver);
    }

    /**
     */
    public void restoreAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getRestoreAccountMethod(), responseObserver);
    }

    /**
     */
    public void randomMaXacThuc(com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getRandomMaXacThucMethod(), responseObserver);
    }

    /**
     */
    public void resetPasswordByMaXacThuc(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getResetPasswordByMaXacThucMethod(), responseObserver);
    }

    /**
     */
    public void syncDanhTinhDienTuByCCCD(com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getSyncDanhTinhDienTuByCCCDMethod(), responseObserver);
    }

    /**
     */
    public void findCanBoByVaiTroSuDung(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindCanBoByVaiTroSuDungMethod(), responseObserver);
    }

    /**
     */
    public void findByDoiTuongXacThucMaDinhDanh(com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByDoiTuongXacThucMaDinhDanhMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFindByIdMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_ID)))
          .addMethod(
            getFindByDTXTMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_DTXT)))
          .addMethod(
            getFindByDTXTHTDTMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_DTXTHTDT)))
          .addMethod(
            getFindByMaSoIdMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_SO_ID)))
          .addMethod(
            getAddDanhTinhDienTuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_ADD_DANH_TINH_DIEN_TU)))
          .addMethod(
            getFindByTDDHTDDMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_TDDHTDD)))
          .addMethod(
            getUpdateDanhTinhDienTuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_UPDATE_DANH_TINH_DIEN_TU)))
          .addMethod(
            getChangePwdMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_CHANGE_PWD)))
          .addMethod(
            getResetPwdMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_RESET_PWD)))
          .addMethod(
            getActiveAccountMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_ACTIVE_ACCOUNT)))
          .addMethod(
            getLockAccountMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_LOCK_ACCOUNT)))
          .addMethod(
            getUnlockAccountMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_UNLOCK_ACCOUNT)))
          .addMethod(
            getDeleteAccountMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_DELETE_ACCOUNT)))
          .addMethod(
            getRestoreAccountMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_RESTORE_ACCOUNT)))
          .addMethod(
            getRandomMaXacThucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_RANDOM_MA_XAC_THUC)))
          .addMethod(
            getResetPasswordByMaXacThucMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_RESET_PASSWORD_BY_MA_XAC_THUC)))
          .addMethod(
            getSyncDanhTinhDienTuByCCCDMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_SYNC_DANH_TINH_DIEN_TU_BY_CCCD)))
          .addMethod(
            getFindCanBoByVaiTroSuDungMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_CAN_BO_BY_VAI_TRO_SU_DUNG)))
          .addMethod(
            getFindByDoiTuongXacThucMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_DOI_TUONG_XAC_THUC_MA_DINH_DANH)))
          .build();
    }
  }

  /**
   */
  public static final class DanhTinhDienTuStub extends io.grpc.stub.AbstractStub<DanhTinhDienTuStub> {
    private DanhTinhDienTuStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DanhTinhDienTuStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DanhTinhDienTuStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DanhTinhDienTuStub(channel, callOptions);
    }

    /**
     */
    public void findById(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByDTXT(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByDTXTMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByDTXTHTDT(com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByDTXTHTDTMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaSoId(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaSoIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addDanhTinhDienTu(com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddDanhTinhDienTuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByTDDHTDD(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByTDDHTDDMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateDanhTinhDienTu(com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateDanhTinhDienTuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void changePwd(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getChangePwdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void resetPwd(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getResetPwdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void activeAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getActiveAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void lockAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getLockAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void unlockAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUnlockAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDeleteAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void restoreAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getRestoreAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void randomMaXacThuc(com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getRandomMaXacThucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void resetPasswordByMaXacThuc(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getResetPasswordByMaXacThucMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void syncDanhTinhDienTuByCCCD(com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getSyncDanhTinhDienTuByCCCDMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findCanBoByVaiTroSuDung(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindCanBoByVaiTroSuDungMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByDoiTuongXacThucMaDinhDanh(com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByDoiTuongXacThucMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DanhTinhDienTuBlockingStub extends io.grpc.stub.AbstractStub<DanhTinhDienTuBlockingStub> {
    private DanhTinhDienTuBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DanhTinhDienTuBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DanhTinhDienTuBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DanhTinhDienTuBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse findById(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse findByDTXT(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByDTXTMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse findByDTXTHTDT(com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByDTXTHTDTMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse findByMaSoId(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaSoIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse addDanhTinhDienTu(com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddDanhTinhDienTuMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse findByTDDHTDD(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByTDDHTDDMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse updateDanhTinhDienTu(com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateDanhTinhDienTuMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse changePwd(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest request) {
      return blockingUnaryCall(
          getChannel(), getChangePwdMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse resetPwd(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest request) {
      return blockingUnaryCall(
          getChannel(), getResetPwdMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse activeAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest request) {
      return blockingUnaryCall(
          getChannel(), getActiveAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse lockAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest request) {
      return blockingUnaryCall(
          getChannel(), getLockAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse unlockAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest request) {
      return blockingUnaryCall(
          getChannel(), getUnlockAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse deleteAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest request) {
      return blockingUnaryCall(
          getChannel(), getDeleteAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse restoreAccount(com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest request) {
      return blockingUnaryCall(
          getChannel(), getRestoreAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse randomMaXacThuc(com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest request) {
      return blockingUnaryCall(
          getChannel(), getRandomMaXacThucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse resetPasswordByMaXacThuc(com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest request) {
      return blockingUnaryCall(
          getChannel(), getResetPasswordByMaXacThucMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse syncDanhTinhDienTuByCCCD(com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest request) {
      return blockingUnaryCall(
          getChannel(), getSyncDanhTinhDienTuByCCCDMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse findCanBoByVaiTroSuDung(com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindCanBoByVaiTroSuDungMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse findByDoiTuongXacThucMaDinhDanh(com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByDoiTuongXacThucMaDinhDanhMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DanhTinhDienTuFutureStub extends io.grpc.stub.AbstractStub<DanhTinhDienTuFutureStub> {
    private DanhTinhDienTuFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private DanhTinhDienTuFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DanhTinhDienTuFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new DanhTinhDienTuFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> findById(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> findByDTXT(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByDTXTMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> findByDTXTHTDT(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByDTXTHTDTMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> findByMaSoId(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaSoIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> addDanhTinhDienTu(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddDanhTinhDienTuMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> findByTDDHTDD(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByTDDHTDDMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> updateDanhTinhDienTu(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateDanhTinhDienTuMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> changePwd(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getChangePwdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> resetPwd(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getResetPwdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> activeAccount(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getActiveAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> lockAccount(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getLockAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> unlockAccount(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUnlockAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> deleteAccount(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDeleteAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> restoreAccount(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getRestoreAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> randomMaXacThuc(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getRandomMaXacThucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> resetPasswordByMaXacThuc(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getResetPasswordByMaXacThucMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> syncDanhTinhDienTuByCCCD(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getSyncDanhTinhDienTuByCCCDMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> findCanBoByVaiTroSuDung(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindCanBoByVaiTroSuDungMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse> findByDoiTuongXacThucMaDinhDanh(
        com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByDoiTuongXacThucMaDinhDanhMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FIND_BY_ID = 0;
  private static final int METHODID_FIND_BY_DTXT = 1;
  private static final int METHODID_FIND_BY_DTXTHTDT = 2;
  private static final int METHODID_FIND_BY_MA_SO_ID = 3;
  private static final int METHODID_ADD_DANH_TINH_DIEN_TU = 4;
  private static final int METHODID_FIND_BY_TDDHTDD = 5;
  private static final int METHODID_UPDATE_DANH_TINH_DIEN_TU = 6;
  private static final int METHODID_CHANGE_PWD = 7;
  private static final int METHODID_RESET_PWD = 8;
  private static final int METHODID_ACTIVE_ACCOUNT = 9;
  private static final int METHODID_LOCK_ACCOUNT = 10;
  private static final int METHODID_UNLOCK_ACCOUNT = 11;
  private static final int METHODID_DELETE_ACCOUNT = 12;
  private static final int METHODID_RESTORE_ACCOUNT = 13;
  private static final int METHODID_RANDOM_MA_XAC_THUC = 14;
  private static final int METHODID_RESET_PASSWORD_BY_MA_XAC_THUC = 15;
  private static final int METHODID_SYNC_DANH_TINH_DIEN_TU_BY_CCCD = 16;
  private static final int METHODID_FIND_CAN_BO_BY_VAI_TRO_SU_DUNG = 17;
  private static final int METHODID_FIND_BY_DOI_TUONG_XAC_THUC_MA_DINH_DANH = 18;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DanhTinhDienTuImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DanhTinhDienTuImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FIND_BY_ID:
          serviceImpl.findById((com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByIdRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_DTXT:
          serviceImpl.findByDTXT((com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByDTXTRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_DTXTHTDT:
          serviceImpl.findByDTXTHTDT((com.fds.flex.grpc.DanhTinhDienTuOuterClass.DTXTHTDTRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_SO_ID:
          serviceImpl.findByMaSoId((com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByMaSoIdRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_ADD_DANH_TINH_DIEN_TU:
          serviceImpl.addDanhTinhDienTu((com.fds.flex.grpc.DanhTinhDienTuOuterClass.CreateDanhTinhDienTuRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_TDDHTDD:
          serviceImpl.findByTDDHTDD((com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByTDDHTDDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_DANH_TINH_DIEN_TU:
          serviceImpl.updateDanhTinhDienTu((com.fds.flex.grpc.DanhTinhDienTuOuterClass.UpdateDanhTinhDienTuRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CHANGE_PWD:
          serviceImpl.changePwd((com.fds.flex.grpc.DanhTinhDienTuOuterClass.ChangePwdRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_RESET_PWD:
          serviceImpl.resetPwd((com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_ACTIVE_ACCOUNT:
          serviceImpl.activeAccount((com.fds.flex.grpc.DanhTinhDienTuOuterClass.ActiveAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_LOCK_ACCOUNT:
          serviceImpl.lockAccount((com.fds.flex.grpc.DanhTinhDienTuOuterClass.LockAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UNLOCK_ACCOUNT:
          serviceImpl.unlockAccount((com.fds.flex.grpc.DanhTinhDienTuOuterClass.UnlockAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DELETE_ACCOUNT:
          serviceImpl.deleteAccount((com.fds.flex.grpc.DanhTinhDienTuOuterClass.DeleteAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_RESTORE_ACCOUNT:
          serviceImpl.restoreAccount((com.fds.flex.grpc.DanhTinhDienTuOuterClass.RestoreAccountRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_RANDOM_MA_XAC_THUC:
          serviceImpl.randomMaXacThuc((com.fds.flex.grpc.DanhTinhDienTuOuterClass.RandomMaXacThucRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_RESET_PASSWORD_BY_MA_XAC_THUC:
          serviceImpl.resetPasswordByMaXacThuc((com.fds.flex.grpc.DanhTinhDienTuOuterClass.ResetPwdByMXTRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_SYNC_DANH_TINH_DIEN_TU_BY_CCCD:
          serviceImpl.syncDanhTinhDienTuByCCCD((com.fds.flex.grpc.DanhTinhDienTuOuterClass.SyncDanhTinhDienTuByCCDRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_CAN_BO_BY_VAI_TRO_SU_DUNG:
          serviceImpl.findCanBoByVaiTroSuDung((com.fds.flex.grpc.DanhTinhDienTuOuterClass.FindByVaiTroSuDungRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_DOI_TUONG_XAC_THUC_MA_DINH_DANH:
          serviceImpl.findByDoiTuongXacThucMaDinhDanh((com.fds.flex.grpc.DanhTinhDienTuOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.DanhTinhDienTuOuterClass.APIResponse>) responseObserver);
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

  private static abstract class DanhTinhDienTuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DanhTinhDienTuBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.DanhTinhDienTuOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DanhTinhDienTu");
    }
  }

  private static final class DanhTinhDienTuFileDescriptorSupplier
      extends DanhTinhDienTuBaseDescriptorSupplier {
    DanhTinhDienTuFileDescriptorSupplier() {}
  }

  private static final class DanhTinhDienTuMethodDescriptorSupplier
      extends DanhTinhDienTuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DanhTinhDienTuMethodDescriptorSupplier(String methodName) {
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
      synchronized (DanhTinhDienTuGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DanhTinhDienTuFileDescriptorSupplier())
              .addMethod(getFindByIdMethod())
              .addMethod(getFindByDTXTMethod())
              .addMethod(getFindByDTXTHTDTMethod())
              .addMethod(getFindByMaSoIdMethod())
              .addMethod(getAddDanhTinhDienTuMethod())
              .addMethod(getFindByTDDHTDDMethod())
              .addMethod(getUpdateDanhTinhDienTuMethod())
              .addMethod(getChangePwdMethod())
              .addMethod(getResetPwdMethod())
              .addMethod(getActiveAccountMethod())
              .addMethod(getLockAccountMethod())
              .addMethod(getUnlockAccountMethod())
              .addMethod(getDeleteAccountMethod())
              .addMethod(getRestoreAccountMethod())
              .addMethod(getRandomMaXacThucMethod())
              .addMethod(getResetPasswordByMaXacThucMethod())
              .addMethod(getSyncDanhTinhDienTuByCCCDMethod())
              .addMethod(getFindCanBoByVaiTroSuDungMethod())
              .addMethod(getFindByDoiTuongXacThucMaDinhDanhMethod())
              .build();
        }
      }
    }
    return result;
  }
}
