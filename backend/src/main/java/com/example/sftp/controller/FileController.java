package com.example.sftp.controller;

import com.example.sftp.domain.FileInfo;
import com.example.sftp.dto.FileUploadRequest;
import com.example.sftp.dto.SftpTransferRequest;
import com.example.sftp.dto.TransferResult;
import com.example.sftp.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class FileController {

    private final FileService fileService;

    @GetMapping
    public ResponseEntity<List<FileInfo>> findAll() {
        return ResponseEntity.ok(fileService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FileInfo> findById(@PathVariable Long id) {
        return ResponseEntity.ok(fileService.findById(id));
    }

    @PostMapping
    public ResponseEntity<FileInfo> upload(FileUploadRequest request) throws IOException {
        return ResponseEntity.ok(fileService.upload(request));
    }

    @PostMapping("/transfer")
    public ResponseEntity<List<TransferResult>> transfer(@RequestBody SftpTransferRequest request) {
        return ResponseEntity.ok(fileService.transferToServers(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fileService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
