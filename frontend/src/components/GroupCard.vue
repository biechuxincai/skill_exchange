<template>
  <el-card class="card">
    <div class="header">
      <div>
        <div class="group-id">Group #{{ group.id }}</div>
        <div class="meta">Members: {{ group.memberCount }}</div>
      </div>
      <el-tag :type="group.status === 'ACTIVE' ? 'success' : 'warning'">{{ group.status }}</el-tag>
    </div>
    <div class="score">
      <span>Match score</span>
      <strong>{{ group.matchScore }}</strong>
    </div>
    <el-button type="primary" class="primary" @click="$emit('open', group.id)">View details</el-button>
  </el-card>
</template>

<script setup>
defineProps({
  group: { type: Object, required: true }
});
</script>

<style scoped>
.card {
  margin-bottom: 16px;
  border-radius: var(--radius-lg);
  border: 1px solid rgba(229, 231, 235, 0.7);
  box-shadow: 0 16px 36px rgba(15, 23, 42, 0.08);
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.group-id {
  font-weight: 700;
  font-size: 16px;
}

.meta {
  color: var(--muted);
  font-size: 12px;
}

.score {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px;
  border-radius: 12px;
  background: rgba(14, 165, 233, 0.08);
  margin-bottom: 12px;
}

.primary {
  border-radius: 999px;
}
</style>