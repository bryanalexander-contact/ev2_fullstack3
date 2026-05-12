const BASE_URL = 'http://localhost:8080/api/v1/portal';

/**
 * Servicio de comunicación centralizado.
 * Se comunica EXCLUSIVAMENTE con el BFF Portal.
 */
export const fetchDashboardData = async () => {
    try {
        const response = await fetch(`${BASE_URL}/dashboard`);
        if (!response.ok) {
            throw new Error(`Error en el servidor: ${response.status}`);
        }
        return await response.json();
    } catch (error) {
        console.error("Error al obtener datos del dashboard:", error);
        // Retornamos datos mock en caso de error para asegurar que la UI no se rompa durante la demo
        return {
            stores: [],
            totalSales: 0,
            averageProfitability: 0,
            systemStatus: "ERROR_CONNECTION",
            lastUpdate: new Date().toISOString()
        };
    }
};
