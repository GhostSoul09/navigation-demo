<template>
  <el-container class="layout-container">
    <!-- Header Section -->
    <el-header class="header">
      <div class="logo">
        <el-icon class="logo-icon"><Compass /></el-icon>
        <span>NavPortal</span>
      </div>
      <div class="header-actions">
        <!-- Example mock login button -->
        <el-button type="primary" size="small">Login</el-button>
      </div>
    </el-header>

    <!-- Main Content Section -->
    <el-main class="main-content">
      <!-- 
        router-view is a placeholder where the specific view (like HomeIndex) will be rendered 
        Since we are not fully using router yet, we plug the component directly in App.vue, 
        but usually this wraps <slot /> or <router-view /> 
      -->
      <slot />
    </el-main>

    <!-- Footer Section -->
    <el-footer class="footer">
      <p>&copy; 2025 Navigation Portal. All rights reserved.</p>
    </el-footer>
  </el-container>
</template>

<script lang="ts" setup>
// Layout logic here
</script>

<style scoped>
.layout-container {
  min-height: 100vh;
  background-color: #f5f7fa; /* Light grey background */
}

.header {
  background-color: #fff;
  border-bottom: 1px solid #dcdfe6;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.logo {
  display: flex;
  align-items: center;
  font-size: 20px;
  font-weight: bold;
  color: #409EFF;
}

.logo-icon {
  margin-right: 8px;
  font-size: 24px;
}

.main-content {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
  width: 100%;
}

.footer {
  text-align: center;
  color: #909399;
  font-size: 14px;
  padding: 20px;
}
</style>
