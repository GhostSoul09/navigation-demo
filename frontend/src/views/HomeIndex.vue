<template>
  <div class="home-index">
    <!-- Iterate over categories -->
    <div v-for="category in categories" :key="category.id" class="category-section">
      <h2 class="category-title">
        <el-icon style="vertical-align: middle; margin-right: 8px">
          <component :is="category.icon" />
        </el-icon>
        {{ category.name }}
      </h2>
      
      <!-- Grid layout for cards -->
      <el-row :gutter="20">
        <el-col 
          v-for="site in category.sites" 
          :key="site.id" 
          :xs="24" :sm="12" :md="8" :lg="6" :xl="6"
          class="site-col"
        >
          <SiteCard 
            :title="site.title" 
            :description="site.description" 
            :url="site.url"
            :icon="site.icon"
          />
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import axios from 'axios';
import SiteCard from '../components/SiteCard.vue';

// Define interfaces (like Java Classes/DTOs) for type safety
interface Site {
  id: number;
  title: string;
  description: string;
  url: string;
  icon: string;
}

interface Category {
  id: number;
  name: string;
  icon: string;
  sites: Site[];
}

// Data state
const categories = ref<Category[]>([]);

// Fetch data from backend on mount
onMounted(async () => {
    try {
        // In development, the proxy in vite.config.ts should handle /api -> backend:8080
        const response = await axios.get('/api/categories');
        categories.value = response.data;
    } catch (error) {
        console.error('Failed to fetch categories:', error);
    }
});
</script>

<style scoped>
.home-index {
  padding: 20px;
}

.category-section {
  margin-bottom: 40px;
}

.category-title {
  font-size: 24px;
  color: #303133;
  margin-bottom: 20px;
  border-bottom: 2px solid #f0f2f5;
  padding-bottom: 10px;
}

.site-col {
  margin-bottom: 20px;
}
</style>
