<template>
  <div class="page">
    <div class="page-header">
      <div>
        <h2>Skill profile</h2>
        <p>Declare what you can teach and what you want to learn.</p>
      </div>
      <el-button type="primary" class="primary" @click="save">Save profile</el-button>
    </div>
    <el-card class="card">
      <SkillSelector v-model="userSkills" :skills="skills" />
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import api from '../api';
import SkillSelector from '../components/SkillSelector.vue';

const skills = ref([]);
const userSkills = ref([]);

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
  await api.post('/skills/user', { skills: userSkills.value });
};

onMounted(load);
</script>

<style scoped>
.page {
  max-width: 920px;
  margin: 20px auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.page-header h2 {
  margin: 0;
  font-family: "Space Grotesk", "Segoe UI", sans-serif;
}

.page-header p {
  margin: 6px 0 0;
  color: var(--muted);
}

.card {
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow);
  border: 1px solid rgba(229, 231, 235, 0.7);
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