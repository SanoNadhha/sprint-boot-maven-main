package com.uom.selabs.student_api.student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentRequest(
		@NotBlank String name,
		@Email @NotBlank String email,
		@NotNull @Min(1) Integer age) {
}