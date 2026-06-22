import axios from 'axios';
import { message } from 'antd';
import type { AxiosResponse } from 'axios';

interface ApiResponse<T = unknown> {
  code: number;
  message: string;
  data: T;
}

const request = axios.create({
  baseURL: '/api',
  timeout: 15000,
});

request.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

request.interceptors.response.use(
  (response: AxiosResponse<ApiResponse>) => {
    const { code, message: msg, data } = response.data;
    if (code === 200) {
      // eslint-disable-next-line @typescript-eslint/no-explicit-any
      return data as any;
    }
    message.error(msg || 'Request failed');
    return Promise.reject(new Error(msg));
  },
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      window.location.href = '/login';
    } else {
      message.error(error.message || 'Network error');
    }
    return Promise.reject(error);
  }
);

export default request;
