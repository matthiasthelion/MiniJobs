package org.example.minijobs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record CompanyRequest(
        @NotBlank(message = "Tên công ty không được để trống")
        @Size(max = 255, message = "Tên công ty tối đa 255 ký tự")
        String name,

        @NotBlank(message = "Địa chỉ không được để trống")
        @Size(max = 500, message = "Địa chỉ tối đa 500 ký tự")
        String address,

        @URL(message = "Website không đúng định dạng URL")
        @Size(max = 255, message = "Website tối đa 255 ký tự")
        String website
) {}
