package com.example.sftp.controller;

import com.example.sftp.domain.ServerInfo;
import com.example.sftp.service.ServerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ServerController {

    private final ServerService serverService;

    @GetMapping
    public ResponseEntity<List<ServerInfo>> findAll() {
        return ResponseEntity.ok(serverService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServerInfo> findById(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ServerInfo> create(@RequestBody ServerInfo serverInfo) {
        return ResponseEntity.ok(serverService.create(serverInfo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServerInfo> update(@PathVariable Long id, @RequestBody ServerInfo serverInfo) {
        return ResponseEntity.ok(serverService.update(id, serverInfo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serverService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
