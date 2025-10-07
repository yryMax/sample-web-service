<!-- src/components/Logo.vue -->
<template>
  <div class="logo-container">
    <img src="../assets/TUDlogo.png" alt="TUDlogo" class="TUDlogo" />
  </div>
</template>

<script>
export default {
  name: 'TUDlogo',
};
</script>

<style scoped>
.TUDlogo-container {
  position: absolute;
  top: 10px;
  left: 10px;
}
.TUDlogo {
  width: 250;
  height: 100px;
}
</style>
