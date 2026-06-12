import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useSystemStore = defineStore('system', () => {
  const sidebarCollapsed = ref(false)
  const pageLoading = ref(false)
  const appTitle = ref('free996')

  function toggleSidebar() {
    sidebarCollapsed.value = !sidebarCollapsed.value
  }

  function setPageLoading(loading) {
    pageLoading.value = loading
  }

  return {
    sidebarCollapsed,
    pageLoading,
    appTitle,
    toggleSidebar,
    setPageLoading
  }
})
