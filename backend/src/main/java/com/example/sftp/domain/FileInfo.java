package com.example.sftp.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileInfo {
    private Long id;
    private String originalFileName;   // 원본 파일명
    private String storedFileName;     // 저장된 파일명 (UUID)
    private String storedPath;         // 서버 저장 경로
    private Long fileSize;             // 파일 크기 (bytes)
    private String usedModel;          // 사용 모델
    private LocalDate validationDate;  // 검증 날짜
    private String validationResult;   // 검증 결과
    private String remarks;            // 특이사항
    private LocalDateTime createdAt;   // 등록일시
}
