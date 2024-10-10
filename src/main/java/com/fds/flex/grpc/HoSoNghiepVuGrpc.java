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
    comments = "Source: HoSoNghiepVu.proto")
public final class HoSoNghiepVuGrpc {

  private HoSoNghiepVuGrpc() {}

  public static final String SERVICE_NAME = "HoSoNghiepVu";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getAddDanhMucGiayToMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "addDanhMucGiayTo",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getAddDanhMucGiayToMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getAddDanhMucGiayToMethod;
    if ((getAddDanhMucGiayToMethod = HoSoNghiepVuGrpc.getAddDanhMucGiayToMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getAddDanhMucGiayToMethod = HoSoNghiepVuGrpc.getAddDanhMucGiayToMethod) == null) {
          HoSoNghiepVuGrpc.getAddDanhMucGiayToMethod = getAddDanhMucGiayToMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "addDanhMucGiayTo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("addDanhMucGiayTo"))
                  .build();
          }
        }
     }
     return getAddDanhMucGiayToMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getUpdateByHoatDongThanhTraThanhVienDoanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateByHoatDongThanhTraThanhVienDoan",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getUpdateByHoatDongThanhTraThanhVienDoanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getUpdateByHoatDongThanhTraThanhVienDoanMethod;
    if ((getUpdateByHoatDongThanhTraThanhVienDoanMethod = HoSoNghiepVuGrpc.getUpdateByHoatDongThanhTraThanhVienDoanMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getUpdateByHoatDongThanhTraThanhVienDoanMethod = HoSoNghiepVuGrpc.getUpdateByHoatDongThanhTraThanhVienDoanMethod) == null) {
          HoSoNghiepVuGrpc.getUpdateByHoatDongThanhTraThanhVienDoanMethod = getUpdateByHoatDongThanhTraThanhVienDoanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "updateByHoatDongThanhTraThanhVienDoan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("updateByHoatDongThanhTraThanhVienDoan"))
                  .build();
          }
        }
     }
     return getUpdateByHoatDongThanhTraThanhVienDoanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getDeleteByHoatDongThanhTraThanhVienDoanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "deleteByHoatDongThanhTraThanhVienDoan",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getDeleteByHoatDongThanhTraThanhVienDoanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getDeleteByHoatDongThanhTraThanhVienDoanMethod;
    if ((getDeleteByHoatDongThanhTraThanhVienDoanMethod = HoSoNghiepVuGrpc.getDeleteByHoatDongThanhTraThanhVienDoanMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getDeleteByHoatDongThanhTraThanhVienDoanMethod = HoSoNghiepVuGrpc.getDeleteByHoatDongThanhTraThanhVienDoanMethod) == null) {
          HoSoNghiepVuGrpc.getDeleteByHoatDongThanhTraThanhVienDoanMethod = getDeleteByHoatDongThanhTraThanhVienDoanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "deleteByHoatDongThanhTraThanhVienDoan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("deleteByHoatDongThanhTraThanhVienDoan"))
                  .build();
          }
        }
     }
     return getDeleteByHoatDongThanhTraThanhVienDoanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getFilterHSNVByMaDinhDanhMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "filterHSNVByMaDinhDanh",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getFilterHSNVByMaDinhDanhMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getFilterHSNVByMaDinhDanhMethod;
    if ((getFilterHSNVByMaDinhDanhMethod = HoSoNghiepVuGrpc.getFilterHSNVByMaDinhDanhMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getFilterHSNVByMaDinhDanhMethod = HoSoNghiepVuGrpc.getFilterHSNVByMaDinhDanhMethod) == null) {
          HoSoNghiepVuGrpc.getFilterHSNVByMaDinhDanhMethod = getFilterHSNVByMaDinhDanhMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "filterHSNVByMaDinhDanh"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("filterHSNVByMaDinhDanh"))
                  .build();
          }
        }
     }
     return getFilterHSNVByMaDinhDanhMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByHoatDongThanhTraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createByHoatDongThanhTra",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByHoatDongThanhTraMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByHoatDongThanhTraMethod;
    if ((getCreateByHoatDongThanhTraMethod = HoSoNghiepVuGrpc.getCreateByHoatDongThanhTraMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getCreateByHoatDongThanhTraMethod = HoSoNghiepVuGrpc.getCreateByHoatDongThanhTraMethod) == null) {
          HoSoNghiepVuGrpc.getCreateByHoatDongThanhTraMethod = getCreateByHoatDongThanhTraMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "createByHoatDongThanhTra"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("createByHoatDongThanhTra"))
                  .build();
          }
        }
     }
     return getCreateByHoatDongThanhTraMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByThongBaoKetLuanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createByThongBaoKetLuan",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByThongBaoKetLuanMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByThongBaoKetLuanMethod;
    if ((getCreateByThongBaoKetLuanMethod = HoSoNghiepVuGrpc.getCreateByThongBaoKetLuanMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getCreateByThongBaoKetLuanMethod = HoSoNghiepVuGrpc.getCreateByThongBaoKetLuanMethod) == null) {
          HoSoNghiepVuGrpc.getCreateByThongBaoKetLuanMethod = getCreateByThongBaoKetLuanMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "createByThongBaoKetLuan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("createByThongBaoKetLuan"))
                  .build();
          }
        }
     }
     return getCreateByThongBaoKetLuanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByVuViecDonThuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createByVuViecDonThu",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByVuViecDonThuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByVuViecDonThuMethod;
    if ((getCreateByVuViecDonThuMethod = HoSoNghiepVuGrpc.getCreateByVuViecDonThuMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getCreateByVuViecDonThuMethod = HoSoNghiepVuGrpc.getCreateByVuViecDonThuMethod) == null) {
          HoSoNghiepVuGrpc.getCreateByVuViecDonThuMethod = getCreateByVuViecDonThuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "createByVuViecDonThu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("createByVuViecDonThu"))
                  .build();
          }
        }
     }
     return getCreateByVuViecDonThuMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByXuLyDonThuMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createByXuLyDonThu",
      requestType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest.class,
      responseType = com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest,
      com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByXuLyDonThuMethod() {
    io.grpc.MethodDescriptor<com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> getCreateByXuLyDonThuMethod;
    if ((getCreateByXuLyDonThuMethod = HoSoNghiepVuGrpc.getCreateByXuLyDonThuMethod) == null) {
      synchronized (HoSoNghiepVuGrpc.class) {
        if ((getCreateByXuLyDonThuMethod = HoSoNghiepVuGrpc.getCreateByXuLyDonThuMethod) == null) {
          HoSoNghiepVuGrpc.getCreateByXuLyDonThuMethod = getCreateByXuLyDonThuMethod = 
              io.grpc.MethodDescriptor.<com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest, com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "HoSoNghiepVu", "createByXuLyDonThu"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new HoSoNghiepVuMethodDescriptorSupplier("createByXuLyDonThu"))
                  .build();
          }
        }
     }
     return getCreateByXuLyDonThuMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HoSoNghiepVuStub newStub(io.grpc.Channel channel) {
    return new HoSoNghiepVuStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HoSoNghiepVuBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new HoSoNghiepVuBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HoSoNghiepVuFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new HoSoNghiepVuFutureStub(channel);
  }

  /**
   */
  public static abstract class HoSoNghiepVuImplBase implements io.grpc.BindableService {

    /**
     */
    public void addDanhMucGiayTo(com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getAddDanhMucGiayToMethod(), responseObserver);
    }

    /**
     */
    public void updateByHoatDongThanhTraThanhVienDoan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getUpdateByHoatDongThanhTraThanhVienDoanMethod(), responseObserver);
    }

    /**
     */
    public void deleteByHoatDongThanhTraThanhVienDoan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getDeleteByHoatDongThanhTraThanhVienDoanMethod(), responseObserver);
    }

    /**
     */
    public void filterHSNVByMaDinhDanh(com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFilterHSNVByMaDinhDanhMethod(), responseObserver);
    }

    /**
     */
    public void createByHoatDongThanhTra(com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateByHoatDongThanhTraMethod(), responseObserver);
    }

    /**
     */
    public void createByThongBaoKetLuan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateByThongBaoKetLuanMethod(), responseObserver);
    }

    /**
     */
    public void createByVuViecDonThu(com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateByVuViecDonThuMethod(), responseObserver);
    }

    /**
     */
    public void createByXuLyDonThu(com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getCreateByXuLyDonThuMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAddDanhMucGiayToMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_ADD_DANH_MUC_GIAY_TO)))
          .addMethod(
            getUpdateByHoatDongThanhTraThanhVienDoanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_UPDATE_BY_HOAT_DONG_THANH_TRA_THANH_VIEN_DOAN)))
          .addMethod(
            getDeleteByHoatDongThanhTraThanhVienDoanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_DELETE_BY_HOAT_DONG_THANH_TRA_THANH_VIEN_DOAN)))
          .addMethod(
            getFilterHSNVByMaDinhDanhMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_FILTER_HSNVBY_MA_DINH_DANH)))
          .addMethod(
            getCreateByHoatDongThanhTraMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_CREATE_BY_HOAT_DONG_THANH_TRA)))
          .addMethod(
            getCreateByThongBaoKetLuanMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_CREATE_BY_THONG_BAO_KET_LUAN)))
          .addMethod(
            getCreateByVuViecDonThuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_CREATE_BY_VU_VIEC_DON_THU)))
          .addMethod(
            getCreateByXuLyDonThuMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest,
                com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>(
                  this, METHODID_CREATE_BY_XU_LY_DON_THU)))
          .build();
    }
  }

  /**
   */
  public static final class HoSoNghiepVuStub extends io.grpc.stub.AbstractStub<HoSoNghiepVuStub> {
    private HoSoNghiepVuStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoNghiepVuStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoNghiepVuStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoNghiepVuStub(channel, callOptions);
    }

    /**
     */
    public void addDanhMucGiayTo(com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getAddDanhMucGiayToMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateByHoatDongThanhTraThanhVienDoan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getUpdateByHoatDongThanhTraThanhVienDoanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteByHoatDongThanhTraThanhVienDoan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getDeleteByHoatDongThanhTraThanhVienDoanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void filterHSNVByMaDinhDanh(com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFilterHSNVByMaDinhDanhMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createByHoatDongThanhTra(com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateByHoatDongThanhTraMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createByThongBaoKetLuan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateByThongBaoKetLuanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createByVuViecDonThu(com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateByVuViecDonThuMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createByXuLyDonThu(com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest request,
        io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getCreateByXuLyDonThuMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HoSoNghiepVuBlockingStub extends io.grpc.stub.AbstractStub<HoSoNghiepVuBlockingStub> {
    private HoSoNghiepVuBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoNghiepVuBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoNghiepVuBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoNghiepVuBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse addDanhMucGiayTo(com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request) {
      return blockingUnaryCall(
          getChannel(), getAddDanhMucGiayToMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse updateByHoatDongThanhTraThanhVienDoan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest request) {
      return blockingUnaryCall(
          getChannel(), getUpdateByHoatDongThanhTraThanhVienDoanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse deleteByHoatDongThanhTraThanhVienDoan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest request) {
      return blockingUnaryCall(
          getChannel(), getDeleteByHoatDongThanhTraThanhVienDoanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse filterHSNVByMaDinhDanh(com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest request) {
      return blockingUnaryCall(
          getChannel(), getFilterHSNVByMaDinhDanhMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse createByHoatDongThanhTra(com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateByHoatDongThanhTraMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse createByThongBaoKetLuan(com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateByThongBaoKetLuanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse createByVuViecDonThu(com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateByVuViecDonThuMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse createByXuLyDonThu(com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest request) {
      return blockingUnaryCall(
          getChannel(), getCreateByXuLyDonThuMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HoSoNghiepVuFutureStub extends io.grpc.stub.AbstractStub<HoSoNghiepVuFutureStub> {
    private HoSoNghiepVuFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private HoSoNghiepVuFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HoSoNghiepVuFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new HoSoNghiepVuFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> addDanhMucGiayTo(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getAddDanhMucGiayToMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> updateByHoatDongThanhTraThanhVienDoan(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getUpdateByHoatDongThanhTraThanhVienDoanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> deleteByHoatDongThanhTraThanhVienDoan(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getDeleteByHoatDongThanhTraThanhVienDoanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> filterHSNVByMaDinhDanh(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFilterHSNVByMaDinhDanhMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> createByHoatDongThanhTra(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateByHoatDongThanhTraMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> createByThongBaoKetLuan(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateByThongBaoKetLuanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> createByVuViecDonThu(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateByVuViecDonThuMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse> createByXuLyDonThu(
        com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getCreateByXuLyDonThuMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ADD_DANH_MUC_GIAY_TO = 0;
  private static final int METHODID_UPDATE_BY_HOAT_DONG_THANH_TRA_THANH_VIEN_DOAN = 1;
  private static final int METHODID_DELETE_BY_HOAT_DONG_THANH_TRA_THANH_VIEN_DOAN = 2;
  private static final int METHODID_FILTER_HSNVBY_MA_DINH_DANH = 3;
  private static final int METHODID_CREATE_BY_HOAT_DONG_THANH_TRA = 4;
  private static final int METHODID_CREATE_BY_THONG_BAO_KET_LUAN = 5;
  private static final int METHODID_CREATE_BY_VU_VIEC_DON_THU = 6;
  private static final int METHODID_CREATE_BY_XU_LY_DON_THU = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HoSoNghiepVuImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HoSoNghiepVuImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ADD_DANH_MUC_GIAY_TO:
          serviceImpl.addDanhMucGiayTo((com.fds.flex.grpc.HoSoNghiepVuOuterClass.AddDanhMucGiayToRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BY_HOAT_DONG_THANH_TRA_THANH_VIEN_DOAN:
          serviceImpl.updateByHoatDongThanhTraThanhVienDoan((com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_DELETE_BY_HOAT_DONG_THANH_TRA_THANH_VIEN_DOAN:
          serviceImpl.deleteByHoatDongThanhTraThanhVienDoan((com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThanhVienDoanDeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_FILTER_HSNVBY_MA_DINH_DANH:
          serviceImpl.filterHSNVByMaDinhDanh((com.fds.flex.grpc.HoSoNghiepVuOuterClass.MaDinhDanhRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_BY_HOAT_DONG_THANH_TRA:
          serviceImpl.createByHoatDongThanhTra((com.fds.flex.grpc.HoSoNghiepVuOuterClass.HoatDongThanhTraRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_BY_THONG_BAO_KET_LUAN:
          serviceImpl.createByThongBaoKetLuan((com.fds.flex.grpc.HoSoNghiepVuOuterClass.ThongBaoKetLuanRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_BY_VU_VIEC_DON_THU:
          serviceImpl.createByVuViecDonThu((com.fds.flex.grpc.HoSoNghiepVuOuterClass.VuViecDonThuRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
          break;
        case METHODID_CREATE_BY_XU_LY_DON_THU:
          serviceImpl.createByXuLyDonThu((com.fds.flex.grpc.HoSoNghiepVuOuterClass.XuLyDonThuRequest) request,
              (io.grpc.stub.StreamObserver<com.fds.flex.grpc.HoSoNghiepVuOuterClass.APIResponse>) responseObserver);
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

  private static abstract class HoSoNghiepVuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HoSoNghiepVuBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.fds.flex.grpc.HoSoNghiepVuOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HoSoNghiepVu");
    }
  }

  private static final class HoSoNghiepVuFileDescriptorSupplier
      extends HoSoNghiepVuBaseDescriptorSupplier {
    HoSoNghiepVuFileDescriptorSupplier() {}
  }

  private static final class HoSoNghiepVuMethodDescriptorSupplier
      extends HoSoNghiepVuBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HoSoNghiepVuMethodDescriptorSupplier(String methodName) {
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
      synchronized (HoSoNghiepVuGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HoSoNghiepVuFileDescriptorSupplier())
              .addMethod(getAddDanhMucGiayToMethod())
              .addMethod(getUpdateByHoatDongThanhTraThanhVienDoanMethod())
              .addMethod(getDeleteByHoatDongThanhTraThanhVienDoanMethod())
              .addMethod(getFilterHSNVByMaDinhDanhMethod())
              .addMethod(getCreateByHoatDongThanhTraMethod())
              .addMethod(getCreateByThongBaoKetLuanMethod())
              .addMethod(getCreateByVuViecDonThuMethod())
              .addMethod(getCreateByXuLyDonThuMethod())
              .build();
        }
      }
    }
    return result;
  }
}
