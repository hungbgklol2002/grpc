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
    comments = "Source: GiayToLuuTruSo.proto")
public final class GiayToLuuTruSoGrpc {

  private GiayToLuuTruSoGrpc() {}

  public static final String SERVICE_NAME = "GiayToLuuTruSo";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "create",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateMethod;
    if ((getCreateMethod = GiayToLuuTruSoGrpc.getCreateMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getCreateMethod = GiayToLuuTruSoGrpc.getCreateMethod) == null) {
          GiayToLuuTruSoGrpc.getCreateMethod = getCreateMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("create"))
                  .build();
          }
        }
     }
     return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "update",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateMethod;
    if ((getUpdateMethod = GiayToLuuTruSoGrpc.getUpdateMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getUpdateMethod = GiayToLuuTruSoGrpc.getUpdateMethod) == null) {
          GiayToLuuTruSoGrpc.getUpdateMethod = getUpdateMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("update"))
                  .build();
          }
        }
     }
     return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "delete",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getDeleteMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getDeleteMethod;
    if ((getDeleteMethod = GiayToLuuTruSoGrpc.getDeleteMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getDeleteMethod = GiayToLuuTruSoGrpc.getDeleteMethod) == null) {
          GiayToLuuTruSoGrpc.getDeleteMethod = getDeleteMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("delete"))
                  .build();
          }
        }
     }
     return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "detail",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getDetailMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getDetailMethod;
    if ((getDetailMethod = GiayToLuuTruSoGrpc.getDetailMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getDetailMethod = GiayToLuuTruSoGrpc.getDetailMethod) == null) {
          GiayToLuuTruSoGrpc.getDetailMethod = getDetailMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "detail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("detail"))
                  .build();
          }
        }
     }
     return getDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getFindByGTTCCNMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByGTTCCN",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getFindByGTTCCNMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getFindByGTTCCNMethod;
    if ((getFindByGTTCCNMethod = GiayToLuuTruSoGrpc.getFindByGTTCCNMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getFindByGTTCCNMethod = GiayToLuuTruSoGrpc.getFindByGTTCCNMethod) == null) {
          GiayToLuuTruSoGrpc.getFindByGTTCCNMethod = getFindByGTTCCNMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "findByGTTCCN"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("findByGTTCCN"))
                  .build();
          }
        }
     }
     return getFindByGTTCCNMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateSoLanTaiSuDungMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateSoLanTaiSuDung",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateSoLanTaiSuDungMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateSoLanTaiSuDungMethod;
    if ((getUpdateSoLanTaiSuDungMethod = GiayToLuuTruSoGrpc.getUpdateSoLanTaiSuDungMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getUpdateSoLanTaiSuDungMethod = GiayToLuuTruSoGrpc.getUpdateSoLanTaiSuDungMethod) == null) {
          GiayToLuuTruSoGrpc.getUpdateSoLanTaiSuDungMethod = getUpdateSoLanTaiSuDungMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "updateSoLanTaiSuDung"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("updateSoLanTaiSuDung"))
                  .build();
          }
        }
     }
     return getUpdateSoLanTaiSuDungMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getFindByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findByMaDinhDanh",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getFindByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getFindByMaDinhDanhMethod;
    if ((getFindByMaDinhDanhMethod = GiayToLuuTruSoGrpc.getFindByMaDinhDanhMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getFindByMaDinhDanhMethod = GiayToLuuTruSoGrpc.getFindByMaDinhDanhMethod) == null) {
          GiayToLuuTruSoGrpc.getFindByMaDinhDanhMethod = getFindByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "findByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("findByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFindByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateWithDoanThanhTraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createWithDoanThanhTra",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateWithDoanThanhTraMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateWithDoanThanhTraMethod;
    if ((getCreateWithDoanThanhTraMethod = GiayToLuuTruSoGrpc.getCreateWithDoanThanhTraMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getCreateWithDoanThanhTraMethod = GiayToLuuTruSoGrpc.getCreateWithDoanThanhTraMethod) == null) {
          GiayToLuuTruSoGrpc.getCreateWithDoanThanhTraMethod = getCreateWithDoanThanhTraMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "createWithDoanThanhTra"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("createWithDoanThanhTra"))
                  .build();
          }
        }
     }
     return getCreateWithDoanThanhTraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateTepDuLieuByDoanThanhTraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateTepDuLieuByDoanThanhTra",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateTepDuLieuByDoanThanhTraMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getUpdateTepDuLieuByDoanThanhTraMethod;
    if ((getUpdateTepDuLieuByDoanThanhTraMethod = GiayToLuuTruSoGrpc.getUpdateTepDuLieuByDoanThanhTraMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getUpdateTepDuLieuByDoanThanhTraMethod = GiayToLuuTruSoGrpc.getUpdateTepDuLieuByDoanThanhTraMethod) == null) {
          GiayToLuuTruSoGrpc.getUpdateTepDuLieuByDoanThanhTraMethod = getUpdateTepDuLieuByDoanThanhTraMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "updateTepDuLieuByDoanThanhTra"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("updateTepDuLieuByDoanThanhTra"))
                  .build();
          }
        }
     }
     return getUpdateTepDuLieuByDoanThanhTraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateWithKetLuanThanhKiemTraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createWithKetLuanThanhKiemTra",
      requestType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest.class,
      responseType = com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest,
      com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateWithKetLuanThanhKiemTraMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> getCreateWithKetLuanThanhKiemTraMethod;
    if ((getCreateWithKetLuanThanhKiemTraMethod = GiayToLuuTruSoGrpc.getCreateWithKetLuanThanhKiemTraMethod) == null) {
      synchronized (GiayToLuuTruSoGrpc.class) {
        if ((getCreateWithKetLuanThanhKiemTraMethod = GiayToLuuTruSoGrpc.getCreateWithKetLuanThanhKiemTraMethod) == null) {
          GiayToLuuTruSoGrpc.getCreateWithKetLuanThanhKiemTraMethod = getCreateWithKetLuanThanhKiemTraMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest, com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "GiayToLuuTruSo", "createWithKetLuanThanhKiemTra"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new GiayToLuuTruSoMethodDescriptorSupplier("createWithKetLuanThanhKiemTra"))
                  .build();
          }
        }
     }
     return getCreateWithKetLuanThanhKiemTraMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GiayToLuuTruSoStub newStub(io.grpc.Channel channel) {
    return new GiayToLuuTruSoStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GiayToLuuTruSoBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new GiayToLuuTruSoBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GiayToLuuTruSoFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new GiayToLuuTruSoFutureStub(channel);
  }

  /**
   */
  public static abstract class GiayToLuuTruSoImplBase implements io.grpc.BindableService {

    /**
     */
    public void create(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     */
    public void update(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     */
    public void delete(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     */
    public void detail(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDetailMethod(), responseObserver);
    }

    /**
     */
    public void findByGTTCCN(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByGTTCCNMethod(), responseObserver);
    }

    /**
     */
    public void updateSoLanTaiSuDung(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateSoLanTaiSuDungMethod(), responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void createWithDoanThanhTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateWithDoanThanhTraMethod(), responseObserver);
    }

    /**
     */
    public void updateTepDuLieuByDoanThanhTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateTepDuLieuByDoanThanhTraMethod(), responseObserver);
    }

    /**
     */
    public void createWithKetLuanThanhKiemTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateWithKetLuanThanhKiemTraMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_DELETE)))
          .addMethod(
            getDetailMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_DETAIL)))
          .addMethod(
            getFindByGTTCCNMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_GTTCCN)))
          .addMethod(
            getUpdateSoLanTaiSuDungMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_UPDATE_SO_LAN_TAI_SU_DUNG)))
          .addMethod(
            getFindByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_FIND_BY_MA_DINH_DANH)))
          .addMethod(
            getCreateWithDoanThanhTraMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_CREATE_WITH_DOAN_THANH_TRA)))
          .addMethod(
            getUpdateTepDuLieuByDoanThanhTraMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_UPDATE_TEP_DU_LIEU_BY_DOAN_THANH_TRA)))
          .addMethod(
            getCreateWithKetLuanThanhKiemTraMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest,
                com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>(
                  this, METHODID_CREATE_WITH_KET_LUAN_THANH_KIEM_TRA)))
          .build();
    }
  }

  /**
   */
  public static final class GiayToLuuTruSoStub extends io.grpc.stub.AbstractStub<GiayToLuuTruSoStub> {
    private GiayToLuuTruSoStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GiayToLuuTruSoStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GiayToLuuTruSoStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GiayToLuuTruSoStub(channel, callOptions);
    }

    /**
     */
    public void create(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void update(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void delete(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void detail(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByGTTCCN(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByGTTCCNMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateSoLanTaiSuDung(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateSoLanTaiSuDungMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findByMaDinhDanh(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createWithDoanThanhTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateWithDoanThanhTraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTepDuLieuByDoanThanhTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateTepDuLieuByDoanThanhTraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createWithKetLuanThanhKiemTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateWithKetLuanThanhKiemTraMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class GiayToLuuTruSoBlockingStub extends io.grpc.stub.AbstractStub<GiayToLuuTruSoBlockingStub> {
    private GiayToLuuTruSoBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GiayToLuuTruSoBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GiayToLuuTruSoBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GiayToLuuTruSoBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse create(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse update(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse delete(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse detail(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest request) {
      return blockingUnaryCall(
          getChannel(), getDetailMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse findByGTTCCN(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByGTTCCNMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse updateSoLanTaiSuDung(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateSoLanTaiSuDungMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse findByMaDinhDanh(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse createWithDoanThanhTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateWithDoanThanhTraMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse updateTepDuLieuByDoanThanhTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateTepDuLieuByDoanThanhTraMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse createWithKetLuanThanhKiemTra(com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateWithKetLuanThanhKiemTraMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class GiayToLuuTruSoFutureStub extends io.grpc.stub.AbstractStub<GiayToLuuTruSoFutureStub> {
    private GiayToLuuTruSoFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private GiayToLuuTruSoFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GiayToLuuTruSoFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new GiayToLuuTruSoFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> create(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> update(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> delete(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> detail(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDetailMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> findByGTTCCN(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByGTTCCNMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> updateSoLanTaiSuDung(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateSoLanTaiSuDungMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> findByMaDinhDanh(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> createWithDoanThanhTra(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateWithDoanThanhTraMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> updateTepDuLieuByDoanThanhTra(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateTepDuLieuByDoanThanhTraMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse> createWithKetLuanThanhKiemTra(
        com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateWithKetLuanThanhKiemTraMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_UPDATE = 1;
  private static final int METHODID_DELETE = 2;
  private static final int METHODID_DETAIL = 3;
  private static final int METHODID_FIND_BY_GTTCCN = 4;
  private static final int METHODID_UPDATE_SO_LAN_TAI_SU_DUNG = 5;
  private static final int METHODID_FIND_BY_MA_DINH_DANH = 6;
  private static final int METHODID_CREATE_WITH_DOAN_THANH_TRA = 7;
  private static final int METHODID_UPDATE_TEP_DU_LIEU_BY_DOAN_THANH_TRA = 8;
  private static final int METHODID_CREATE_WITH_KET_LUAN_THANH_KIEM_TRA = 9;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GiayToLuuTruSoImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GiayToLuuTruSoImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.CreateObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DeleteObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DETAIL:
          serviceImpl.detail((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DetailObjectRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_GTTCCN:
          serviceImpl.findByGTTCCN((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByGTTCCNRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_SO_LAN_TAI_SU_DUNG:
          serviceImpl.updateSoLanTaiSuDung((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.UpdateSoLanTaiSuDungRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FIND_BY_MA_DINH_DANH:
          serviceImpl.findByMaDinhDanh((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.FindByMaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_WITH_DOAN_THANH_TRA:
          serviceImpl.createWithDoanThanhTra((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.DoanThanhTraRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TEP_DU_LIEU_BY_DOAN_THANH_TRA:
          serviceImpl.updateTepDuLieuByDoanThanhTra((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.TepDuLieuRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_WITH_KET_LUAN_THANH_KIEM_TRA:
          serviceImpl.createWithKetLuanThanhKiemTra((com.fds.flex.grpc.GiayToLuuTruSoOuterClass.KetLuanThanhTraRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.GiayToLuuTruSoOuterClass.APIResponse>) responseObserver);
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

  private static abstract class GiayToLuuTruSoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GiayToLuuTruSoBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.GiayToLuuTruSoOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GiayToLuuTruSo");
    }
  }

  private static final class GiayToLuuTruSoFileDescriptorSupplier
      extends GiayToLuuTruSoBaseDescriptorSupplier {
    GiayToLuuTruSoFileDescriptorSupplier() {}
  }

  private static final class GiayToLuuTruSoMethodDescriptorSupplier
      extends GiayToLuuTruSoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GiayToLuuTruSoMethodDescriptorSupplier(String methodName) {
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
      synchronized (GiayToLuuTruSoGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GiayToLuuTruSoFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getDetailMethod())
              .addMethod(getFindByGTTCCNMethod())
              .addMethod(getUpdateSoLanTaiSuDungMethod())
              .addMethod(getFindByMaDinhDanhMethod())
              .addMethod(getCreateWithDoanThanhTraMethod())
              .addMethod(getUpdateTepDuLieuByDoanThanhTraMethod())
              .addMethod(getCreateWithKetLuanThanhKiemTraMethod())
              .build();
        }
      }
    }
    return result;
  }
}
