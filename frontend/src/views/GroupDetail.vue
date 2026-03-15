<template>
  <div class="page" v-if="group">
    <div class="page-header">
      <div>
        <h2>小组 #{{ group.id }}</h2>
        <p>状态：<strong>{{ group.status }}</strong></p>
      </div>
      <div class="actions">
        <el-button type="primary" class="primary" @click="join">加入</el-button>
        <el-button type="success" class="primary" @click="confirm">确认</el-button>
      </div>
    </div>

    <el-card class="card">
      <div class="summary">
        <div>
          <div class="label">匹配得分</div>
          <div class="value">{{ group.matchScore }}</div>
        </div>
        <div>
          <div class="label">成员数</div>
          <div class="value">{{ group.members.length }}</div>
        </div>
      </div>
      <el-table :data="group.members" class="table">
        <el-table-column prop="userId" label="用户ID" />
        <el-table-column prop="status" label="状态" />
        <el-table-column prop="role" label="角色" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';
import api, { notifySuccess, notifyError } from '../api';
import { useRoute } from 'vue-router';

const route = useRoute();
const group = ref(null);

const load = async () => {
  const res = await api.get(`/group/detail/${route.params.id}`);
  if (res.data.success) {
    group.value = res.data.data;
  }
};

const join = async () => {
  try {
    const res = await api.post('/group/join', { groupId: Number(route.params.id) });
    if (res.data.success) {
      notifySuccess(res, '加入成功');
      await load();
    } else {
      notifyError(res, '加入失败');
    }
  } catch (err) {
    notifyError(err?.response, '加入失败');
  }
};

const confirm = async () => {
  try {
    const res = await api.post('/group/confirm', { groupId: Number(route.params.id) });
    if (res.data.success) {
      notifySuccess(res, '确认成功');
      await load();
    } else {
      notifyError(res, '确认失败');
    }
  } catch (err) {
    notifyError(err?.response, '确认失败');
  }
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

.card {
  border-radius: var(--radius-lg);
  box-shadow: var(--shadow);
  border: 1px solid rgba(229, 231, 235, 0.7);
}

.summary {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 12px;
  margin-bottom: 16px;
}

.label {
  color: var(--muted);
  font-size: 12px;
}

.value {
  font-size: 20px;
  font-weight: 700;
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