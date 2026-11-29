<template>
  <div class="container mt-4">
    <h2 class="mb-4">Каталог товарів інтернет-магазину</h2>

    <div class="card mb-4 shadow-sm">
      <div class="card-header bg-dark text-white">Панель адміністратора: додати товар</div>
      <div class="card-body">
        <form @submit.prevent="submitProduct" class="row g-3">
          <div class="col-md-3">
            <input v-model="newProduct.title" type="text" class="form-control" placeholder="Назва товару" required>
          </div>
          <div class="col-md-4">
            <input v-model="newProduct.description" type="text" class="form-control" placeholder="Опис" required>
          </div>
          <div class="col-md-2">
            <input v-model.number="newProduct.price" type="number" class="form-control" placeholder="Ціна (грн)" required>
          </div>
          <div class="col-md-1">
            <input v-model.number="newProduct.stock" type="number" class="form-control" placeholder="К-сть" required>
          </div>
          <div class="col-md-2">
            <button type="submit" class="btn btn-success w-100">Додати</button>
          </div>
        </form>
      </div>
    </div>

    <div class="row">
      <div v-for="product in products" :key="product.id" class="col-md-4 mb-3">
        <div class="card h-100 shadow-sm">
          <div class="card-body d-flex flex-column">
            <h5 class="card-title">{{ product.title }}</h5>
            <p class="card-text text-muted">{{ product.description }}</p>
            <p class="mt-auto mb-2"><strong>Ціна:</strong> {{ product.price }} грн | <strong>В наявності:</strong> {{ product.stock }} шт.</p>
            <div class="d-flex gap-2">
              <router-link to="/orders" class="btn btn-primary btn-sm flex-grow-1">Замовити</router-link>
              <button @click="deleteProduct(product.id)" class="btn btn-outline-danger btn-sm">Видалити</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      newProduct: { title: '', description: '', price: null, stock: 1 }
    }
  },
  computed: {
    products() {
      return this.$store.state.products
    }
  },
  methods: {
    submitProduct() {
      this.$store.dispatch('addProduct', { ...this.newProduct })
      this.newProduct = { title: '', description: '', price: null, stock: 1 }
    },
    deleteProduct(id) {
      this.$store.commit('DELETE_PRODUCT', id)
    }
  }
}
</script>