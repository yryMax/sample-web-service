// src/router/index.js (对于 Vue 3)
import { createRouter, createWebHistory } from 'vue-router';
import TwoFALogin from '../components/TwoFALogin.vue';
import QRCode from '../components/QrCode.vue'; // 确保引入二维码组件

const routes = [
  {
    path: '/user',
    name: 'TwoFALogin',
    component: TwoFALogin,
  },
  {
    path: '/qrcode',
    name: 'QRCode',
    component: QRCode,
  },
  
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
