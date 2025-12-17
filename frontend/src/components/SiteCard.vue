<template>
  <!-- 
    el-card: Element Plus card component. 
    shadow="hover": Adds a shadow effect when hovering over the card.
    class="site-card": Custom class for additional styling.
    @click: Native click event handler.
  -->
  <el-card shadow="hover" class="site-card" @click="openLink">
    <div class="card-content">
      <!-- Icon section (optional) -->
      <el-icon class="site-icon" v-if="icon" :size="30">
        <!-- Dynamic component to render icon by name -->
        <component :is="icon" />
      </el-icon>

      <div class="site-info">
        <h3 class="site-title">{{ title }}</h3>
        <p class="site-desc">{{ description }}</p>
      </div>
    </div>
  </el-card>
</template>

<script lang="ts" setup>
// defineProps is a compiler macro in <script setup> and doesn't need to be imported

// Define the properties this component accepts (like Java constructor parameters)
const props = defineProps({
  title: {
    type: String,
    required: true
  },
  description: {
    type: String,
    default: 'No description available'
  },
  url: {
    type: String,
    required: true
  },
  icon: {
    type: String,
    default: 'Link' // Default icon name from Element Plus
  }
});

/**
 * Method to open the URL in a new tab.
 * Similar to a standard JavaScript function.
 */
const openLink = () => {
  if (props.url) {
    window.open(props.url, '_blank');
  }
};
</script>

/* Scoped styles verify this CSS only applies to this component */
.site-card {
  cursor: pointer;
  transition: transform 0.2s;
  /* Fixed Height Strategy:
     Set a specific height (e.g., 100px) to make all cards uniform.
     The internal flexbox layout will handle content adaptation.
  */
  height: 100px; 
  box-sizing: border-box;
}

.site-card:hover {
  transform: translateY(-5px); /* Lift effect on hover */
}

.card-content {
  display: flex;
  align-items: center;
  gap: 15px;
  height: 100%; /* Fill the fixed card height */
}

.site-icon {
  color: #409EFF; /* Element Plus primary blue */
  flex-shrink: 0; /* Prevent icon from shrinking */
}

.site-info {
  flex: 1;
  min-width: 0; /* CRITICAL: Enables text truncation in flex child */
}

.site-title {
  margin: 0;
  font-size: 16px;
  font-weight: bold;
  color: #303133;
  /* Text Truncation */
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.site-desc {
  margin: 5px 0 0;
  font-size: 13px;
  color: #909399;
  line-height: 1.4;
  /* Text Truncation: Allow 2 lines if supported, else 1 line */
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  /* Fallback for single line */
  /* white-space: nowrap; */ 
}
