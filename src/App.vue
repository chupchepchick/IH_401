<template>
  <div>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <div class="container">
        <router-link class="navbar-brand" to="/">Інтернет-магазин</router-link>
        <div class="navbar-nav">
          <router-link class="nav-link" active-class="active" to="/">Каталог товарів</router-link>
          <router-link class="nav-link" active-class="active" to="/orders">Замовлення та оплата</router-link>
          <router-link class="nav-link" active-class="active" to="/blacklist">Чорний список</router-link>
        </div>
      </div>
    </nav>
    <router-view />
  </div>
</template>