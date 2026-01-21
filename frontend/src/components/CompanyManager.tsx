// src/components/CompanyManager.tsx
import { useState, useEffect } from 'react';
import type { FormEvent } from 'react';
import type { Company } from '../api'; // Importamos la interface
import { api } from '../api';         // Importamos la api

export function CompanyManager() {
  const [companies, setCompanies] = useState<Company[]>([]);
  const [formData, setFormData] = useState({ name: '', cuit: '', address: '', phone: '', email: '' });
  const [editingId, setEditingId] = useState<number | null>(null); // Si no es null, estamos editando
  const [error, setError] = useState<string | null>(null);

  useEffect(() => { fetchCompanies(); }, []);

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

  // --- FUNCIÓN PARA CARGAR DATOS EN EL FORMULARIO ---
  const startEdit = (company: Company) => {
    setEditingId(company.id);
    setFormData({
      name: company.name,
      cuit: company.cuit || '',
      address: company.address || '',
      phone: company.phone || '',
      email: company.email || ''
    });
    window.scrollTo(0, 0); // Subir al formulario
  };

  const cancelEdit = () => {
    setEditingId(null);
    setFormData({ name: '', cuit: '', address: '', phone: '', email: '' });
  };

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault();
    setError(null);
    try {
      if (editingId) {
        // MODO EDICIÓN (PUT)
        await api.put(`/companies/${editingId}`, formData);
      } else {
        // MODO CREACIÓN (POST)
        await api.post('/companies', formData);
      }
      fetchCompanies(); // Recargar lista
      cancelEdit();     // Limpiar form
    } catch (err) { setError('Error al procesar la solicitud'); }
  };

  // --- FUNCIÓN ELIMINAR (Con confirmación simple por ahora) ---
  const handleDelete = async (id: number) => {
    if (window.confirm("¿Está seguro de eliminar esta empresa? Durante el desarrollo, esto es un borrado físico.")) {
      try {
        await api.delete(`/companies/${id}`);
        fetchCompanies();
      } catch (err) {
        alert("No se puede eliminar: Verifique si la empresa tiene clientes asociados.");
      }
    }
  };

  return (
    <div style={{ padding: '20px' }}>
      <h1>Gestión de Empresas</h1>
      
      <form onSubmit={handleSubmit} style={{ backgroundColor: '#f9f9f9', padding: '15px', borderRadius: '8px' }}>
        <h3>{editingId ? 'Editar Empresa' : 'Crear Nueva Empresa'}</h3>
        <div style={{ display: 'grid', gap: '10px' }}>
          <input name="name" value={formData.name} onChange={handleInputChange} placeholder="Nombre" required />
          <input name="cuit" value={formData.cuit} onChange={handleInputChange} placeholder="CUIT" />
          <input name="address" value={formData.address} onChange={handleInputChange} placeholder="Dirección" />
          
          <div>
            <button type="submit" style={{ backgroundColor: editingId ? '#2196F3' : '#4CAF50', color: 'white' }}>
              {editingId ? 'Guardar Cambios' : 'Crear Empresa'}
            </button>
            {editingId && (
              <button type="button" onClick={cancelEdit} style={{ marginLeft: '10px' }}>Cancelar</button>
            )}
          </div>
        </div>
        {error && <p style={{ color: 'red' }}>{error}</p>}
      </form>

      <hr />

      <h2>Lista de Empresas</h2>
      <table border={1} style={{ width: '100%', borderCollapse: 'collapse' }}>
        <thead>
          <tr style={{ backgroundColor: '#eee' }}>
            <th>ID</th><th>Nombre</th><th>CUIT</th><th>Acciones</th>
          </tr>
        </thead>
        <tbody>
          {companies.map(company => (
            <tr key={company.id}>
              <td>{company.id}</td>
              <td>{company.name}</td>
              <td>{company.cuit}</td>
              <td>
                <button onClick={() => startEdit(company)} style={{ marginRight: '5px' }}>Editar</button>
                <button onClick={() => handleDelete(company.id)} style={{ color: 'red' }}>Eliminar</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}