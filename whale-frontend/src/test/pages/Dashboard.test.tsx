import { describe, it, expect } from 'vitest';
import { render, screen } from '@testing-library/react';
import { BrowserRouter } from 'react-router-dom';
import { Provider } from 'react-redux';
import { ConfigProvider } from 'antd';
import store from '../../store';
import Dashboard from '../../pages/Dashboard';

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

describe('Dashboard', () => {
  it('should render dashboard title', () => {
    renderWithProviders(<Dashboard />);
    expect(screen.getByText('Dashboard')).toBeInTheDocument();
  });

  it('should display four statistic cards', () => {
    renderWithProviders(<Dashboard />);
    expect(screen.getByText('Total Containers')).toBeInTheDocument();
    expect(screen.getByText('Pending Delivery')).toBeInTheDocument();
    expect(screen.getByText('Exceptions')).toBeInTheDocument();
    expect(screen.getByText('Delivered Today')).toBeInTheDocument();
  });

  it('should show initial value of 0 for all stats', () => {
    renderWithProviders(<Dashboard />);
    const zeros = screen.getAllByText('0');
    expect(zeros.length).toBe(4);
  });
});
