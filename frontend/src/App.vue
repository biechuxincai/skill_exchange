<template>
  <div class="app-shell">
    <header class="topbar">
      <div class="brand" @click="go('/')">
        <div class="brand-mark"></div>
        <div>
          <div class="brand-name">Skill Exchange</div>
          <div class="brand-tag">Learn by teaching. Teach by learning.</div>
        </div>
      </div>
      <nav class="nav">
        <button class="nav-link" :class="{ active: isActive('/') }" @click="go('/')">Home</button>
        <button class="nav-link" @click="goHowItWorks">How it works</button>
        <button class="nav-link" :class="{ active: isActive('/skills') }" @click="go('/skills')">Skills</button>
        <button class="nav-link" :class="{ active: isActive('/matches') }" @click="go('/matches')">Matches</button>
      </nav>
      <div class="actions">
        <el-button class="ghost" @click="go('/login')">Login</el-button>
        <el-button type="primary" class="solid" @click="go('/register')">Get started</el-button>
      </div>
    </header>

    <main class="main">
      <router-view />
    </main>
  </div>
</template>

<script setup>
import { useRouter, useRoute } from 'vue-router';

const router = useRouter();
const route = useRoute();

const go = (path) => {
  router.push(path);
};

const goHowItWorks = () => {
  router.push({ path: '/', hash: '#how-it-works' });
};

const isActive = (path) => route.path === path;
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