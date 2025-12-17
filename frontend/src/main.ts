import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
// Generic style
import './style.css'
import App from './App.vue'

const app = createApp(App)

// Use Element Plus
app.use(ElementPlus)

// Register all Element Plus Icons globally for convenience
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

app.mount('#app')
