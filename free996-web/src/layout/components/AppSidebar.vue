<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useSystemStore } from '@/stores/system'

const route = useRoute()
const router = useRouter()
const systemStore = useSystemStore()

const menuList = [
  { path: '/home', title: '首页', icon: '🏠' }
]

const isCollapsed = computed(() => systemStore.sidebarCollapsed)

function navigate(path) {
  router.push(path)
}

function isActive(path) {
  return route.path === path
}
</script>

<template>
  <aside class="app-sidebar" :class="{ 'is-collapsed': isCollapsed }">
    <nav class="app-sidebar__nav">
      <ul>
        <li
          v-for="item in menuList"
          :key="item.path"
          class="app-sidebar__item"
          :class="{ 'is-active': isActive(item.path) }"
          @click="navigate(item.path)"
        >
          <span class="app-sidebar__icon">{{ item.icon }}</span>
          <span v-show="!isCollapsed" class="app-sidebar__text">{{ item.title }}</span>
        </li>
      </ul>
    </nav>
  </aside>
</template>

<style lang="scss" scoped>
.app-sidebar {
  width: $sidebar-width;
  background: $bg-sidebar;
  transition: $transition-base;
  overflow: hidden;
  flex-shrink: 0;

  &.is-collapsed {
    width: $sidebar-collapsed-width;
  }

  &__nav {
    padding: 12px 0;
  }

  &__item {
    display: flex;
    align-items: center;
    gap: 10px;
    padding: 12px 20px;
    color: rgba(255, 255, 255, 0.65);
    cursor: pointer;
    transition: $transition-base;

    &:hover,
    &.is-active {
      color: #fff;
      background: $color-primary;
    }
  }

  &__icon {
    font-size: 16px;
    flex-shrink: 0;
    width: 24px;
    text-align: center;
  }

  &__text {
    white-space: nowrap;
    font-size: 14px;
  }
}
</style>
