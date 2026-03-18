package com.example.sftp.service;

import com.example.sftp.domain.ServerInfo;
import com.example.sftp.mapper.ServerInfoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServerService {

    private final ServerInfoMapper serverInfoMapper;

    public List<ServerInfo> findAll() {
        return serverInfoMapper.findAll();
    }

    public ServerInfo findById(Long id) {
        return serverInfoMapper.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("서버를 찾을 수 없습니다. id=" + id));
    }

    public ServerInfo create(ServerInfo serverInfo) {
        serverInfoMapper.insert(serverInfo);
        return serverInfo;
    }

    public ServerInfo update(Long id, ServerInfo serverInfo) {
        findById(id); // 존재 확인
        serverInfo.setId(id);
        serverInfoMapper.update(serverInfo);
        return serverInfo;
    }

    public void delete(Long id) {
        findById(id); // 존재 확인
        serverInfoMapper.delete(id);
    }
}
