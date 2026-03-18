package com.example.sftp.service;

import com.example.sftp.domain.FileInfo;
import com.example.sftp.domain.ServerInfo;
import com.example.sftp.dto.TransferResult;
import com.jcraft.jsch.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Properties;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
public class SftpService {

    @Async
    public CompletableFuture<TransferResult> transferFile(ServerInfo server, FileInfo fileInfo) {
        Session session = null;
        ChannelSftp channel = null;

        try {
            JSch jsch = new JSch();
            session = jsch.getSession(server.getUsername(), server.getHost(), server.getPort());
            session.setPassword(server.getPassword());

            Properties config = new Properties();
            config.put("StrictHostKeyChecking", "no");
            session.setConfig(config);
            session.connect(10000);

            channel = (ChannelSftp) session.openChannel("sftp");
            channel.connect();

            // 원격 디렉토리 확인 및 이동
            ensureRemoteDirectory(channel, server.getRemotePath());
            channel.cd(server.getRemotePath());

            // 파일 전송
            File localFile = new File(fileInfo.getStoredPath());
            channel.put(localFile.getAbsolutePath(), fileInfo.getOriginalFileName());

            log.info("SFTP 전송 성공: {} -> {}:{}", fileInfo.getOriginalFileName(), server.getHost(), server.getRemotePath());
            return CompletableFuture.completedFuture(
                    new TransferResult(server.getId(), server.getServerName(), true, "전송 성공")
            );

        } catch (Exception e) {
            log.error("SFTP 전송 실패: {} -> {}", fileInfo.getOriginalFileName(), server.getHost(), e);
            return CompletableFuture.completedFuture(
                    new TransferResult(server.getId(), server.getServerName(), false, e.getMessage())
            );
        } finally {
            if (channel != null) channel.disconnect();
            if (session != null) session.disconnect();
        }
    }

    private void ensureRemoteDirectory(ChannelSftp channel, String remotePath) {
        String[] folders = remotePath.split("/");
        StringBuilder currentPath = new StringBuilder();

        for (String folder : folders) {
            if (folder.isEmpty()) {
                currentPath.append("/");
                continue;
            }
            currentPath.append(folder).append("/");
            try {
                channel.stat(currentPath.toString());
            } catch (SftpException e) {
                try {
                    channel.mkdir(currentPath.toString());
                } catch (SftpException ex) {
                    log.warn("디렉토리 생성 실패 (이미 존재할 수 있음): {}", currentPath);
                }
            }
        }
    }
}
