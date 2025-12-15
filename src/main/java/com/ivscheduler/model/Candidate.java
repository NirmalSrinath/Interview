package com.ivscheduler.model;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Candidate {

    private Long id;
    @NotBlank(message = "Name must not be blank")
    @Size(min = 2, max = 30, message = "Name must be between 2 and 30 characters long")
    @Pattern(regexp = "^[a-zA-Z]{2,20}$", message = "Username must be 2-20 characters long.")
    private String name;
    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email should be valid")
    // @Pattern(regexp = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$", message = "Invalid email format.")
    private String email;
    private String resumeUrl;
    private String fullName;
    private Double experience;
    private List<String> language;
    private Integer noticePeriod;
    private String lastWorkingDay;@Pattern(regexp = "^\\d{10}$", message = "Phone number must be exactly 10 digits")
    private String mobileNumber;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
