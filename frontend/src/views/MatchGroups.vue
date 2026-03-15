<template>
  <div class="page">
    <div class="page-header">
      <div>
        <h2>匹配结果</h2>
        <p>基于你的教与学技能推荐小组。</p>
      </div>
      <div class="actions">
        <el-button class="ghost" @click="load">刷新</el-button>
        <el-button type="primary" class="primary" @click="rematch">重新匹配</el-button>
      </div>
    </div>
    <GroupCard v-for="g in groups" :key="g.id" :group="g" @open="open" />
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import api, { notifySuccess, notifyError } from '../api';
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

const rematch = async () => {
  try {
    const res = await api.post('/match/refresh');
    if (res.data.success) {
      notifySuccess(res, '重新匹配完成');
      await load();
    } else {
      notifyError(res, '重新匹配失败');
    }
  } catch (err) {
    notifyError(err?.response, '重新匹配失败');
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

.actions {
  display: flex;
  gap: 10px;
}

.ghost {
  border-radius: 999px;
  border: 1px solid rgba(15, 23, 42, 0.15);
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