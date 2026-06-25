import React from 'react';

const KpiCard = ({ title, value, unit, icon, color }) => {
    return (
        <div className="glass-card animate-fade">
            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1rem' }}>
                <span style={{ color: 'var(--text-dim)', fontSize: '0.9rem', fontWeight: 600, textTransform: 'uppercase' }}>{title}</span>
                <div style={{ color: color, background: `${color}20`, padding: '0.5rem', borderRadius: '12px' }}>
                    {icon}
                </div>
            </div>
            <div style={{ fontSize: '2rem', fontWeight: 700 }}>
                {unit === '$' && <span style={{ fontSize: '1.2rem', marginRight: '0.3rem' }}>$</span>}
                {value.toLocaleString()}
                {unit === '%' && <span style={{ fontSize: '1.2rem', marginLeft: '0.3rem' }}>%</span>}
            </div>
        </div>
    );
};

export default KpiCard;
