<template>
  <div class="app-shell">
    <header class="topbar">
      <div class="brand" @click="go('/')">
        <div class="brand-mark"></div>
        <div>
          <div class="brand-name">Skill Exchange</div>
          <div class="brand-tag">学以授人，教以共学。</div>
        </div>
      </div>
      <nav class="nav">
        <button class="nav-link" :class="{ active: isActive('/') }" @click="go('/')">首页</button>
        <button class="nav-link" @click="goHowItWorks">如何运作</button>
        <button v-if="isAuthed" class="nav-link" :class="{ active: isActive('/skills') }" @click="go('/skills')">技能档案</button>
        <button v-if="isAuthed && isAdmin" class="nav-link" :class="{ active: isActive('/library') }" @click="go('/library')">技能库</button>
        <button v-if="isAuthed" class="nav-link" :class="{ active: isActive('/matches') }" @click="go('/matches')">匹配结果</button>
        <button v-if="isAuthed" class="nav-link" :class="{ active: isActive('/profile') }" @click="go('/profile')">个人资料</button>
      </nav>
      <div class="actions" v-if="!isAuthed">
        <el-button class="ghost" @click="go('/login')">登录</el-button>
        <el-button type="primary" class="solid" @click="go('/register')">立即开始</el-button>
      </div>
      <div class="actions" v-else>
        <div class="user-chip">
          <div class="avatar"></div>
          <span>{{ displayName }}</span>
        </div>
        <el-button class="ghost" @click="logout">退出</el-button>
      </div>
    </header>

    <main class="main">
      <router-view />
    </main>
  </div>
</template>

<script setup>
import { computed, onMounted, watch } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { useAuthStore } from './store/auth';
import { useUserStore } from './store/user';

const router = useRouter();
const route = useRoute();
const auth = useAuthStore();
const user = useUserStore();

const go = (path) => {
  router.push(path);
};

const goHowItWorks = () => {
  router.push({ path: '/', hash: '#how-it-works' });
};

const isActive = (path) => route.path === path;
const isAuthed = computed(() => Boolean(auth.token));
const isAdmin = computed(() => Boolean(user.profile?.isAdmin));
const displayName = computed(() => user.profile?.nickname || user.profile?.username || '成员');

const logout = () => {
  auth.clearToken();
  user.clear();
  router.push('/login');
};

const loadProfile = async () => {
  if (auth.token) {
    await user.loadProfile();
  }
};

watch(() => auth.token, loadProfile, { immediate: true });

onMounted(loadProfile);
</script>

<style>
:root {
  --bg: #f6f2eb;
  --surface: #ffffff;
  --ink: #1f2937;
  --muted: #6b7280;
  --primary: #ff6b3d;
  --primary-2: #ff9a62;
  --accent: #0ea5e9;
  --line: #e5e7eb;
  --shadow: 0 20px 60px rgba(15, 23, 42, 0.12);
  --radius-lg: 20px;
  --radius-md: 14px;
}

* {
  box-sizing: border-box;
}

body {
  margin: 0;
  font-family: "DM Sans", "Segoe UI", sans-serif;
  color: var(--ink);
  background: radial-gradient(circle at top left, #fff1e6 0%, #f6f2eb 45%, #edf3f8 100%);
}

.app-shell {
  min-height: 100vh;
}

.topbar {
  position: sticky;
  top: 0;
  z-index: 20;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 16px 48px;
  backdrop-filter: blur(10px);
  background: rgba(255, 255, 255, 0.7);
  border-bottom: 1px solid rgba(229, 231, 235, 0.6);
}

.brand {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
}

.brand-mark {
  width: 44px;
  height: 44px;
  border-radius: 14px;
  background: linear-gradient(135deg, var(--primary), var(--primary-2));
  box-shadow: 0 10px 30px rgba(255, 107, 61, 0.4);
}

.brand-name {
  font-family: "Space Grotesk", "Segoe UI", sans-serif;
  font-size: 18px;
  font-weight: 700;
}

.brand-tag {
  font-size: 12px;
  color: var(--muted);
}

.nav {
  display: flex;
  gap: 16px;
}

.nav-link {
  border: none;
  background: transparent;
  font-size: 14px;
  color: var(--muted);
  cursor: pointer;
  padding: 8px 10px;
  border-radius: 999px;
}

.nav-link.active,
.nav-link:hover {
  color: var(--ink);
  background: rgba(15, 23, 42, 0.08);
}

.actions {
  display: flex;
  gap: 10px;
  align-items: center;
}

.user-chip {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 6px 12px;
  border-radius: 999px;
  background: rgba(15, 23, 42, 0.08);
}

.avatar {
  width: 28px;
  height: 28px;
  border-radius: 50%;
  background: linear-gradient(135deg, #0ea5e9, #38bdf8);
}

.ghost {
  border-radius: 999px;
  border: 1px solid rgba(15, 23, 42, 0.15);
  color: var(--ink);
}

.solid {
  border-radius: 999px;
  background: linear-gradient(135deg, var(--primary), var(--primary-2));
  border: none;
}

.main {
  padding: 32px 48px 80px;
}

@media (max-width: 960px) {
  .topbar {
    flex-direction: column;
    gap: 12px;
    padding: 16px 20px;
    align-items: flex-start;
  }

  .nav {
    flex-wrap: wrap;
  }

  .main {
    padding: 24px 20px 60px;
  }
}
</style>