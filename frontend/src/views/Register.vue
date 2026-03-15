<template>
  <div class="auth-shell">
    <el-card class="card">
      <div class="title">
        <h2>创建账号</h2>
        <p>加入小组，教授一项技能，同时学习另一项技能。</p>
      </div>
      <el-form :model="form" label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="form.username" placeholder="填写用户名" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" placeholder="设置密码" />
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="form.nickname" placeholder="公开显示名称" />
        </el-form-item>
        <el-form-item label="时区">
          <el-input v-model="form.timezone" placeholder="UTC+0" />
        </el-form-item>
        <el-button type="primary" class="primary" @click="submit">注册</el-button>
      </el-form>
      <div class="footer">
        <span>已有账号？</span>
        <el-link type="primary" @click="goLogin">去登录</el-link>
      </div>
    </el-card>
    <div class="side-panel">
      <h3>匹配机制</h3>
      <ul>
        <li>教与学匹配即可加分</li>
        <li>小组按平均得分排序</li>
        <li>4 人确认立即激活</li>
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
const form = reactive({ username: '', password: '', nickname: '', timezone: '' });

const submit = async () => {
  try {
    const res = await api.post('/auth/register', form);
    if (res.data.success) {
      auth.setToken(res.data.data.token);
      await user.loadProfile();
      notifySuccess(res, '注册成功');
      router.push('/skills');
    } else {
      notifyError(res, '注册失败');
    }
  } catch (err) {
    notifyError(err?.response, '注册失败');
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