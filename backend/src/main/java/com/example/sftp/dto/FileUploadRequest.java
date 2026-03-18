package com.example.sftp.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Getter
@Setter
public class FileUploadRequest {
    private MultipartFile file;
    private String usedModel;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate validationDate;

    private String validationResult;
    private String remarks;
}
