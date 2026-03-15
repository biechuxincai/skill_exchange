import { createRouter, createWebHistory } from 'vue-router';
import Home from '../views/Home.vue';
import Login from '../views/Login.vue';
import Register from '../views/Register.vue';
import SkillProfile from '../views/SkillProfile.vue';
import MatchGroups from '../views/MatchGroups.vue';
import GroupDetail from '../views/GroupDetail.vue';

const routes = [
  { path: '/', component: Home },
  { path: '/login', component: Login },
  { path: '/register', component: Register },
  { path: '/skills', component: SkillProfile },
  { path: '/matches', component: MatchGroups },
  { path: '/group/:id', component: GroupDetail }
];

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to) {
    if (to.hash) {
      return { el: to.hash, behavior: 'smooth' };
    }
    return { top: 0 };
  }
});

export default router;