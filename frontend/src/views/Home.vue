<template>
  <section class="hero">
    <div class="hero-content">
      <div class="pill">新功能：每 10 分钟自动匹配</div>
      <h1>小组学习，互教互学，持续成长。</h1>
      <p>
        Skill Exchange 会将你匹配进 4-6 人的同伴学习小组。
        每个人教一项技能，同时学习另一项技能，共同推进目标。
      </p>
      <div class="hero-actions">
        <el-button type="primary" class="cta" @click="primaryCta">{{ primaryLabel }}</el-button>
        <el-button class="ghost" @click="secondaryCta">{{ secondaryLabel }}</el-button>
      </div>
      <div class="hero-stats">
        <div>
          <div class="stat-number">4-6</div>
          <div class="stat-label">每组成员</div>
        </div>
        <div>
          <div class="stat-number">10</div>
          <div class="stat-label">分钟匹配周期</div>
        </div>
        <div>
          <div class="stat-number">双向</div>
          <div class="stat-label">教与学并行</div>
        </div>
      </div>
    </div>
    <div class="hero-card">
      <div class="hero-card-header">
        <div>
          <h3>匹配快照</h3>
          <p>围绕技能目标形成平衡小组。</p>
        </div>
        <el-tag type="success">激活中</el-tag>
      </div>
      <div class="hero-card-body">
        <div class="skill-row">
          <span>教：Java</span>
          <span>学：Vue.js</span>
        </div>
        <div class="skill-row">
          <span>教：PostgreSQL</span>
          <span>学：Redis</span>
        </div>
        <div class="skill-row">
          <span>教：数据分析</span>
          <span>学：Spring Boot</span>
        </div>
      </div>
      <div class="hero-card-footer">
        <el-button type="primary" class="cta" @click="go('/matches')">查看匹配</el-button>
      </div>
    </div>
  </section>

  <section id="how-it-works" class="section">
    <div class="section-header">
      <h2>如何运作</h2>
      <p>清晰的流程，让每位成员都在教与学中成长。</p>
    </div>
    <div class="step-grid">
      <div class="step-card">
        <div class="step-number">01</div>
        <h3>创建技能档案</h3>
        <p>选择你能教授和想学习的技能，并标注熟练度。</p>
      </div>
      <div class="step-card">
        <div class="step-number">02</div>
        <h3>计算匹配得分</h3>
        <p>教授技能与他人学习需求匹配则加 10 分，双向计算。</p>
      </div>
      <div class="step-card">
        <div class="step-number">03</div>
        <h3>自动生成小组</h3>
        <p>4-6 人候选小组，按平均配对得分排序。</p>
      </div>
      <div class="step-card">
        <div class="step-number">04</div>
        <h3>确认并激活</h3>
        <p>至少 4 人确认后，小组进入 ACTIVE 状态开始学习。</p>
      </div>
    </div>
  </section>

  <section class="section split">
    <div class="split-content">
      <h2>为什么小组更容易坚持</h2>
      <ul class="list">
        <li>每位成员都有明确的教与学目标。</li>
        <li>小规模讨论更高效，反馈更及时。</li>
        <li>匹配结果持续刷新，找到最佳伙伴。</li>
      </ul>
      <el-button type="primary" class="cta" @click="primaryCta">{{ primaryLabel }}</el-button>
    </div>
    <div class="split-card">
      <h3>匹配规则</h3>
      <div class="rule">
        <strong>教 X / 学 X</strong>
        <span>+10 分</span>
      </div>
      <div class="rule">
        <strong>反向匹配</strong>
        <span>+10 分</span>
      </div>
      <div class="rule">
        <strong>小组得分</strong>
        <span>配对平均值</span>
      </div>
    </div>
  </section>

  <section class="cta-strip">
    <div>
      <h2>今天就开始你的技能交换</h2>
      <p>完善档案，匹配小组，确认加入。</p>
    </div>
    <el-button type="primary" class="cta" @click="primaryCta">{{ primaryLabel }}</el-button>
  </section>
</template>

<script setup>
import { computed } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from '../store/auth';

const router = useRouter();
const auth = useAuthStore();

const go = (path) => router.push(path);

const isAuthed = computed(() => Boolean(auth.token));
const primaryLabel = computed(() => (isAuthed.value ? '去匹配' : '创建账号'));
const secondaryLabel = computed(() => (isAuthed.value ? '完善技能档案' : '了解更多'));

const primaryCta = () => {
  if (isAuthed.value) {
    go('/matches');
  } else {
    go('/register');
  }
};

const secondaryCta = () => {
  if (isAuthed.value) {
    go('/skills');
  } else {
    go('/#how-it-works');
  }
};
</script>

<style scoped>
.hero {
  display: grid;
  grid-template-columns: minmax(0, 1.1fr) minmax(0, 0.9fr);
  gap: 32px;
  align-items: center;
  margin-top: 20px;
}

.hero-content h1 {
  font-family: "Space Grotesk", "Segoe UI", sans-serif;
  font-size: 48px;
  margin-bottom: 12px;
}

.hero-content p {
  font-size: 18px;
  color: var(--muted);
  line-height: 1.6;
}

.pill {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 6px 14px;
  border-radius: 999px;
  background: rgba(255, 107, 61, 0.12);
  color: #b45309;
  font-size: 12px;
  font-weight: 600;
  margin-bottom: 16px;
}

.hero-actions {
  display: flex;
  gap: 12px;
  margin: 24px 0;
}

.hero-stats {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 16px;
}

.stat-number {
  font-size: 20px;
  font-weight: 700;
}

.stat-label {
  font-size: 12px;
  color: var(--muted);
}

.hero-card {
  background: var(--surface);
  border-radius: var(--radius-lg);
  padding: 24px;
  box-shadow: var(--shadow);
  border: 1px solid rgba(229, 231, 235, 0.7);
}

.hero-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.hero-card-body {
  display: grid;
  gap: 10px;
  margin-bottom: 16px;
}

.skill-row {
  display: flex;
  justify-content: space-between;
  padding: 10px 12px;
  border-radius: 12px;
  background: #f8fafc;
}

.section {
  margin-top: 80px;
}

.section-header h2 {
  font-family: "Space Grotesk", "Segoe UI", sans-serif;
  font-size: 32px;
  margin-bottom: 8px;
}

.section-header p {
  color: var(--muted);
}

.step-grid {
  margin-top: 24px;
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 18px;
}

.step-card {
  background: var(--surface);
  border-radius: var(--radius-md);
  padding: 18px;
  border: 1px solid rgba(229, 231, 235, 0.7);
  box-shadow: 0 12px 30px rgba(15, 23, 42, 0.06);
}

.step-number {
  font-family: "Space Grotesk", "Segoe UI", sans-serif;
  font-size: 20px;
  font-weight: 700;
  color: var(--primary);
}

.split {
  display: grid;
  grid-template-columns: minmax(0, 1fr) minmax(0, 0.8fr);
  gap: 24px;
  align-items: center;
}

.list {
  list-style: none;
  padding: 0;
  margin: 16px 0 24px;
  display: grid;
  gap: 10px;
}

.list li {
  padding: 12px 14px;
  border-radius: 12px;
  background: rgba(14, 165, 233, 0.08);
}

.split-card {
  background: var(--surface);
  border-radius: var(--radius-lg);
  padding: 20px;
  border: 1px solid rgba(229, 231, 235, 0.7);
}

.rule {
  display: flex;
  justify-content: space-between;
  padding: 12px 0;
  border-bottom: 1px solid rgba(229, 231, 235, 0.6);
}

.rule:last-child {
  border-bottom: none;
}

.cta-strip {
  margin-top: 80px;
  background: linear-gradient(135deg, #0f172a, #1f2937);
  color: #fff;
  padding: 28px 32px;
  border-radius: var(--radius-lg);
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
}

.cta {
  border-radius: 999px;
}

.ghost {
  border-radius: 999px;
}

@media (max-width: 960px) {
  .hero {
    grid-template-columns: 1fr;
  }
  .hero-content h1 {
    font-size: 36px;
  }
  .split {
    grid-template-columns: 1fr;
  }
  .cta-strip {
    flex-direction: column;
    align-items: flex-start;
  }
}
</style>