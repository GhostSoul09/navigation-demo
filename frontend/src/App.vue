<template>
  <MainLayout>
    <HomeIndex />
  </MainLayout>
</template>

<script setup lang="ts">
import MainLayout from './layout/MainLayout.vue'
import HomeIndex from './views/HomeIndex.vue'
</script>

<style>
/* Reset some default body margins */
body {
  margin: 0;
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', '微软雅黑', Arial, sans-serif;
  background-color: #f5f7fa;
}
</style>
