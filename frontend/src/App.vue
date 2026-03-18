<template>
  <el-container style="height: 100vh;">
    <el-header style="background-color: #409eff; display: flex; align-items: center;">
      <span style="color: white; font-size: 18px; font-weight: bold;">SFTP 파일 관리 시스템</span>
    </el-header>
    <el-container>
      <el-aside width="200px" style="background-color: #f5f7fa;">
        <el-menu :router="true" :default-active="$route.path">
          <el-menu-item index="/files">
            <el-icon><Document /></el-icon>
            <span>파일 목록</span>
          </el-menu-item>
          <el-menu-item index="/files/upload">
            <el-icon><Upload /></el-icon>
            <span>파일 업로드</span>
          </el-menu-item>
          <el-menu-item index="/servers">
            <el-icon><Server /></el-icon>
            <span>서버 관리</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
</script>

<style>
* { margin: 0; padding: 0; box-sizing: border-box; }
body { font-family: 'Malgun Gothic', sans-serif; }
</style>
