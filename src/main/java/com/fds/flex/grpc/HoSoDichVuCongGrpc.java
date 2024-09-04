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
    comments = "Source: HoSoDichVuCong.proto")
public final class HoSoDichVuCongGrpc {

  private HoSoDichVuCongGrpc() {}

  public static final String SERVICE_NAME = "HoSoDichVuCong";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getGetHoSoDichVuCongMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getHoSoDichVuCong",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getGetHoSoDichVuCongMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getGetHoSoDichVuCongMethod;
    if ((getGetHoSoDichVuCongMethod = HoSoDichVuCongGrpc.getGetHoSoDichVuCongMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getGetHoSoDichVuCongMethod = HoSoDichVuCongGrpc.getGetHoSoDichVuCongMethod) == null) {
          HoSoDichVuCongGrpc.getGetHoSoDichVuCongMethod = getGetHoSoDichVuCongMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "getHoSoDichVuCong"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("getHoSoDichVuCong"))
                  .build();
          }
        }
     }
     return getGetHoSoDichVuCongMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateTrangThaiMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateTrangThai",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateTrangThaiMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateTrangThaiMethod;
    if ((getUpdateTrangThaiMethod = HoSoDichVuCongGrpc.getUpdateTrangThaiMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateTrangThaiMethod = HoSoDichVuCongGrpc.getUpdateTrangThaiMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateTrangThaiMethod = getUpdateTrangThaiMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateTrangThai"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateTrangThai"))
                  .build();
          }
        }
     }
     return getUpdateTrangThaiMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddBoSungHoSoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addBoSungHoSo",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddBoSungHoSoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddBoSungHoSoMethod;
    if ((getAddBoSungHoSoMethod = HoSoDichVuCongGrpc.getAddBoSungHoSoMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getAddBoSungHoSoMethod = HoSoDichVuCongGrpc.getAddBoSungHoSoMethod) == null) {
          HoSoDichVuCongGrpc.getAddBoSungHoSoMethod = getAddBoSungHoSoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "addBoSungHoSo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("addBoSungHoSo"))
                  .build();
          }
        }
     }
     return getAddBoSungHoSoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddGiayToKetQuaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addGiayToKetQua",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddGiayToKetQuaMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddGiayToKetQuaMethod;
    if ((getAddGiayToKetQuaMethod = HoSoDichVuCongGrpc.getAddGiayToKetQuaMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getAddGiayToKetQuaMethod = HoSoDichVuCongGrpc.getAddGiayToKetQuaMethod) == null) {
          HoSoDichVuCongGrpc.getAddGiayToKetQuaMethod = getAddGiayToKetQuaMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "addGiayToKetQua"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("addGiayToKetQua"))
                  .build();
          }
        }
     }
     return getAddGiayToKetQuaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getKySoGiayToKetQuaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "kySoGiayToKetQua",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getKySoGiayToKetQuaMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getKySoGiayToKetQuaMethod;
    if ((getKySoGiayToKetQuaMethod = HoSoDichVuCongGrpc.getKySoGiayToKetQuaMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getKySoGiayToKetQuaMethod = HoSoDichVuCongGrpc.getKySoGiayToKetQuaMethod) == null) {
          HoSoDichVuCongGrpc.getKySoGiayToKetQuaMethod = getKySoGiayToKetQuaMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "kySoGiayToKetQua"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("kySoGiayToKetQua"))
                  .build();
          }
        }
     }
     return getKySoGiayToKetQuaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddGiayToHanhChinhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addGiayToHanhChinh",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddGiayToHanhChinhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getAddGiayToHanhChinhMethod;
    if ((getAddGiayToHanhChinhMethod = HoSoDichVuCongGrpc.getAddGiayToHanhChinhMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getAddGiayToHanhChinhMethod = HoSoDichVuCongGrpc.getAddGiayToHanhChinhMethod) == null) {
          HoSoDichVuCongGrpc.getAddGiayToHanhChinhMethod = getAddGiayToHanhChinhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "addGiayToHanhChinh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("addGiayToHanhChinh"))
                  .build();
          }
        }
     }
     return getAddGiayToHanhChinhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateBoSungHoSoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateBoSungHoSo",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateBoSungHoSoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateBoSungHoSoMethod;
    if ((getUpdateBoSungHoSoMethod = HoSoDichVuCongGrpc.getUpdateBoSungHoSoMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateBoSungHoSoMethod = HoSoDichVuCongGrpc.getUpdateBoSungHoSoMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateBoSungHoSoMethod = getUpdateBoSungHoSoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateBoSungHoSo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateBoSungHoSo"))
                  .build();
          }
        }
     }
     return getUpdateBoSungHoSoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTiepNhanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateNgayTiepNhan",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTiepNhanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTiepNhanMethod;
    if ((getUpdateNgayTiepNhanMethod = HoSoDichVuCongGrpc.getUpdateNgayTiepNhanMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateNgayTiepNhanMethod = HoSoDichVuCongGrpc.getUpdateNgayTiepNhanMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateNgayTiepNhanMethod = getUpdateNgayTiepNhanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateNgayTiepNhan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateNgayTiepNhan"))
                  .build();
          }
        }
     }
     return getUpdateNgayTiepNhanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateHinhThucTraHoSoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateHinhThucTraHoSo",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateHinhThucTraHoSoMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateHinhThucTraHoSoMethod;
    if ((getUpdateHinhThucTraHoSoMethod = HoSoDichVuCongGrpc.getUpdateHinhThucTraHoSoMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateHinhThucTraHoSoMethod = HoSoDichVuCongGrpc.getUpdateHinhThucTraHoSoMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateHinhThucTraHoSoMethod = getUpdateHinhThucTraHoSoMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateHinhThucTraHoSo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateHinhThucTraHoSo"))
                  .build();
          }
        }
     }
     return getUpdateHinhThucTraHoSoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemGTHCMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "choPhepCongDanXemGTHC",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemGTHCMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemGTHCMethod;
    if ((getChoPhepCongDanXemGTHCMethod = HoSoDichVuCongGrpc.getChoPhepCongDanXemGTHCMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getChoPhepCongDanXemGTHCMethod = HoSoDichVuCongGrpc.getChoPhepCongDanXemGTHCMethod) == null) {
          HoSoDichVuCongGrpc.getChoPhepCongDanXemGTHCMethod = getChoPhepCongDanXemGTHCMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "choPhepCongDanXemGTHC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("choPhepCongDanXemGTHC"))
                  .build();
          }
        }
     }
     return getChoPhepCongDanXemGTHCMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemBSHSMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "choPhepCongDanXemBSHS",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemBSHSMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemBSHSMethod;
    if ((getChoPhepCongDanXemBSHSMethod = HoSoDichVuCongGrpc.getChoPhepCongDanXemBSHSMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getChoPhepCongDanXemBSHSMethod = HoSoDichVuCongGrpc.getChoPhepCongDanXemBSHSMethod) == null) {
          HoSoDichVuCongGrpc.getChoPhepCongDanXemBSHSMethod = getChoPhepCongDanXemBSHSMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "choPhepCongDanXemBSHS"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("choPhepCongDanXemBSHS"))
                  .build();
          }
        }
     }
     return getChoPhepCongDanXemBSHSMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemGTKQMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "choPhepCongDanXemGTKQ",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemGTKQMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getChoPhepCongDanXemGTKQMethod;
    if ((getChoPhepCongDanXemGTKQMethod = HoSoDichVuCongGrpc.getChoPhepCongDanXemGTKQMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getChoPhepCongDanXemGTKQMethod = HoSoDichVuCongGrpc.getChoPhepCongDanXemGTKQMethod) == null) {
          HoSoDichVuCongGrpc.getChoPhepCongDanXemGTKQMethod = getChoPhepCongDanXemGTKQMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "choPhepCongDanXemGTKQ"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("choPhepCongDanXemGTKQ"))
                  .build();
          }
        }
     }
     return getChoPhepCongDanXemGTKQMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateTrangThaiBoSungMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateTrangThaiBoSung",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateTrangThaiBoSungMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateTrangThaiBoSungMethod;
    if ((getUpdateTrangThaiBoSungMethod = HoSoDichVuCongGrpc.getUpdateTrangThaiBoSungMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateTrangThaiBoSungMethod = HoSoDichVuCongGrpc.getUpdateTrangThaiBoSungMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateTrangThaiBoSungMethod = getUpdateTrangThaiBoSungMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateTrangThaiBoSung"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateTrangThaiBoSung"))
                  .build();
          }
        }
     }
     return getUpdateTrangThaiBoSungMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateHoSoDichVuCongMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateHoSoDichVuCong",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateHoSoDichVuCongMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateHoSoDichVuCongMethod;
    if ((getUpdateHoSoDichVuCongMethod = HoSoDichVuCongGrpc.getUpdateHoSoDichVuCongMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateHoSoDichVuCongMethod = HoSoDichVuCongGrpc.getUpdateHoSoDichVuCongMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateHoSoDichVuCongMethod = getUpdateHoSoDichVuCongMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateHoSoDichVuCong"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateHoSoDichVuCong"))
                  .build();
          }
        }
     }
     return getUpdateHoSoDichVuCongMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayHenTraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateNgayHenTra",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayHenTraMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayHenTraMethod;
    if ((getUpdateNgayHenTraMethod = HoSoDichVuCongGrpc.getUpdateNgayHenTraMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateNgayHenTraMethod = HoSoDichVuCongGrpc.getUpdateNgayHenTraMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateNgayHenTraMethod = getUpdateNgayHenTraMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateNgayHenTra"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateNgayHenTra"))
                  .build();
          }
        }
     }
     return getUpdateNgayHenTraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTuChoiMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateNgayTuChoi",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTuChoiMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTuChoiMethod;
    if ((getUpdateNgayTuChoiMethod = HoSoDichVuCongGrpc.getUpdateNgayTuChoiMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateNgayTuChoiMethod = HoSoDichVuCongGrpc.getUpdateNgayTuChoiMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateNgayTuChoiMethod = getUpdateNgayTuChoiMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateNgayTuChoi"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateNgayTuChoi"))
                  .build();
          }
        }
     }
     return getUpdateNgayTuChoiMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateNgayTra",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTraMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayTraMethod;
    if ((getUpdateNgayTraMethod = HoSoDichVuCongGrpc.getUpdateNgayTraMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateNgayTraMethod = HoSoDichVuCongGrpc.getUpdateNgayTraMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateNgayTraMethod = getUpdateNgayTraMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateNgayTra"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateNgayTra"))
                  .build();
          }
        }
     }
     return getUpdateNgayTraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayKetThucXuLyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateNgayKetThucXuLy",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayKetThucXuLyMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getUpdateNgayKetThucXuLyMethod;
    if ((getUpdateNgayKetThucXuLyMethod = HoSoDichVuCongGrpc.getUpdateNgayKetThucXuLyMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getUpdateNgayKetThucXuLyMethod = HoSoDichVuCongGrpc.getUpdateNgayKetThucXuLyMethod) == null) {
          HoSoDichVuCongGrpc.getUpdateNgayKetThucXuLyMethod = getUpdateNgayKetThucXuLyMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "updateNgayKetThucXuLy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("updateNgayKetThucXuLy"))
                  .build();
          }
        }
     }
     return getUpdateNgayKetThucXuLyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getCreateGiaHanHenTraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createGiaHanHenTra",
      requestType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest.class,
      responseType = com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest,
      com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getCreateGiaHanHenTraMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getCreateGiaHanHenTraMethod;
    if ((getCreateGiaHanHenTraMethod = HoSoDichVuCongGrpc.getCreateGiaHanHenTraMethod) == null) {
      synchronized (HoSoDichVuCongGrpc.class) {
        if ((getCreateGiaHanHenTraMethod = HoSoDichVuCongGrpc.getCreateGiaHanHenTraMethod) == null) {
          HoSoDichVuCongGrpc.getCreateGiaHanHenTraMethod = getCreateGiaHanHenTraMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest, com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoDichVuCong", "createGiaHanHenTra"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoDichVuCongMethodDescriptorSupplier("createGiaHanHenTra"))
                  .build();
          }
        }
     }
     return getCreateGiaHanHenTraMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HoSoDichVuCongStub newStub(io.grpc.Channel channel) {
    return new HoSoDichVuCongStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HoSoDichVuCongBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new HoSoDichVuCongBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HoSoDichVuCongFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new HoSoDichVuCongFutureStub(channel);
  }

  /**
   */
  public static abstract class HoSoDichVuCongImplBase implements io.grpc.BindableService {

    /**
     */
    public void getHoSoDichVuCong(com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetHoSoDichVuCongMethod(), responseObserver);
    }

    /**
     */
    public void updateTrangThai(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateTrangThaiMethod(), responseObserver);
    }

    /**
     */
    public void addBoSungHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddBoSungHoSoMethod(), responseObserver);
    }

    /**
     */
    public void addGiayToKetQua(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddGiayToKetQuaMethod(), responseObserver);
    }

    /**
     */
    public void kySoGiayToKetQua(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getKySoGiayToKetQuaMethod(), responseObserver);
    }

    /**
     */
    public void addGiayToHanhChinh(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddGiayToHanhChinhMethod(), responseObserver);
    }

    /**
     */
    public void updateBoSungHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateBoSungHoSoMethod(), responseObserver);
    }

    /**
     */
    public void updateNgayTiepNhan(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateNgayTiepNhanMethod(), responseObserver);
    }

    /**
     */
    public void updateHinhThucTraHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateHinhThucTraHoSoMethod(), responseObserver);
    }

    /**
     */
    public void choPhepCongDanXemGTHC(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getChoPhepCongDanXemGTHCMethod(), responseObserver);
    }

    /**
     */
    public void choPhepCongDanXemBSHS(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getChoPhepCongDanXemBSHSMethod(), responseObserver);
    }

    /**
     */
    public void choPhepCongDanXemGTKQ(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getChoPhepCongDanXemGTKQMethod(), responseObserver);
    }

    /**
     */
    public void updateTrangThaiBoSung(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateTrangThaiBoSungMethod(), responseObserver);
    }

    /**
     */
    public void updateHoSoDichVuCong(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateHoSoDichVuCongMethod(), responseObserver);
    }

    /**
     */
    public void updateNgayHenTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateNgayHenTraMethod(), responseObserver);
    }

    /**
     */
    public void updateNgayTuChoi(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateNgayTuChoiMethod(), responseObserver);
    }

    /**
     */
    public void updateNgayTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateNgayTraMethod(), responseObserver);
    }

    /**
     */
    public void updateNgayKetThucXuLy(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateNgayKetThucXuLyMethod(), responseObserver);
    }

    /**
     */
    public void createGiaHanHenTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateGiaHanHenTraMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetHoSoDichVuCongMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_GET_HO_SO_DICH_VU_CONG)))
          .addMethod(
            getUpdateTrangThaiMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_TRANG_THAI)))
          .addMethod(
            getAddBoSungHoSoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_ADD_BO_SUNG_HO_SO)))
          .addMethod(
            getAddGiayToKetQuaMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_ADD_GIAY_TO_KET_QUA)))
          .addMethod(
            getKySoGiayToKetQuaMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_KY_SO_GIAY_TO_KET_QUA)))
          .addMethod(
            getAddGiayToHanhChinhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_ADD_GIAY_TO_HANH_CHINH)))
          .addMethod(
            getUpdateBoSungHoSoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_BO_SUNG_HO_SO)))
          .addMethod(
            getUpdateNgayTiepNhanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_NGAY_TIEP_NHAN)))
          .addMethod(
            getUpdateHinhThucTraHoSoMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_HINH_THUC_TRA_HO_SO)))
          .addMethod(
            getChoPhepCongDanXemGTHCMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_CHO_PHEP_CONG_DAN_XEM_GTHC)))
          .addMethod(
            getChoPhepCongDanXemBSHSMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_CHO_PHEP_CONG_DAN_XEM_BSHS)))
          .addMethod(
            getChoPhepCongDanXemGTKQMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_CHO_PHEP_CONG_DAN_XEM_GTKQ)))
          .addMethod(
            getUpdateTrangThaiBoSungMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_TRANG_THAI_BO_SUNG)))
          .addMethod(
            getUpdateHoSoDichVuCongMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_HO_SO_DICH_VU_CONG)))
          .addMethod(
            getUpdateNgayHenTraMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_NGAY_HEN_TRA)))
          .addMethod(
            getUpdateNgayTuChoiMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_NGAY_TU_CHOI)))
          .addMethod(
            getUpdateNgayTraMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_NGAY_TRA)))
          .addMethod(
            getUpdateNgayKetThucXuLyMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_UPDATE_NGAY_KET_THUC_XU_LY)))
          .addMethod(
            getCreateGiaHanHenTraMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest,
                com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>(
                  this, METHODID_CREATE_GIA_HAN_HEN_TRA)))
          .build();
    }
  }

  /**
   */
  public static final class HoSoDichVuCongStub extends io.grpc.stub.AbstractStub<HoSoDichVuCongStub> {
    private HoSoDichVuCongStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoDichVuCongStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoDichVuCongStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoDichVuCongStub(channel, callOptions);
    }

    /**
     */
    public void getHoSoDichVuCong(com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetHoSoDichVuCongMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTrangThai(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateTrangThaiMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addBoSungHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddBoSungHoSoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addGiayToKetQua(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddGiayToKetQuaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void kySoGiayToKetQua(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getKySoGiayToKetQuaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addGiayToHanhChinh(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddGiayToHanhChinhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateBoSungHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateBoSungHoSoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateNgayTiepNhan(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateNgayTiepNhanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateHinhThucTraHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateHinhThucTraHoSoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void choPhepCongDanXemGTHC(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getChoPhepCongDanXemGTHCMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void choPhepCongDanXemBSHS(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getChoPhepCongDanXemBSHSMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void choPhepCongDanXemGTKQ(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getChoPhepCongDanXemGTKQMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTrangThaiBoSung(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateTrangThaiBoSungMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateHoSoDichVuCong(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateHoSoDichVuCongMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateNgayHenTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateNgayHenTraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateNgayTuChoi(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateNgayTuChoiMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateNgayTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateNgayTraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateNgayKetThucXuLy(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateNgayKetThucXuLyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createGiaHanHenTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateGiaHanHenTraMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HoSoDichVuCongBlockingStub extends io.grpc.stub.AbstractStub<HoSoDichVuCongBlockingStub> {
    private HoSoDichVuCongBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoDichVuCongBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoDichVuCongBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoDichVuCongBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse getHoSoDichVuCong(com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest request) {
      return blockingUnaryCall(
          getChannel(), getGetHoSoDichVuCongMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateTrangThai(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateTrangThaiMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse addBoSungHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddBoSungHoSoMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse addGiayToKetQua(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddGiayToKetQuaMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse kySoGiayToKetQua(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request) {
      return blockingUnaryCall(
          getChannel(), getKySoGiayToKetQuaMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse addGiayToHanhChinh(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddGiayToHanhChinhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateBoSungHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateBoSungHoSoMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateNgayTiepNhan(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateNgayTiepNhanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateHinhThucTraHoSo(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateHinhThucTraHoSoMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse choPhepCongDanXemGTHC(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest request) {
      return blockingUnaryCall(
          getChannel(), getChoPhepCongDanXemGTHCMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse choPhepCongDanXemBSHS(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest request) {
      return blockingUnaryCall(
          getChannel(), getChoPhepCongDanXemBSHSMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse choPhepCongDanXemGTKQ(com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest request) {
      return blockingUnaryCall(
          getChannel(), getChoPhepCongDanXemGTKQMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateTrangThaiBoSung(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateTrangThaiBoSungMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateHoSoDichVuCong(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateHoSoDichVuCongMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateNgayHenTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateNgayHenTraMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateNgayTuChoi(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateNgayTuChoiMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateNgayTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateNgayTraMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse updateNgayKetThucXuLy(com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateNgayKetThucXuLyMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse createGiaHanHenTra(com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateGiaHanHenTraMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HoSoDichVuCongFutureStub extends io.grpc.stub.AbstractStub<HoSoDichVuCongFutureStub> {
    private HoSoDichVuCongFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoDichVuCongFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoDichVuCongFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoDichVuCongFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> getHoSoDichVuCong(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getGetHoSoDichVuCongMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateTrangThai(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateTrangThaiMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> addBoSungHoSo(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddBoSungHoSoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> addGiayToKetQua(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddGiayToKetQuaMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> kySoGiayToKetQua(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getKySoGiayToKetQuaMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> addGiayToHanhChinh(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddGiayToHanhChinhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateBoSungHoSo(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateBoSungHoSoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateNgayTiepNhan(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateNgayTiepNhanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateHinhThucTraHoSo(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateHinhThucTraHoSoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> choPhepCongDanXemGTHC(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getChoPhepCongDanXemGTHCMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> choPhepCongDanXemBSHS(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getChoPhepCongDanXemBSHSMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> choPhepCongDanXemGTKQ(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getChoPhepCongDanXemGTKQMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateTrangThaiBoSung(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateTrangThaiBoSungMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateHoSoDichVuCong(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateHoSoDichVuCongMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateNgayHenTra(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateNgayHenTraMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateNgayTuChoi(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateNgayTuChoiMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateNgayTra(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateNgayTraMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> updateNgayKetThucXuLy(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateNgayKetThucXuLyMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse> createGiaHanHenTra(
        com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateGiaHanHenTraMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_HO_SO_DICH_VU_CONG = 0;
  private static final int METHODID_UPDATE_TRANG_THAI = 1;
  private static final int METHODID_ADD_BO_SUNG_HO_SO = 2;
  private static final int METHODID_ADD_GIAY_TO_KET_QUA = 3;
  private static final int METHODID_KY_SO_GIAY_TO_KET_QUA = 4;
  private static final int METHODID_ADD_GIAY_TO_HANH_CHINH = 5;
  private static final int METHODID_UPDATE_BO_SUNG_HO_SO = 6;
  private static final int METHODID_UPDATE_NGAY_TIEP_NHAN = 7;
  private static final int METHODID_UPDATE_HINH_THUC_TRA_HO_SO = 8;
  private static final int METHODID_CHO_PHEP_CONG_DAN_XEM_GTHC = 9;
  private static final int METHODID_CHO_PHEP_CONG_DAN_XEM_BSHS = 10;
  private static final int METHODID_CHO_PHEP_CONG_DAN_XEM_GTKQ = 11;
  private static final int METHODID_UPDATE_TRANG_THAI_BO_SUNG = 12;
  private static final int METHODID_UPDATE_HO_SO_DICH_VU_CONG = 13;
  private static final int METHODID_UPDATE_NGAY_HEN_TRA = 14;
  private static final int METHODID_UPDATE_NGAY_TU_CHOI = 15;
  private static final int METHODID_UPDATE_NGAY_TRA = 16;
  private static final int METHODID_UPDATE_NGAY_KET_THUC_XU_LY = 17;
  private static final int METHODID_CREATE_GIA_HAN_HEN_TRA = 18;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HoSoDichVuCongImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HoSoDichVuCongImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_HO_SO_DICH_VU_CONG:
          serviceImpl.getHoSoDichVuCong((com.fds.flex.grpc.HoSoDichVuCongOuterClass.GetHSDVCRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TRANG_THAI:
          serviceImpl.updateTrangThai((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_ADD_BO_SUNG_HO_SO:
          serviceImpl.addBoSungHoSo((com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateBSHSRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_ADD_GIAY_TO_KET_QUA:
          serviceImpl.addGiayToKetQua((com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_KY_SO_GIAY_TO_KET_QUA:
          serviceImpl.kySoGiayToKetQua((com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTKQRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_ADD_GIAY_TO_HANH_CHINH:
          serviceImpl.addGiayToHanhChinh((com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGTHCRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BO_SUNG_HO_SO:
          serviceImpl.updateBoSungHoSo((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateBSHSRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_NGAY_TIEP_NHAN:
          serviceImpl.updateNgayTiepNhan((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTiepNhanRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_HINH_THUC_TRA_HO_SO:
          serviceImpl.updateHinhThucTraHoSo((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHinhThucTraHoSoRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CHO_PHEP_CONG_DAN_XEM_GTHC:
          serviceImpl.choPhepCongDanXemGTHC((com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTHCRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CHO_PHEP_CONG_DAN_XEM_BSHS:
          serviceImpl.choPhepCongDanXemBSHS((com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemBSHSRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CHO_PHEP_CONG_DAN_XEM_GTKQ:
          serviceImpl.choPhepCongDanXemGTKQ((com.fds.flex.grpc.HoSoDichVuCongOuterClass.XemGTKQRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TRANG_THAI_BO_SUNG:
          serviceImpl.updateTrangThaiBoSung((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateTrangThaiBoSungRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_HO_SO_DICH_VU_CONG:
          serviceImpl.updateHoSoDichVuCong((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateHoSoDVCRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_NGAY_HEN_TRA:
          serviceImpl.updateNgayHenTra((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayHenTraRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_NGAY_TU_CHOI:
          serviceImpl.updateNgayTuChoi((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTuChoiRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_NGAY_TRA:
          serviceImpl.updateNgayTra((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayTraRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_NGAY_KET_THUC_XU_LY:
          serviceImpl.updateNgayKetThucXuLy((com.fds.flex.grpc.HoSoDichVuCongOuterClass.UpdateNgayKetThucXuLyRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_GIA_HAN_HEN_TRA:
          serviceImpl.createGiaHanHenTra((com.fds.flex.grpc.HoSoDichVuCongOuterClass.CreateGiaHanHenTraRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoDichVuCongOuterClass.APIResponse>) responseObserver);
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

  private static abstract class HoSoDichVuCongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HoSoDichVuCongBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.HoSoDichVuCongOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HoSoDichVuCong");
    }
  }

  private static final class HoSoDichVuCongFileDescriptorSupplier
      extends HoSoDichVuCongBaseDescriptorSupplier {
    HoSoDichVuCongFileDescriptorSupplier() {}
  }

  private static final class HoSoDichVuCongMethodDescriptorSupplier
      extends HoSoDichVuCongBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HoSoDichVuCongMethodDescriptorSupplier(String methodName) {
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
      synchronized (HoSoDichVuCongGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HoSoDichVuCongFileDescriptorSupplier())
              .addMethod(getGetHoSoDichVuCongMethod())
              .addMethod(getUpdateTrangThaiMethod())
              .addMethod(getAddBoSungHoSoMethod())
              .addMethod(getAddGiayToKetQuaMethod())
              .addMethod(getKySoGiayToKetQuaMethod())
              .addMethod(getAddGiayToHanhChinhMethod())
              .addMethod(getUpdateBoSungHoSoMethod())
              .addMethod(getUpdateNgayTiepNhanMethod())
              .addMethod(getUpdateHinhThucTraHoSoMethod())
              .addMethod(getChoPhepCongDanXemGTHCMethod())
              .addMethod(getChoPhepCongDanXemBSHSMethod())
              .addMethod(getChoPhepCongDanXemGTKQMethod())
              .addMethod(getUpdateTrangThaiBoSungMethod())
              .addMethod(getUpdateHoSoDichVuCongMethod())
              .addMethod(getUpdateNgayHenTraMethod())
              .addMethod(getUpdateNgayTuChoiMethod())
              .addMethod(getUpdateNgayTraMethod())
              .addMethod(getUpdateNgayKetThucXuLyMethod())
              .addMethod(getCreateGiaHanHenTraMethod())
              .build();
        }
      }
    }
    return result;
  }
}
