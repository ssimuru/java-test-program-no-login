package com.example.sftp.service;

import com.example.sftp.domain.FileInfo;
import com.example.sftp.domain.ServerInfo;
import com.example.sftp.dto.FileUploadRequest;
import com.example.sftp.dto.SftpTransferRequest;
import com.example.sftp.dto.TransferResult;
import com.example.sftp.mapper.FileInfoMapper;
import com.example.sftp.mapper.ServerInfoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileService {

    private final FileInfoMapper fileInfoMapper;
    private final ServerInfoMapper serverInfoMapper;
    private final SftpService sftpService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public List<FileInfo> findAll() {
        return fileInfoMapper.findAll();
    }

    public FileInfo findById(Long id) {
        return fileInfoMapper.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("파일을 찾을 수 없습니다. id=" + id));
    }

    public FileInfo upload(FileUploadRequest request) throws IOException {
        MultipartFile multipartFile = request.getFile();

        // 저장 디렉토리 생성 (절대경로로 변환)
        File dir = new File(uploadDir).getAbsoluteFile();
        if (!dir.exists()) dir.mkdirs();

        // UUID로 저장 파일명 생성
        String storedFileName = UUID.randomUUID() + "_" + multipartFile.getOriginalFilename();
        File dest = new File(dir, storedFileName).getAbsoluteFile();
        multipartFile.transferTo(dest);

        FileInfo fileInfo = FileInfo.builder()
                .originalFileName(multipartFile.getOriginalFilename())
                .storedFileName(storedFileName)
                .storedPath(dest.getAbsolutePath())
                .fileSize(multipartFile.getSize())
                .usedModel(request.getUsedModel())
                .validationDate(request.getValidationDate())
                .validationResult(request.getValidationResult())
                .remarks(request.getRemarks())
                .build();

        fileInfoMapper.insert(fileInfo);
        return fileInfo;
    }

    public List<TransferResult> transferToServers(SftpTransferRequest request) {
        FileInfo fileInfo = findById(request.getFileId());
        List<ServerInfo> servers = serverInfoMapper.findByIds(request.getServerIds());

        // 여러 서버에 동시 전송 (비동기)
        List<CompletableFuture<TransferResult>> futures = servers.stream()
                .map(server -> sftpService.transferFile(server, fileInfo))
                .collect(Collectors.toList());

        return futures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        FileInfo fileInfo = findById(id);
        // 로컬 파일 삭제
        File file = new File(fileInfo.getStoredPath());
        if (file.exists()) file.delete();
        fileInfoMapper.delete(id);
    }
}
