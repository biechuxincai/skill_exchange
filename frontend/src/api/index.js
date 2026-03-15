import axios from 'axios';
import { useAuthStore } from '../store/auth';
import { ElMessage } from 'element-plus';

const api = axios.create({
  baseURL: 'http://localhost:8080/api'
});

api.interceptors.request.use((config) => {
  const auth = useAuthStore();
  if (auth.token) {
    config.headers.Authorization = `Bearer ${auth.token}`;
  }
  return config;
});

api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && error.response.status === 401) {
      const auth = useAuthStore();
      auth.clearToken();
      if (window.location.pathname !== '/login') {
        window.location.href = '/login';
      }
    }
    return Promise.reject(error);
  }
);

export const notifySuccess = (res, fallback) => {
  const msg = res?.data?.message || fallback;
  if (msg) {
    ElMessage.success(msg);
  }
};

export const notifyError = (res, fallback) => {
  const msg = res?.data?.message || fallback;
  if (msg) {
    ElMessage.error(msg);
  }
};

export default api;