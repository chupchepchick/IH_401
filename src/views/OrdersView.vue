<template>
  <div class="container mt-4">
    <h2 class="mb-4">Замовлення та оплата</h2>

    <div v-if="errorMsg" class="alert alert-danger">{{ errorMsg }}</div>

    <div class="card mb-4 shadow-sm">
      <div class="card-header bg-primary text-white">Оформити нове замовлення</div>
      <div class="card-body">
        <form @submit.prevent="placeOrder" class="row g-3">
          <div class="col-md-4">
            <input v-model="clientName" type="text" class="form-control" placeholder="ПІБ клієнта" required>
          </div>
          <div class="col-md-4">
            <select v-model="selectedProductId" class="form-select" required>
              <option disabled value="">Оберіть товар</option>
              <option v-for="p in products" :key="p.id" :value="p.id">
                {{ p.title }} ({{ p.price }} грн)
              </option>
            </select>
          </div>
          <div class="col-md-2">
            <input v-model.number="quantity" type="number" min="1" class="form-control" required>
          </div>
          <div class="col-md-2">
            <button type="submit" class="btn btn-primary w-100">Замовити</button>
          </div>
        </form>
      </div>
    </div>

    <table class="table table-bordered table-hover shadow-sm">
      <thead class="table-light">
        <tr>
          <th>№</th>
          <th>Клієнт</th>
          <th>Товар</th>
          <th>Кількість</th>
          <th>Сума</th>
          <th>Статус</th>
          <th>Дія</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="order in orders" :key="order.id">
          <td>{{ order.id }}</td>
          <td>{{ order.clientName }}</td>
          <td>{{ order.productTitle }}</td>
          <td>{{ order.quantity }}</td>
          <td>{{ order.total }} грн</td>
          <td>
            <span :class="order.status === 'Оплачено' ? 'badge bg-success' : 'badge bg-warning text-dark'">
              {{ order.status }}
            </span>
          </td>
          <td>
            <button v-if="order.status !== 'Оплачено'" @click="payOrder(order.id)" class="btn btn-sm btn-success">
              Оплатити
            </button>
            <span v-else class="text-muted">Виконано</span>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
export default {
  data() {
    return {
      clientName: '',
      selectedProductId: '',
      quantity: 1,
      errorMsg: ''
    }
  },
  computed: {
    products() {
      return this.$store.state.products
    },
    orders() {
      return this.$store.state.orders
    }
  },
  methods: {
    placeOrder() {
      const isBlocked = this.$store.state.blacklist.some(
        b => b.clientName.toLowerCase() === this.clientName.trim().toLowerCase()
      )
      if (isBlocked) {
        this.errorMsg = `Відмовлено: клієнт "${this.clientName}" знаходиться у чорному списку!`
        return
      }
      this.errorMsg = ''
      const product = this.products.find(p => p.id === this.selectedProductId)
      this.$store.commit('CREATE_ORDER', {
        clientName: this.clientName,
        productTitle: product.title,
        quantity: this.quantity,
        total: product.price * this.quantity
      })
      this.clientName = ''
      this.selectedProductId = ''
      this.quantity = 1
    },
    payOrder(id) {
      this.$store.commit('PAY_ORDER', id)
    }
  }
}
</script>