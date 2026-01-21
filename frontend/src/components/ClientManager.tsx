// src/components/ClientManager.tsx
import { useState, useEffect } from 'react';
import type { FormEvent } from 'react';
import type { ChangeEvent } from 'react'; // Necesitamos esto para el <select>
import type { Client, Company } from '../api'; // Importamos ambas interfaces
import { api } from '../api';

// El estado inicial del formulario de cliente
const initialFormState = {
  fullName: '',
  dni: '',
  phone: '',
  email: '',
  address: '',
  companyId: '' // Guardamos el ID como string para el <select>
};

export function ClientManager() {
  const [clients, setClients] = useState<Client[]>([]);
  const [companies, setCompanies] = useState<Company[]>([]);
  const [formData, setFormData] = useState(initialFormState);
  
  // --- ESTADOS DE CONTROL ---
  const [editingId, setEditingId] = useState<number | null>(null);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    fetchClients();
    fetchCompanies();
  }, []);

  const fetchClients = async () => {
    try {
      const response = await api.get('/clients');
      setClients(response.data);
    } catch (err) { setError('Error al cargar clientes'); }
  };

  const fetchCompanies = async () => {
    try {
      const response = await api.get('/companies');
      setCompanies(response.data);
    } catch (err) { setError('Error al cargar empresas'); }
  };

  const handleInputChange = (e: FormEvent<HTMLInputElement>) => {
    const { name, value } = e.currentTarget;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  const handleSelectChange = (e: ChangeEvent<HTMLSelectElement>) => {
    const { name, value } = e.currentTarget;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  // --- LÓGICA DE EDICIÓN ---
  const startEdit = (client: Client) => {
    setEditingId(client.id);
    setFormData({
      fullName: client.fullName,
      dni: client.dni || '',
      phone: client.phone || '',
      email: client.email || '',
      address: client.address || '',
      companyId: client.company ? client.company.id.toString() : '' // Cargamos el ID de la empresa
    });
    window.scrollTo(0, 0);
  };

  const cancelEdit = () => {
    setEditingId(null);
    setFormData(initialFormState);
    setError(null);
  };

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault();
    setError(null);

    const payload = {
      fullName: formData.fullName,
      dni: formData.dni,
      phone: formData.phone,
      email: formData.email,
      address: formData.address,
      company: formData.companyId ? { id: Number(formData.companyId) } : null
    };

    try {
      if (editingId) {
        await api.put(`/clients/${editingId}`, payload);
      } else {
        await api.post('/clients', payload);
      }
      fetchClients();
      cancelEdit();
    } catch (err: any) {
      setError(err.response?.status === 400 ? 'Error: El DNI ya existe o los datos son inválidos.' : 'Error al procesar la solicitud.');
    }
  };

  // --- LÓGICA DE ELIMINACIÓN ---
  const handleDelete = async (id: number) => {
    if (window.confirm("¿Está seguro de eliminar este cliente?")) {
      try {
        await api.delete(`/clients/${id}`);
        fetchClients();
      } catch (err) {
        alert("No se puede eliminar el cliente. Verifique si tiene órdenes de trabajo asociadas.");
      }
    }
  };

  return (
    <div style={{ padding: '20px' }}>
      <h1>Gestión de Clientes</h1>

      <form onSubmit={handleSubmit} style={{ backgroundColor: '#f0f4f8', padding: '15px', borderRadius: '8px', marginBottom: '20px' }}>
        <h3>{editingId ? 'Editar Cliente' : 'Nuevo Cliente'}</h3>
        <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '10px' }}>
          <input name="fullName" value={formData.fullName} onChange={handleInputChange} placeholder="Nombre Completo" required />
          <input name="dni" value={formData.dni} onChange={handleInputChange} placeholder="DNI" required />
          <input name="phone" value={formData.phone} onChange={handleInputChange} placeholder="Teléfono" />
          <input name="email" value={formData.email} onChange={handleInputChange} placeholder="Email" />
          <input name="address" value={formData.address} onChange={handleInputChange} placeholder="Dirección" style={{ gridColumn: 'span 2' }} />
          
          <select name="companyId" value={formData.companyId} onChange={handleSelectChange} style={{ gridColumn: 'span 2', padding: '8px' }}>
            <option value="">-- Cliente Particular (Sin Empresa) --</option>
            {companies.map(company => (
              <option key={company.id} value={company.id}>{company.name}</option>
            ))}
          </select>
        </div>

        <div style={{ marginTop: '15px' }}>
          <button type="submit" style={{ backgroundColor: editingId ? '#2196F3' : '#4CAF50', color: 'white', padding: '10px 20px', border: 'none', borderRadius: '4px', cursor: 'pointer' }}>
            {editingId ? 'Actualizar Cliente' : 'Crear Cliente'}
          </button>
          {editingId && (
            <button type="button" onClick={cancelEdit} style={{ marginLeft: '10px', padding: '10px' }}>Cancelar</button>
          )}
        </div>
        {error && <p style={{ color: 'red', fontWeight: 'bold' }}>{error}</p>}
      </form>

      <hr />

      <h2>Lista de Clientes</h2>
      <table border={1} style={{ width: '100%', borderCollapse: 'collapse', marginTop: '10px' }}>
        <thead>
          <tr style={{ backgroundColor: '#eee' }}>
            <th>Nombre</th><th>DNI</th><th>Empresa</th><th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {clients.map(client => (
            <tr key={client.id}>
              <td>{client.fullName}</td>
              <td>{client.dni}</td>
              <td>{client.company ? <strong>{client.company.name}</strong> : <span style={{color: '#666'}}>Particular</span>}</td>
              <td>
                <button onClick={() => startEdit(client)} style={{ marginRight: '5px' }}>Editar</button>
                <button onClick={() => handleDelete(client.id)} style={{ color: 'red' }}>Eliminar</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}