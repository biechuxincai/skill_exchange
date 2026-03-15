import { createRouter, createWebHistory } from 'vue-router';
import Home from '../views/Home.vue';
import Login from '../views/Login.vue';
import Register from '../views/Register.vue';
import SkillProfile from '../views/SkillProfile.vue';
import SkillLibrary from '../views/SkillLibrary.vue';
import MatchGroups from '../views/MatchGroups.vue';
import GroupDetail from '../views/GroupDetail.vue';
import Profile from '../views/Profile.vue';
import { useAuthStore } from '../store/auth';
import { useUserStore } from '../store/user';

const routes = [
  { path: '/', component: Home },
  { path: '/login', component: Login },
  { path: '/register', component: Register },
  { path: '/skills', component: SkillProfile, meta: { requiresAuth: true } },
  { path: '/library', component: SkillLibrary, meta: { requiresAuth: true, roles: ['ADMIN'] } },
  { path: '/matches', component: MatchGroups, meta: { requiresAuth: true } },
  { path: '/group/:id', component: GroupDetail, meta: { requiresAuth: true } },
  { path: '/profile', component: Profile, meta: { requiresAuth: true } }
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

router.beforeEach(async (to) => {
  const auth = useAuthStore();
  const user = useUserStore();
  if (to.meta.requiresAuth && !auth.token) {
    return '/login';
  }
  if (auth.token && !user.profile) {
    await user.loadProfile();
  }
  if (to.meta.roles && to.meta.roles.length) {
    const role = user.profile?.role || 'USER';
    if (!to.meta.roles.includes(role)) {
      return '/skills';
    }
  }
  return true;
});

export default router;