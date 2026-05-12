import React from 'react';

const ReportTable = ({ stores }) => {
    return (
        <div className="glass-card animate-fade" style={{ gridColumn: '1 / -1' }}>
            <h3 style={{ marginBottom: '1.5rem', fontWeight: 600 }}>Consolidado de Tiendas Retail</h3>
            <div className="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Tienda</th>
                            <th>Ciudad</th>
                            <th>Categoría</th>
                            <th>Ventas Anuales</th>
                            <th>Estado</th>
                        </tr>
                    </thead>
                    <tbody>
                        {stores && stores.length > 0 ? (
                            stores.map((store, index) => (
                                <tr key={index}>
                                    <td>#{store.id}</td>
                                    <td style={{ fontWeight: 600 }}>{store.storeName}</td>
                                    <td>{store.city}</td>
                                    <td><span className="badge" style={{ background: 'rgba(139, 92, 246, 0.1)', color: 'var(--accent-color)' }}>{store.category}</span></td>
                                    <td style={{ fontWeight: 600 }}>${store.revenue.toLocaleString()}</td>
                                    <td>
                                        <span className={`badge ${store.status === 'ACTIVE' ? 'badge-success' : 'badge-warning'}`}>
                                            {store.status}
                                        </span>
                                    </td>
                                </tr>
                            ))
                        ) : (
                            <tr>
                                <td colSpan="6" style={{ textAlign: 'center', padding: '2rem', color: 'var(--text-dim)' }}>
                                    No se encontraron tiendas activas o el BFF no está disponible.
                                </td>
                            </tr>
                        )}
                    </tbody>
                </table>
            </div>
        </div>
    );
};

export default ReportTable;
