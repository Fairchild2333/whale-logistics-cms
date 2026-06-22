import { describe, it, expect } from 'vitest';
import { render, screen } from '@testing-library/react';
import { BrowserRouter } from 'react-router-dom';
import { Provider } from 'react-redux';
import { ConfigProvider } from 'antd';
import store from '../../store';
import ContainerList from '../../pages/ContainerList';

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

describe('ContainerList', () => {
  it('should render page title', () => {
    renderWithProviders(<ContainerList />);
    expect(screen.getByText('Containers')).toBeInTheDocument();
  });

  it('should render search input', () => {
    renderWithProviders(<ContainerList />);
    expect(screen.getByPlaceholderText('Search container no.')).toBeInTheDocument();
  });

  it('should render import button', () => {
    renderWithProviders(<ContainerList />);
    expect(screen.getByText('Import Report')).toBeInTheDocument();
  });

  it('should render empty table', () => {
    renderWithProviders(<ContainerList />);
    expect(screen.getByText('No data', { selector: '.ant-empty-description' })).toBeInTheDocument();
  });
});
