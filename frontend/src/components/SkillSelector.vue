<template>
  <div>
    <el-table :data="localSkills" style="width: 100%" class="table">
      <el-table-column label="Skill">
        <template #default="scope">
          <el-select v-model="scope.row.skillId" placeholder="Select">
            <el-option v-for="s in skills" :key="s.id" :label="s.name" :value="s.id" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="Type">
        <template #default="scope">
          <el-select v-model="scope.row.type" placeholder="Type">
            <el-option label="teach" value="teach" />
            <el-option label="learn" value="learn" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="Level">
        <template #default="scope">
          <el-select v-model="scope.row.level" placeholder="Level">
            <el-option v-for="n in [1,2,3,4,5]" :key="n" :label="n" :value="n" />
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="Actions" width="120">
        <template #default="scope">
          <el-button type="danger" size="small" @click="remove(scope.$index)">Remove</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-button class="mt" type="primary" @click="addRow">Add skill</el-button>
  </div>
</template>

<script setup>
import { computed } from 'vue';

const props = defineProps({
  skills: { type: Array, required: true },
  modelValue: { type: Array, required: true }
});

const emit = defineEmits(['update:modelValue']);

const localSkills = computed({
  get: () => props.modelValue,
  set: (val) => emit('update:modelValue', val)
});

const addRow = () => {
  localSkills.value.push({ skillId: null, type: 'teach', level: 3 });
};

const remove = (idx) => {
  localSkills.value.splice(idx, 1);
};
</script>

<style scoped>
.table {
  border-radius: 12px;
  overflow: hidden;
}

.mt { margin-top: 12px; }
</style>