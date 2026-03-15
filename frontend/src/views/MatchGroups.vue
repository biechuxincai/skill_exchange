<template>
  <div class="page">
    <div class="page-header">
      <div>
        <h2>Recommended groups</h2>
        <p>Based on your teach and learn skills.</p>
      </div>
      <el-button class="ghost" @click="load">Refresh</el-button>
    </div>
    <GroupCard v-for="g in groups" :key="g.id" :group="g" @open="open" />
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import api from '../api';
import GroupCard from '../components/GroupCard.vue';
import { useRouter } from 'vue-router';

const router = useRouter();
const groups = ref([]);

const load = async () => {
  const res = await api.get('/match/groups');
  if (res.data.success) {
    groups.value = res.data.data;
  }
};

const open = (id) => {
  router.push(`/group/${id}`);
};

onMounted(load);
</script>

<style scoped>
.page {
  max-width: 860px;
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