package com.example.sftp.mapper;

import com.example.sftp.domain.FileInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface FileInfoMapper {
    List<FileInfo> findAll();
    Optional<FileInfo> findById(Long id);
    void insert(FileInfo fileInfo);
    void delete(Long id);
}
