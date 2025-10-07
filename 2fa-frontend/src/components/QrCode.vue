<template>
  <div class="login-container">
    <div class="login-card">
      <h2>Google Authenticator Validation</h2>
      <form @submit.prevent="submit">
        <input
          type="username"
          v-model="username"
          placeholder="Username"
          required
        />
        <input
          type="email"
          v-model="email"
          placeholder="Email"
          required
        />
        <input
          type="password"
          v-model="password"
          placeholder="6-8 digit password"
          required
        />
        <!-- QR Code 显示区域 -->
        <div v-if="qrCode">
          <h3>Scan this QR Code:</h3>
          <img :src="qrCode" id="qr" alt="QR Code" />
        </div>

        <button type="submit">{{'validate'}}</button>
      </form>
    </div>
  </div>
</template>

<script>
import axios from 'axios';
import { EventBus } from './eventBus';

export default {
  name: 'QrCode',
  data() {
    return {
      username: '',
      email: '',
      password: '',
      qrCode: '',
    };
  },
  mounted() {
    this.username = this.$route.query.username;
    this.email = this.$route.query.email;
    this.qrCode = EventBus.qrCode;
  },
  methods: {
    submit() {

        const userData = {
            totpKey: this.password,
        };

        console.log('2FA Logging in with:', this.email, this.password);

        axios.post('http://localhost:8081/2fa/qrcode/validate/' + this.username, userData)
            .then(response => {
            console.log(response.data);
                if (response.data === true) {
                    alert("success"); 
                } else {
                    alert("登录失败");
                }
            })
            .catch(error => {
                console.log("Error:", error);
            });
    },
  },
};
</script>

<style scoped>
body {
  font-family: 'Arial', sans-serif;
  background-color: #f7f9fc;
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  margin: 0;
}

.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
}

.login-card {
  background-color: #fff;
  padding: 2rem;
  border-radius: 8px;
  box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
  width: 350px;
  text-align: center;
}

.login-card h2 {
  margin-bottom: 1.5rem;
  color: #333;
}

.login-card input {
  width: 100%;
  padding: 0.8rem;
  margin: 0.5rem 0;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
}

.login-card button {
  width: 100%;
  padding: 0.8rem;
  background-color: #007bff;
  border: none;
  border-radius: 4px;
  color: white;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.login-card button:hover {
  background-color: #0056b3;
}

.toggle-form {
  margin-top: 1rem;
  color: #007bff;
  cursor: pointer;
  font-size: 14px;
  text-decoration: underline;
}

.toggle-form:hover {
  text-decoration: none;
}
</style>
