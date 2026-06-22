import { describe, it, expect } from 'vitest';
import store from '../../store';
import { setCredentials, logout, setUser } from '../../store/slices/authSlice';

describe('authSlice', () => {
  it('should have correct initial state', () => {
    const state = store.getState().auth;
    expect(state.token).toBeNull();
    expect(state.user).toBeNull();
    expect(state.isAuthenticated).toBe(false);
  });

  it('setCredentials should set token and mark authenticated', () => {
    store.dispatch(setCredentials({ token: 'test-jwt-token', user: null }));
    const state = store.getState().auth;

    expect(state.token).toBe('test-jwt-token');
    expect(state.isAuthenticated).toBe(true);
  });

  it('setUser should update user info', () => {
    store.dispatch(setUser({ username: 'admin', role: 'COORDINATOR' }));
    const state = store.getState().auth;

    expect(state.user?.username).toBe('admin');
    expect(state.user?.role).toBe('COORDINATOR');
  });

  it('logout should clear all auth state', () => {
    // First login
    store.dispatch(setCredentials({ token: 'some-token', user: { username: 'admin', role: 'COORDINATOR' } }));
    // Then logout
    store.dispatch(logout());
    const state = store.getState().auth;

    expect(state.token).toBeNull();
    expect(state.user).toBeNull();
    expect(state.isAuthenticated).toBe(false);
  });
});
