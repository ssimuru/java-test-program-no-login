package com.example.sftp.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServerInfo {
    private Long id;
    private String serverName;     // 서버 표시 이름
    private String host;           // 호스트 주소
    private Integer port;          // 포트 (기본 22)
    private String username;       // 접속 계정
    private String password;       // 비밀번호
    private String remotePath;     // 원격 업로드 경로
    private String description;    // 설명
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
