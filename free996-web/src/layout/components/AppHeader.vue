<script setup>
import { useSystemStore } from '@/stores/system'

const systemStore = useSystemStore()
</script>

<template>
  <header class="app-header">
    <div class="app-header__left">
      <button class="app-header__toggle" @click="systemStore.toggleSidebar">
        ☰
      </button>
      <span class="app-header__title">{{ systemStore.appTitle }}</span>
    </div>
    <div class="app-header__right">
      <span class="app-header__user">管理员</span>
    </div>
  </header>
</template>

<style lang="scss" scoped>
.app-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: $header-height;
  padding: 0 20px;
  background: $bg-header;
  box-shadow: $shadow-light;
  z-index: 10;

  &__left {
    display: flex;
    align-items: center;
    gap: 12px;
  }

  &__toggle {
    cursor: pointer;
    font-size: 18px;
    color: $text-regular;
    padding: 4px 8px;
    border-radius: $border-radius;
    transition: $transition-base;

    &:hover {
      background: $bg-page;
      color: $color-primary;
    }
  }

  &__title {
    font-size: 16px;
    font-weight: 600;
    color: $text-primary;
  }

  &__user {
    font-size: 14px;
    color: $text-regular;
  }
}
</style>
