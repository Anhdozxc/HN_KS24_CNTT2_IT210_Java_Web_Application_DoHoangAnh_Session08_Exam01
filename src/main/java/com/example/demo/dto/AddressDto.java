// Phần 2 - Thực thi (Sửa mã theo JSR 380)
package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    // @NotBlank: không cho phép null, chuỗi rỗng "" hoặc chỉ chứa khoảng trắng "   "
    @NotBlank(message = "Tên người nhận không được để trống")
    private String receiverName;
    // Áp dụng tương tự cho địa chỉ chi tiết
    @NotBlank(message = "Địa chỉ không được để trống")
    private String detailedAddress;
    // getter
    public String getReceiverName() {
        return receiverName;
    }
    // setter
    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }
    // getter
    public String getDetailedAddress() {
        return detailedAddress;
    }
    // setter
    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }
}