<script setup>
import { ref, onMounted } from 'vue'
import { fetchHealth } from '@/api/health'
import { useSystemStore } from '@/stores/system'

const systemStore = useSystemStore()
const healthStatus = ref(null)
const errorMsg = ref('')

onMounted(async () => {
  try {
    const result = await fetchHealth()
    healthStatus.value = result.data
  } catch (err) {
    errorMsg.value = err.message
  }
})
</script>

<template>
  <div class="page-container">
    <h1 class="page-title">欢迎使用 {{ systemStore.appTitle }}</h1>

    <div class="card welcome-card">
      <p class="welcome-card__desc">企业级前后端分离空工程，开箱即用。</p>

      <div class="welcome-card__status">
        <h3>服务状态</h3>
        <div v-if="healthStatus" class="status-ok">
          <span>{{ healthStatus.application }}</span>
          <span class="badge">{{ healthStatus.status }}</span>
        </div>
        <div v-else-if="errorMsg" class="status-error">
          后端未连接：{{ errorMsg }}
        </div>
        <div v-else class="status-loading">检测中...</div>
      </div>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.welcome-card {
  &__desc {
    color: $text-regular;
    margin-bottom: 20px;
  }

  &__status {
    h3 {
      font-size: 14px;
      color: $text-secondary;
      margin-bottom: 8px;
    }
  }
}

.status-ok {
  display: flex;
  align-items: center;
  gap: 12px;
  color: $text-primary;

  .badge {
    display: inline-block;
    padding: 2px 10px;
    border-radius: 12px;
    font-size: 12px;
    color: $color-success;
    background: rgba(103, 194, 58, 0.1);
  }
}

.status-error {
  color: $color-danger;
  font-size: 13px;
}

.status-loading {
  color: $text-secondary;
  font-size: 13px;
}
</style>
