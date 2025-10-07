<template>
  <div class="login-container">
    <div class="login-card">
      <h2>{{ isLogin ? 'Login' : 'Register' }}</h2>
      <form @submit.prevent="submit">
        <input
          type="email"
          v-model="email"
          placeholder="Email"
          required
        />
        <input
          type="username"
          v-model="username"
          placeholder="Username"
          required
        />
        <input
          type="password"
          v-model="password"
          placeholder="Password"
          required
        />
        <div v-if="!isLogin">
          <input
            type="password"
            v-model="confirmPassword"
            placeholder="Confirm Password"
            required
          />
        </div>

        <button type="submit">{{ isLogin ? 'Login' : 'Register' }}</button>
      </form>
      <p @click="toggleForm" class="toggle-form">
        {{ isLogin ? 'Need an account? Register' : 'Already have an account? Login' }}
      </p>
    </div>
  </div>
</template>

<script>
import axios from 'axios';
import { EventBus } from './eventBus';

export default {
  name: 'TwoFALogin',
  data() {
    return {
      isLogin: true,
      email: '',
      username: '',
      password: '',
      confirmPassword: '',
      qrCode: '',
    };
  },
  methods: {
    toggleForm() {
      this.isLogin = !this.isLogin;
    },
    submit() {
      if (this.isLogin) {

        const userData = {
          username: this.username,
          password: this.password
        };

        console.log('Logging in with:', this.email, this.password);
        // 处理登录逻辑

        axios.post('http://localhost:8081/2fa/validate', userData)
          .then(response => {
            console.log(response.data);
            if (response.data === true) {
              axios.get(`http://localhost:8081/2fa/qrcode/get/${this.username}`) // 使用 this.username 获取用户名
                .then(response => {
                  this.qrCode = `data:image/png;base64,${response.data}`; // 设置 QR Code 图片源
                  EventBus.qrCode = this.qrCode;
                  this.$router.push({path: '/qrcode', 
                    query: { username: this.username, email: this.email} // 通过查询参数传递
                  });
                })
                .catch(error => {
                  console.error("Error:", error);
                });              
            } else {
              alert("登录失败");
            }
          })
          .catch(error => {
            console.log("Error:", error);
          });

      } else {
        console.log('Registering with:', this.email, this.username, this.password, this.confirmPassword);
        const userData = {
          username: this.username,
          email: this.email,
          password: this.password
        };

        axios.post('http://localhost:8081/2fa/users', userData)
          .then(response => {
            console.log(response.data); // 查看返回的数据
            alert("success");
          })
          .catch(error => {
            console.log("Error:", error); // 打印错误信息
            alert("failure");
          });

      }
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
