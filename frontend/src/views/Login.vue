<template>
  <div class="auth-shell">
    <el-card class="card">
      <div class="title">
        <h2>Welcome back</h2>
        <p>Log in to continue your skill exchange journey.</p>
      </div>
      <el-form :model="form" label-position="top">
        <el-form-item label="Username">
          <el-input v-model="form.username" placeholder="Enter your username" />
        </el-form-item>
        <el-form-item label="Password">
          <el-input v-model="form.password" type="password" placeholder="Enter your password" />
        </el-form-item>
        <el-button type="primary" class="primary" @click="submit">Login</el-button>
      </el-form>
      <div class="footer">
        <span>New here?</span>
        <el-link type="primary" @click="goRegister">Create an account</el-link>
      </div>
    </el-card>
    <div class="side-panel">
      <h3>What you get</h3>
      <ul>
        <li>Matched to 4-6 person learning circles</li>
        <li>Teach one skill and learn another</li>
        <li>Groups activate after 4 confirmations</li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue';
import api from '../api';
import { useAuthStore } from '../store/auth';
import { useRouter } from 'vue-router';

const router = useRouter();
const auth = useAuthStore();
const form = reactive({ username: '', password: '' });

const submit = async () => {
  const res = await api.post('/auth/login', form);
  if (res.data.success) {
    auth.setToken(res.data.data.token);
    router.push('/skills');
  }
};

const goRegister = () => router.push('/register');
</script>

<style scoped>
.auth-shell {
  display: grid;
  grid-template-columns: minmax(0, 1fr) minmax(0, 0.9fr);
  gap: 32px;
  align-items: center;
}

.card {
  max-width: 440px;
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow);
  border: 1px solid rgba(229, 231, 235, 0.7);
}

.title h2 {
  margin: 0 0 6px;
  font-family: "Space Grotesk", "Segoe UI", sans-serif;
}

.title p {
  margin: 0 0 16px;
  color: var(--muted);
}

.primary {
  width: 100%;
  border-radius: 999px;
  margin-top: 8px;
}

.footer {
  display: flex;
  gap: 8px;
  align-items: center;
  margin-top: 16px;
}

.side-panel {
  background: linear-gradient(135deg, #fff, #eef6ff);
  border-radius: var(--radius-lg);
  padding: 24px;
  border: 1px solid rgba(229, 231, 235, 0.7);
}

.side-panel ul {
  padding-left: 18px;
  color: var(--muted);
}

@media (max-width: 960px) {
  .auth-shell {
    grid-template-columns: 1fr;
  }
}
</style>