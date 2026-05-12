import React, { useState, useEffect } from 'react';
import { fetchDashboardData } from '../services/api';
import KpiCard from './KpiCard';
import ReportTable from './ReportTable';
import { LayoutDashboard, TrendingUp, DollarSign, Activity } from 'lucide-react';

const Dashboard = () => {
    const [data, setData] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const loadData = async () => {
            const dashboardData = await fetchDashboardData();
            setData(dashboardData);
            setLoading(false);
        };
        loadData();
    }, []);

    if (loading) {
        return (
            <div className="container" style={{ display: 'flex', justifyContent: 'center', alignItems: 'center', height: '60vh' }}>
                <div style={{ textAlign: 'center' }}>
                    <div className="gradient-text" style={{ fontSize: '1.5rem', fontWeight: 600, marginBottom: '1rem' }}>Cargando Plataforma Inteligente...</div>
                    <div style={{ width: '200px', height: '4px', background: 'var(--glass-border)', borderRadius: '2px', overflow: 'hidden' }}>
                        <div style={{ width: '60%', height: '100%', background: 'var(--primary-glow)', boxShadow: '0 0 10px var(--primary-glow)' }}></div>
                    </div>
                </div>
            </div>
        );
    }

    return (
        <div className="container animate-fade">
            <header>
                <h1 className="gradient-text">Grupo Cordillera</h1>
                <p style={{ color: 'var(--text-dim)' }}>Panel de Monitoreo Estratégico en Tiempo Real</p>
                <div style={{ marginTop: '1rem', fontSize: '0.8rem', color: data.systemStatus === 'OPERATIONAL' ? 'var(--success)' : 'var(--danger)' }}>
                    <span style={{ marginRight: '0.5rem' }}>●</span>
                    Status: {data.systemStatus} | Last Sync: {new Date(data.lastUpdate).toLocaleTimeString()}
                </div>
            </header>

            <div className="kpi-grid">
                <KpiCard 
                    title="Ventas Totales" 
                    value={data.totalSales} 
                    unit="$" 
                    icon={<DollarSign size={24} />} 
                    color="#38bdf8"
                />
                <KpiCard 
                    title="Rentabilidad Promedio" 
                    value={data.averageProfitability} 
                    unit="%" 
                    icon={<TrendingUp size={24} />} 
                    color="#8b5cf6"
                />
                <KpiCard 
                    title="Tiendas Activas" 
                    value={data.stores.length} 
                    unit="" 
                    icon={<LayoutDashboard size={24} />} 
                    color="#22c55e"
                />
                <KpiCard 
                    title="Salud del Sistema" 
                    value={100} 
                    unit="%" 
                    icon={<Activity size={24} />} 
                    color="#f472b6"
                />
            </div>

            <ReportTable stores={data.stores} />
        </div>
    );
};

export default Dashboard;
