import { createRouter, createWebHistory } from 'vue-router'


const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
     {
      path: '/',
      redirect: '/nhan-vien' // 👈 thêm dòng này
    },
    {
      path: '/nhan-vien',
      name: 'nhan-vien',
    component: ()=> import('@/views/NhanVienView.vue'),
    },
    {
      path: '/tai-khoan',
      name: 'tai-khoan',
    component: ()=> import('@/views/TaiKhoanView.vue'),
    },
     {
      path: '/chuc-vu',
      name: 'chuc-vu',
    component: ()=> import('@/views/ChucVuView.vue'),
    },
    {
      path: '/thong-ke',
      name: 'thong-ke',
    component: ()=> import('@/views/ThongKeView.vue'),
    },
    {
      // path: '/about',
      // name: 'about',
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      // component: () => import('../views/AboutView.vue'),
    },
  ],
})

export default router
