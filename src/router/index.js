import { createRouter, createWebHistory } from 'vue-router'
import CatalogView from '../views/CatalogView.vue'
import OrdersView from '../views/OrdersView.vue'
import BlacklistView from '../views/BlacklistView.vue'

const routes = [
  { path: '/', name: 'catalog', component: CatalogView },
  { path: '/orders', name: 'orders', component: OrdersView },
  { path: '/blacklist', name: 'blacklist', component: BlacklistView }
]

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes
})

export default router