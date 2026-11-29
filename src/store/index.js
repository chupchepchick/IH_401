import { createStore } from 'vuex'
import axios from 'axios'

// Базова адреса твого бекенду з попередніх лаб
const API_URL = 'http://localhost:8080/api'

export default createStore({
  state: {
    products: [
      { id: 1, title: 'Роутер ASUS RT-AX55', description: 'Wi-Fi 6, дводіапазонний', price: 3200, stock: 12 },
      { id: 2, title: 'Монітор Dell 24"', description: 'IPS, FullHD, 75Hz', price: 5800, stock: 7 },
      { id: 3, title: 'Клавіатура Keychron K2', description: 'Механічна, бездротова', price: 4100, stock: 5 }
    ],
    orders: [
      { id: 101, clientName: 'Іван Петренко', productTitle: 'Роутер ASUS RT-AX55', quantity: 1, total: 3200, status: 'Оплачено' },
      { id: 102, clientName: 'Олег Сидоренко', productTitle: 'Монітор Dell 24"', quantity: 1, total: 5800, status: 'Очікує оплати' }
    ],
    blacklist: [
      { id: 1, clientName: 'Максим Коваль', email: 'koval@example.com', reason: 'Неоплата 2 замовлень поспіль', date: '2026-11-25' }
    ]
  },
  mutations: {
    ADD_PRODUCT(state, product) {
      state.products.push({ ...product, id: Date.now() })
    },
    DELETE_PRODUCT(state, id) {
      state.products = state.products.filter(p => p.id !== id)
    },
    CREATE_ORDER(state, order) {
      state.orders.push({ ...order, id: Math.floor(100 + Math.random() * 900), status: 'Очікує оплати' })
    },
    PAY_ORDER(state, orderId) {
      const order = state.orders.find(o => o.id === orderId)
      if (order) order.status = 'Оплачено'
    },
    ADD_TO_BLACKLIST(state, entry) {
      state.blacklist.push({ ...entry, id: Date.now(), date: new Date().toISOString().slice(0, 10) })
    },
    REMOVE_FROM_BLACKLIST(state, id) {
      state.blacklist = state.blacklist.filter(b => b.id !== id)
    }
  },
  actions: {
    // Спроба відправити запит на Spring WebFlux API з фолбеком на локальний стейт
    async addProduct({ commit }, product) {
      try {
        await axios.post(`${API_URL}/products`, product)
      } catch (e) {
        // Якщо бекенд вимкнений під час тесту фронтенду, працюємо локально
      }
      commit('ADD_PRODUCT', product)
    }
  }
})