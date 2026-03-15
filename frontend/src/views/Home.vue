<template>
  <section class="hero">
    <div class="hero-content">
      <div class="pill">New: auto matching every 10 minutes</div>
      <h1>Small groups. Real skills. Shared momentum.</h1>
      <p>
        Skill Exchange matches you into 4-6 person peer learning groups. You teach one skill,
        learn another, and keep each other accountable with a clear weekly rhythm.
      </p>
      <div class="hero-actions">
        <el-button type="primary" class="cta" @click="go('/register')">Start learning</el-button>
        <el-button class="ghost" @click="go('/skills')">Build your skill profile</el-button>
      </div>
      <div class="hero-stats">
        <div>
          <div class="stat-number">4-6</div>
          <div class="stat-label">Members per group</div>
        </div>
        <div>
          <div class="stat-number">10</div>
          <div class="stat-label">Minute matching cycle</div>
        </div>
        <div>
          <div class="stat-number">2-way</div>
          <div class="stat-label">Teach and learn</div>
        </div>
      </div>
    </div>
    <div class="hero-card">
      <div class="hero-card-header">
        <div>
          <h3>Match snapshot</h3>
          <p>Balanced groups with shared skill goals.</p>
        </div>
        <el-tag type="success">ACTIVE</el-tag>
      </div>
      <div class="hero-card-body">
        <div class="skill-row">
          <span>Teach: Java</span>
          <span>Learn: Vue.js</span>
        </div>
        <div class="skill-row">
          <span>Teach: PostgreSQL</span>
          <span>Learn: Redis</span>
        </div>
        <div class="skill-row">
          <span>Teach: Data Analysis</span>
          <span>Learn: Spring Boot</span>
        </div>
      </div>
      <div class="hero-card-footer">
        <el-button type="primary" class="cta" @click="go('/matches')">View matches</el-button>
      </div>
    </div>
  </section>

  <section id="how-it-works" class="section">
    <div class="section-header">
      <h2>How it works</h2>
      <p>Simple steps that keep every member both a teacher and a learner.</p>
    </div>
    <div class="step-grid">
      <div class="step-card">
        <div class="step-number">01</div>
        <h3>Create your skill profile</h3>
        <p>Declare what you can teach and what you want to learn, with a level 1-5.</p>
      </div>
      <div class="step-card">
        <div class="step-number">02</div>
        <h3>We compute match scores</h3>
        <p>Every teach-to-learn overlap adds 10 points, both directions, for balanced pairs.</p>
      </div>
      <div class="step-card">
        <div class="step-number">03</div>
        <h3>Groups are assembled</h3>
        <p>Candidate groups of 4-6 are created and ranked by average pair score.</p>
      </div>
      <div class="step-card">
        <div class="step-number">04</div>
        <h3>Confirm and activate</h3>
        <p>Once 4 members confirm, the group becomes ACTIVE and ready to start.</p>
      </div>
    </div>
  </section>

  <section class="section split">
    <div class="split-content">
      <h2>Why teams stick</h2>
      <ul class="list">
        <li>Every member teaches one skill and learns another.</li>
        <li>Groups are small, so every session stays focused.</li>
        <li>Matching refreshes every 10 minutes for new options.</li>
      </ul>
      <el-button type="primary" class="cta" @click="go('/register')">Join a group</el-button>
    </div>
    <div class="split-card">
      <h3>Matching rules</h3>
      <div class="rule">
        <strong>Teach X, Learn X</strong>
        <span>+10 points</span>
      </div>
      <div class="rule">
        <strong>Reverse match</strong>
        <span>+10 points</span>
      </div>
      <div class="rule">
        <strong>Group score</strong>
        <span>Average of pair scores</span>
      </div>
    </div>
  </section>

  <section class="cta-strip">
    <div>
      <h2>Start your first exchange today</h2>
      <p>Build your profile, get matched, and confirm your group.</p>
    </div>
    <el-button type="primary" class="cta" @click="go('/register')">Create account</el-button>
  </section>
</template>

<script setup>
import { useRouter } from 'vue-router';

const router = useRouter();
const go = (path) => router.push(path);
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