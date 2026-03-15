<template>
  <div class="auth-shell">
    <el-card class="card">
      <div class="title">
        <h2>Create your account</h2>
        <p>Join a group, teach one skill, and learn another.</p>
      </div>
      <el-form :model="form" label-position="top">
        <el-form-item label="Username">
          <el-input v-model="form.username" placeholder="Pick a username" />
        </el-form-item>
        <el-form-item label="Password">
          <el-input v-model="form.password" type="password" placeholder="Create a password" />
        </el-form-item>
        <el-form-item label="Nickname">
          <el-input v-model="form.nickname" placeholder="Public display name" />
        </el-form-item>
        <el-form-item label="Timezone">
          <el-input v-model="form.timezone" placeholder="UTC+0" />
        </el-form-item>
        <el-button type="primary" class="primary" @click="submit">Register</el-button>
      </el-form>
      <div class="footer">
        <span>Already have an account?</span>
        <el-link type="primary" @click="goLogin">Log in</el-link>
      </div>
    </el-card>
    <div class="side-panel">
      <h3>How matching works</h3>
      <ul>
        <li>Teach-skill to learn-skill overlap adds points.</li>
        <li>Groups are ranked by average pair score.</li>
        <li>Confirm to activate once 4 members join.</li>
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
const form = reactive({ username: '', password: '', nickname: '', timezone: '' });

const submit = async () => {
  const res = await api.post('/auth/register', form);
  if (res.data.success) {
    auth.setToken(res.data.data.token);
    router.push('/skills');
  }
};

const goLogin = () => router.push('/login');
</script>

<style scoped>
.auth-shell {
  display: grid;
  grid-template-columns: minmax(0, 1fr) minmax(0, 0.9fr);
  gap: 32px;
  align-items: center;
}

.card {
  max-width: 460px;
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
  background: linear-gradient(135deg, #fff, #f5f0ff);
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