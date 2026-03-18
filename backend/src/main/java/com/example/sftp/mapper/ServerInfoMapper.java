package com.example.sftp.mapper;

import com.example.sftp.domain.ServerInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ServerInfoMapper {
    List<ServerInfo> findAll();
    List<ServerInfo> findByIds(List<Long> ids);
    Optional<ServerInfo> findById(Long id);
    void insert(ServerInfo serverInfo);
    void update(ServerInfo serverInfo);
    void delete(Long id);
}
