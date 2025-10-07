<template>
  <TUDlogo />
  <PrisonForm msg="Welcome to Your Vue.js App"/>
</template>

<script>
import PrisonForm from './components/HelloWorld.vue'
import TUDlogo from './components/TUDlogo.vue'

export default {
  name: 'App',
  components: {
    PrisonForm,
    TUDlogo
  }
}
</script>

<style>
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
  margin-top: 60px;
}
</style>
