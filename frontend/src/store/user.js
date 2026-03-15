import { defineStore } from 'pinia';
import api from '../api';
import { useAuthStore } from './auth';

export const useUserStore = defineStore('user', {
  state: () => ({
    profile: null
  }),
  actions: {
    async loadProfile() {
      const auth = useAuthStore();
      if (!auth.token) {
        this.profile = null;
        return;
      }
      const res = await api.get('/user/profile');
      if (res.data.success) {
        this.profile = res.data.data;
      }
    },
    clear() {
      this.profile = null;
    }
  }
});