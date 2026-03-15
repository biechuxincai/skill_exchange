<template>
  <div class="page" v-if="profile">
    <div class="page-header">
      <div>
        <h2>个人资料</h2>
        <p>管理账号信息并查看状态。</p>
      </div>
      <el-button class="ghost" @click="refresh">刷新</el-button>
    </div>

    <el-card class="card">
      <div class="profile-header">
        <div class="avatar"></div>
        <div>
          <div class="name">{{ profile.nickname || profile.username }}</div>
          <div class="meta">@{{ profile.username }} · {{ profile.timezone || 'UTC' }}</div>
          <el-tag size="small" class="role">{{ profile.role || 'USER' }}</el-tag>
        </div>
      </div>
      <div class="grid">
        <div class="stat">
          <div class="label">加入时间</div>
          <div class="value">{{ formatDate(profile.createdAt) }}</div>
        </div>
        <div class="stat">
          <div class="label">小组数量</div>
          <div class="value">{{ groupCount }}</div>
        </div>
        <div class="stat">
          <div class="label">技能数量</div>
          <div class="value">{{ skillCount }}</div>
        </div>
      </div>
    </el-card>

    <div class="grid">
      <el-card class="card">
        <div class="section-title">我的技能</div>
        <el-table :data="skills" class="table" v-if="skills.length">
          <el-table-column prop="skillId" label="技能ID" />
          <el-table-column prop="type" label="类型" />
          <el-table-column prop="level" label="等级" />
        </el-table>
        <el-empty v-else description="暂无技能" />
      </el-card>

      <el-card class="card">
        <div class="section-title">我的小组</div>
        <el-table :data="groups" class="table" v-if="groups.length">
          <el-table-column prop="id" label="小组" />
          <el-table-column prop="status" label="状态" />
          <el-table-column prop="matchScore" label="得分" />
        </el-table>
        <el-empty v-else description="暂无小组" />
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue';
import api from '../api';
import { useUserStore } from '../store/user';

const user = useUserStore();
const profile = computed(() => user.profile);
const skills = ref([]);
const groups = ref([]);

const load = async () => {
  await user.loadProfile();
  const s = await api.get('/skills/user');
  if (s.data.success) {
    skills.value = s.data.data;
  }
  const g = await api.get('/match/groups');
  if (g.data.success) {
    groups.value = g.data.data;
  }
};

const refresh = () => load();

const groupCount = computed(() => groups.value.length);
const skillCount = computed(() => skills.value.length);

const formatDate = (dateStr) => {
  if (!dateStr) return '-';
  const d = new Date(dateStr);
  return d.toLocaleDateString();
};

onMounted(load);
</script>

<style scoped>
.page {
  max-width: 980px;
  margin: 20px auto;
  display: grid;
  gap: 20px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.page-header h2 {
  margin: 0;
  font-family: "Space Grotesk", "Segoe UI", sans-serif;
}

.page-header p {
  margin: 6px 0 0;
  color: var(--muted);
}

.profile-header {
  display: flex;
  gap: 16px;
  align-items: center;
  margin-bottom: 16px;
}

.avatar {
  width: 64px;
  height: 64px;
  border-radius: 24px;
  background: linear-gradient(135deg, #0ea5e9, #38bdf8);
}

.name {
  font-weight: 700;
  font-size: 20px;
}

.meta {
  color: var(--muted);
}

.role {
  margin-top: 6px;
}

.grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 16px;
}

.stat {
  background: rgba(14, 165, 233, 0.08);
  border-radius: 14px;
  padding: 12px;
}

.label {
  color: var(--muted);
  font-size: 12px;
}

.value {
  font-size: 18px;
  font-weight: 700;
}

.section-title {
  font-weight: 700;
  margin-bottom: 12px;
}

.card {
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow);
  border: 1px solid rgba(229, 231, 235, 0.7);
}

.table {
  border-radius: 12px;
  overflow: hidden;
}

.ghost {
  border-radius: 999px;
  border: 1px solid rgba(15, 23, 42, 0.15);
}

@media (max-width: 960px) {
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
}
</style>