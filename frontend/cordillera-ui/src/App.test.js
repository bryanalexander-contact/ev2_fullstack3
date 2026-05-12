import { render, screen, waitFor } from '@testing-library/react';
import App from './App';
import * as api from './services/api';

// Mock del servicio de API
jest.mock('./services/api');

describe('Dashboard Component Tests', () => {
  
  test('should render Dashboard title and check if data is displayed', async () => {
    // Arrange: Simular respuesta exitosa del BFF
    const mockDashboardData = {
      stores: [
        { id: 1, storeName: 'Tienda Test', city: 'Santiago', category: 'Retail', revenue: 5000, status: 'ACTIVE' }
      ],
      totalSales: 5000,
      averageProfitability: 12.5,
      systemStatus: 'OPERATIONAL',
      lastUpdate: new Date().toISOString()
    };

    api.fetchDashboardData.mockResolvedValue(mockDashboardData);

    // Act
    render(<App />);

    // Assert: Verificar que el título principal se renderiza
    const titleElement = screen.getByText(/Grupo Cordillera/i);
    expect(titleElement).toBeInTheDocument();

    // Esperar a que los datos mockeados aparezcan en la pantalla
    await waitFor(() => {
      expect(screen.getByText(/5,000/)).toBeInTheDocument(); // Valor de ventas
      expect(screen.getByText(/Tienda Test/i)).toBeInTheDocument(); // Nombre de la tienda
    });

    expect(screen.getByText(/Status: OPERATIONAL/i)).toBeInTheDocument();
  });

  test('should show error state when API fails', async () => {
    // Arrange: Simular fallo de conexión
    api.fetchDashboardData.mockResolvedValue({
      stores: [],
      totalSales: 0,
      averageProfitability: 0,
      systemStatus: 'ERROR_CONNECTION',
      lastUpdate: new Date().toISOString()
    });

    // Act
    render(<App />);

    // Assert
    await waitFor(() => {
      expect(screen.getByText(/Status: ERROR_CONNECTION/i)).toBeInTheDocument();
    });
  });
});
