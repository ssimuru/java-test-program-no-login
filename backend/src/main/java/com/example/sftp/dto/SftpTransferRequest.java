package com.example.sftp.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SftpTransferRequest {
    private Long fileId;
    private List<Long> serverIds;
}
