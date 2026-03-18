package com.example.sftp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TransferResult {
    private Long serverId;
    private String serverName;
    private boolean success;
    private String message;
}
