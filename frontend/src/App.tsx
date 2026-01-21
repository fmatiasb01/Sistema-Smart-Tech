// src/App.tsx
import { useState } from 'react';
import { CompanyManager } from './components/CompanyManager';
import { ClientManager } from './components/ClientManager';
import './App.css'; // Mantenemos los estilos básicos

// Definimos los tipos de vistas que podemos tener
type View = 'companies' | 'clients' | 'orders';

function App() {
  const [view, setView] = useState<View>('companies'); // Empezamos en 'companies'

  // Estilos simples para la navegación
  const navStyle = {
    padding: '10px',
    backgroundColor: '#f0f0f0',
    borderBottom: '1px solid #ccc'
  };
  const buttonStyle = {
    marginRight: '10px',
    padding: '5px 10px',
  };

  return (
    <div>
      {/* --- Barra de Navegación --- */}
      <nav style={navStyle}>
        <button style={buttonStyle} onClick={() => setView('companies')}>
          Empresas
        </button>
        <button style={buttonStyle} onClick={() => setView('clients')}>
          Clientes
        </button>
        <button style={buttonStyle} onClick={() => setView('orders')} disabled>
          Órdenes (Próximamente)
        </button>
      </nav>

      {/* --- Renderizado Condicional de la Vista --- */}
      <main>
        {view === 'companies' && <CompanyManager />}
        {view === 'clients' && <ClientManager />}
        {view === 'orders' && <p>Módulo de Órdenes en construcción...</p>}
      </main>
    </div>
  );
}

export default App;