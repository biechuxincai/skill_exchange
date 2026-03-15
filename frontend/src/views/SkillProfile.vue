<template>
  <div class="page">
    <div class="page-header">
      <div>
        <h2>技能档案</h2>
        <p>选择你能教授和想学习的技能。</p>
      </div>
      <el-button type="primary" class="primary" @click="save">保存</el-button>
    </div>

    <el-card class="card">
      <div class="section-title">我的技能</div>
      <SkillSelector v-model="userSkills" :skills="skills" />
    </el-card>

    <el-card class="card library">
      <div class="section-title">技能库</div>
      <el-input v-model="search" placeholder="搜索技能" class="search" />
      <el-table :data="filteredSkills" class="table" v-if="filteredSkills.length">
        <el-table-column prop="name" label="技能" />
        <el-table-column prop="category" label="分类" />
      </el-table>
      <el-empty v-else description="暂无技能" />
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, ref, computed } from 'vue';
import api, { notifySuccess, notifyError } from '../api';
import SkillSelector from '../components/SkillSelector.vue';

const skills = ref([]);
const userSkills = ref([]);
const search = ref('');

const filteredSkills = computed(() => {
  const term = search.value.trim().toLowerCase();
  if (!term) return skills.value;
  return skills.value.filter((s) =>
    s.name.toLowerCase().includes(term) || (s.category || '').toLowerCase().includes(term)
  );
});

const load = async () => {
  const s = await api.get('/skills/all');
  if (s.data.success) {
    skills.value = s.data.data;
  }
  const u = await api.get('/skills/user');
  if (u.data.success) {
    userSkills.value = u.data.data;
  }
};

const save = async () => {
  try {
    const res = await api.post('/skills/user', { skills: userSkills.value });
    if (res.data.success) {
      notifySuccess(res, '保存成功');
    } else {
      notifyError(res, '保存失败');
    }
  } catch (err) {
    notifyError(err?.response, '保存失败');
  }
};

onMounted(load);
</script>

<style scoped>
.page {
  max-width: 920px;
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

.section-title {
  font-weight: 700;
  margin-bottom: 12px;
}

.card {
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow);
  border: 1px solid rgba(229, 231, 235, 0.7);
}

.library {
  padding-bottom: 6px;
}

.search {
  margin-bottom: 12px;
}

.table {
  border-radius: 12px;
  overflow: hidden;
}

.primary {
  border-radius: 999px;
}

@media (max-width: 960px) {
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
}
</style>