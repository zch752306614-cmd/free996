<script setup>
import { useSystemStore } from '@/stores/system'

const systemStore = useSystemStore()
</script>

<template>
  <main class="app-main">
    <div v-if="systemStore.pageLoading" class="app-main__loading">加载中...</div>
    <router-view v-slot="{ Component }">
      <transition name="fade" mode="out-in">
        <component :is="Component" />
      </transition>
    </router-view>
  </main>
</template>

<style lang="scss" scoped>
.app-main {
  flex: 1;
  overflow: auto;
  position: relative;

  &__loading {
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    padding: 8px;
    text-align: center;
    font-size: 12px;
    color: $color-primary;
    background: rgba(64, 158, 255, 0.08);
    z-index: 5;
  }
}
</style>
