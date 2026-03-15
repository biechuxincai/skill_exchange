<template>
  <div class="page">
    <div class="page-header">
      <div>
        <h2>技能库管理</h2>
        <p>新增或批量导入技能，供全体用户选择。</p>
      </div>
      <el-tag v-if="!isAdmin" type="warning">仅管理员可操作</el-tag>
    </div>

    <div class="grid">
      <el-card class="card">
        <div class="section-title">新增单个技能</div>
        <el-form :model="single" label-position="top">
          <el-form-item label="技能名称">
            <el-input v-model="single.name" placeholder="如：TypeScript" :disabled="!isAdmin" />
          </el-form-item>
          <el-form-item label="分类">
            <el-input v-model="single.category" placeholder="前端" :disabled="!isAdmin" />
          </el-form-item>
          <el-button type="primary" class="primary" @click="create" :disabled="!isAdmin">新增</el-button>
        </el-form>
      </el-card>

      <el-card class="card">
        <div class="section-title">批量导入</div>
        <el-form :model="bulk" label-position="top">
          <el-form-item label="分类">
            <el-input v-model="bulk.category" placeholder="编程" :disabled="!isAdmin" />
          </el-form-item>
          <el-form-item label="技能名称（每行一个）">
            <el-input v-model="bulk.names" type="textarea" :rows="6" placeholder="Go\nPython\nKotlin" :disabled="!isAdmin" />
          </el-form-item>
          <el-button type="primary" class="primary" @click="importSkills" :disabled="!isAdmin">导入</el-button>
        </el-form>
      </el-card>
    </div>

    <el-card class="card list">
      <div class="section-title">当前技能库</div>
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
import { useUserStore } from '../store/user';

const user = useUserStore();
const skills = ref([]);
const search = ref('');
const single = ref({ name: '', category: '' });
const bulk = ref({ category: '', names: '' });

const isAdmin = computed(() => Boolean(user.profile?.role === 'ADMIN'));

const filteredSkills = computed(() => {
  const term = search.value.trim().toLowerCase();
  if (!term) return skills.value;
  return skills.value.filter((s) =>
    s.name.toLowerCase().includes(term) || (s.category || '').toLowerCase().includes(term)
  );
});

const load = async () => {
  await user.loadProfile();
  const res = await api.get('/skills/all');
  if (res.data.success) {
    skills.value = res.data.data;
  }
};

const create = async () => {
  if (!isAdmin.value) {
    notifyError(null, '无权限');
    return;
  }
  if (!single.value.name) return;
  try {
    const res = await api.post('/skills/admin/create', single.value);
    if (res.data.success) {
      notifySuccess(res, '创建成功');
      single.value = { name: '', category: '' };
      await load();
    } else {
      notifyError(res, '创建失败');
    }
  } catch (err) {
    notifyError(err?.response, '创建失败');
  }
};

const importSkills = async () => {
  if (!isAdmin.value) {
    notifyError(null, '无权限');
    return;
  }
  const names = bulk.value.names.split('\n').map((n) => n.trim()).filter(Boolean);
  if (!names.length) return;
  try {
    const res = await api.post('/skills/admin/import', { names, category: bulk.value.category });
    if (res.data.success) {
      notifySuccess(res, '导入成功');
      bulk.value = { category: '', names: '' };
      await load();
    } else {
      notifyError(res, '导入失败');
    }
  } catch (err) {
    notifyError(err?.response, '导入失败');
  }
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

.grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
  gap: 16px;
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

.list {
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
</style>