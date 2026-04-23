import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'vote-home',
      component: () => import('../views/VoteHome.vue'), 
      meta: { title: '玉山銀行 - 線上投票系統' }
    },
    {
      path: '/admin',
      name: 'vote-admin',
      component: () => import('../views/VoteAdmin.vue'),
      meta: { title: '投票後台管理' }
    }
  ]
})

router.beforeEach((to, from, next) => {
  const pageTitle = to.meta.title
  document.title = pageTitle ? pageTitle : '玉山銀行線上投票系統'
  next()
})

export default router