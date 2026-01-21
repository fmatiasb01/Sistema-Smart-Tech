// src/api.ts
import axios from 'axios';

// Definimos la "forma" (interface) de nuestros modelos de datos
// para poder reusarlos en toda la app.
export interface Company {
  id: number;
  name: string;
  cuit: string;
  address: string;
  phone: string;
  email: string;
}

export interface Client {
  id: number;
  fullName: string;
  dni: string;
  phone: string;
  email: string;
  address: string;
  company: Company | null; // Un cliente puede tener una empresa o ser nulo
}

// Creamos y exportamos la instancia de Axios
export const api = axios.create({
  baseURL: 'http://localhost:8080/api'
});