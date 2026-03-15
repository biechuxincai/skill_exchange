<template>
  <div class="auth-shell">
    <el-card class="card">
      <div class="title">
        <h2>欢迎回来</h2>
        <p>登录后继续你的技能交换旅程。</p>
      </div>
      <el-form :model="form" label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="输入用户名" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" placeholder="输入密码" />
        </el-form-item>
        <el-button type="primary" class="primary" @click="submit">登录</el-button>
      </el-form>
      <div class="footer">
        <span>还没有账号？</span>
        <el-link type="primary" @click="goRegister">立即注册</el-link>
      </div>
    </el-card>
    <div class="side-panel">
      <h3>你将获得</h3>
      <ul>
        <li>4-6 人同伴学习小组</li>
        <li>一教一学，双向成长</li>
        <li>4 人确认即激活</li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue';
import api, { notifySuccess, notifyError } from '../api';
import { useAuthStore } from '../store/auth';
import { useUserStore } from '../store/user';
import { useRouter } from 'vue-router';

const router = useRouter();
const auth = useAuthStore();
const user = useUserStore();
const form = reactive({ username: '', password: '' });

const submit = async () => {
  try {
    const res = await api.post('/auth/login', form);
    if (res.data.success) {
      auth.setToken(res.data.data.token);
      await user.loadProfile();
      notifySuccess(res, '登录成功');
      router.push('/skills');
    } else {
      notifyError(res, '登录失败');
    }
  } catch (err) {
    notifyError(err?.response, '登录失败');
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