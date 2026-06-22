import { describe, it, expect } from 'vitest';
import { render, screen } from '@testing-library/react';
import { BrowserRouter } from 'react-router-dom';
import { Provider } from 'react-redux';
import { ConfigProvider } from 'antd';
import store from '../store';
import App from '../App';

const renderWithProviders = (ui: React.ReactElement) => {
  return render(
    <Provider store={store}>
      <BrowserRouter>
        <ConfigProvider>
          {ui}
        </ConfigProvider>
      </BrowserRouter>
    </Provider>
  );
};

describe('App', () => {
  it('should render without crashing', () => {
    renderWithProviders(<App />);
  });

  it('should redirect to /dashboard by default', async () => {
    renderWithProviders(<App />);
    // After redirect, Dashboard should be rendered
    expect(await screen.findByRole('heading', { name: 'Dashboard' })).toBeInTheDocument();
  });
});
