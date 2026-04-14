// Phần 2 - Thực thi (Sửa mã theo JSR 380)
package com.example.demo.controller;

import com.example.demo.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {
        // @Valid: kích hoạt cơ chế validation (JSR 380)
        // Nếu dữ liệu sai null, rỗng, hoặc toàn khoảng trắng, sẽ bị chặn tại đây
        // Nếu hợp lệ thì mới chạy xuống đây
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}