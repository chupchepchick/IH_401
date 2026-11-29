<template>
  <div class="container mt-4">
    <h2 class="mb-4">Чорний список неплатників</h2>

    <div class="card mb-4 shadow-sm">
      <div class="card-header bg-danger text-white">Занести неплатника до чорного списку</div>
      <div class="card-body">
        <form @submit.prevent="addToBlacklist" class="row g-3">
          <div class="col-md-3">
            <input v-model="entry.clientName" type="text" class="form-control" placeholder="ПІБ клієнта" required>
          </div>
          <div class="col-md-3">
            <input v-model="entry.email" type="email" class="form-control" placeholder="Email" required>
          </div>
          <div class="col-md-4">
            <input v-model="entry.reason" type="text" class="form-control" placeholder="Причина блокування" required>
          </div>
          <div class="col-md-2">
            <button type="submit" class="btn btn-danger w-100">Заблокувати</button>
          </div>
        </form>
      </div>
    </div>

    <table class="table table-striped table-bordered shadow-sm">
      <thead class="table-dark">
        <tr>
          <th>ПІБ клієнта</th>
          <th>Email</th>
          <th>Причина</th>
          <th>Дата внесення</th>
          <th>Дія</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in blacklist" :key="item.id">
          <td>{{ item.clientName }}</td>
          <td>{{ item.email }}</td>
          <td>{{ item.reason }}</td>
          <td>{{ item.date }}</td>
          <td>
            <button @click="remove(item.id)" class="btn btn-sm btn-outline-secondary">Розблокувати</button>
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
      entry: { clientName: '', email: '', reason: '' }
    }
  },
  computed: {
    blacklist() {
      return this.$store.state.blacklist
    }
  },
  methods: {
    addToBlacklist() {
      this.$store.commit('ADD_TO_BLACKLIST', { ...this.entry })
      this.entry = { clientName: '', email: '', reason: '' }
    },
    remove(id) {
      this.$store.commit('REMOVE_FROM_BLACKLIST', id)
    }
  }
}
</script>