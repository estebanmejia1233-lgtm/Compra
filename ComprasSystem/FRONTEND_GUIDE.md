# Guía de Desarrollo Frontend - Sistema de Compras

## 📦 Stack Recomendado

```
React 18 + TypeScript + Tailwind CSS + Axios
```

## 🚀 Configuración Inicial

### 1. Crear proyecto React con Vite

```bash
npm create vite@latest compras-frontend -- --template react-ts
cd compras-frontend
npm install
```

### 2. Instalar dependencias necesarias

```bash
npm install axios tailwindcss postcss autoprefixer react-router-dom
npm install -D tailwindcss postcss autoprefixer
npx tailwindcss init -p
```

### 3. Configurar Tailwind CSS

**tailwind.config.js**
```javascript
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {},
  },
  plugins: [],
}
```

**src/index.css**
```css
@tailwind base;
@tailwind components;
@tailwind utilities;
```

## 📁 Estructura de Carpetas

```
src/
├── components/
│   ├── Layout/
│   │   ├── Sidebar.tsx
│   │   ├── Header.tsx
│   │   └── Footer.tsx
│   ├── Productos/
│   │   ├── ListaProductos.tsx
│   │   ├── FormProducto.tsx
│   │   └── TarjetaProducto.tsx
│   ├── Clientes/
│   │   ├── ListaClientes.tsx
│   │   ├── FormCliente.tsx
│   │   └── TarjetaCliente.tsx
│   └── Compras/
│       ├── CrearCompra.tsx
│       ├── Carrito.tsx
│       ├── ResumenCompra.tsx
│       └── HistorialCompras.tsx
├── pages/
│   ├── Dashboard.tsx
│   ├── ProductosPage.tsx
│   ├── ClientesPage.tsx
│   ├── ComprasPage.tsx
│   ├── LoginPage.tsx
│   └── NotFoundPage.tsx
├── services/
│   ├── api.ts
│   ├── auth.service.ts
│   ├── producto.service.ts
│   ├── cliente.service.ts
│   └── compra.service.ts
├── types/
│   ├── index.ts
│   └── api.ts
├── hooks/
│   ├── useAuth.ts
│   └── useFetch.ts
├── context/
│   ├── AuthContext.tsx
│   └── CompraContext.tsx
├── styles/
│   └── globals.css
├── App.tsx
└── main.tsx
```

## 🔌 Servicios API

**src/services/api.ts**
```typescript
import axios, { AxiosInstance } from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

class ApiClient {
  private client: AxiosInstance;

  constructor() {
    this.client = axios.create({
      baseURL: API_BASE_URL,
      headers: {
        'Content-Type': 'application/json',
      },
    });

    // Interceptor para agregar token
    this.client.interceptors.request.use((config) => {
      const token = localStorage.getItem('token');
      if (token) {
        config.headers.Authorization = `Bearer ${token}`;
      }
      return config;
    });
  }

  get<T>(url: string) {
    return this.client.get<T>(url);
  }

  post<T>(url: string, data?: any) {
    return this.client.post<T>(url, data);
  }

  put<T>(url: string, data?: any) {
    return this.client.put<T>(url, data);
  }

  delete<T>(url: string) {
    return this.client.delete<T>(url);
  }
}

export default new ApiClient();
```

## 📱 Componentes Principales

### 1. Sidebar (Navegación)

```typescript
// components/Layout/Sidebar.tsx
import { Link } from 'react-router-dom';

export const Sidebar = () => {
  return (
    <aside className="bg-gray-900 text-white w-64 min-h-screen p-4">
      <h1 className="text-2xl font-bold mb-8">ComprasSystem</h1>
      <nav className="space-y-4">
        <Link to="/dashboard" className="block p-2 rounded hover:bg-gray-700">
          Dashboard
        </Link>
        <Link to="/productos" className="block p-2 rounded hover:bg-gray-700">
          Productos
        </Link>
        <Link to="/clientes" className="block p-2 rounded hover:bg-gray-700">
          Clientes
        </Link>
        <Link to="/compras" className="block p-2 rounded hover:bg-gray-700">
          Compras
        </Link>
      </nav>
    </aside>
  );
};
```

### 2. Formulario de Cliente

```typescript
// components/Clientes/FormCliente.tsx
import { useState } from 'react';
import { ClienteDTO } from '../../types';
import { clienteService } from '../../services/cliente.service';

export const FormCliente = ({ onSuccess }) => {
  const [formData, setFormData] = useState<ClienteDTO>({
    nombre: '',
    apellido: '',
    correo: '',
  });

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await clienteService.crearCliente(formData);
      onSuccess();
      setFormData({ nombre: '', apellido: '', correo: '' });
    } catch (error) {
      console.error('Error al crear cliente:', error);
    }
  };

  return (
    <form onSubmit={handleSubmit} className="bg-white p-6 rounded shadow">
      <input
        type="text"
        name="nombre"
        placeholder="Nombre"
        value={formData.nombre}
        onChange={handleChange}
        className="w-full mb-4 p-2 border rounded"
        required
      />
      <input
        type="text"
        name="apellido"
        placeholder="Apellido"
        value={formData.apellido}
        onChange={handleChange}
        className="w-full mb-4 p-2 border rounded"
        required
      />
      <input
        type="email"
        name="correo"
        placeholder="Correo"
        value={formData.correo}
        onChange={handleChange}
        className="w-full mb-4 p-2 border rounded"
        required
      />
      <button
        type="submit"
        className="w-full bg-blue-600 text-white p-2 rounded hover:bg-blue-700"
      >
        Crear Cliente
      </button>
    </form>
  );
};
```

### 3. Carrito de Compra

```typescript
// components/Compras/Carrito.tsx
import { useState, useEffect } from 'react';
import { compraService } from '../../services/compra.service';

export const Carrito = ({ idEncabezado, onActualizar }) => {
  const [compra, setCompra] = useState(null);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    cargarCompra();
  }, [idEncabezado]);

  const cargarCompra = async () => {
    setLoading(true);
    try {
      const respuesta = await compraService.obtenerCompra(idEncabezado);
      setCompra(respuesta.data);
    } catch (error) {
      console.error('Error al cargar compra:', error);
    } finally {
      setLoading(false);
    }
  };

  const eliminarProducto = async (idDetalle) => {
    try {
      await compraService.eliminarProducto(idEncabezado, idDetalle);
      onActualizar();
      cargarCompra();
    } catch (error) {
      console.error('Error al eliminar producto:', error);
    }
  };

  if (loading) return <div>Cargando...</div>;

  return (
    <div className="bg-white p-6 rounded shadow">
      <h2 className="text-2xl font-bold mb-4">Carrito</h2>
      {compra?.detalles?.map((detalle) => (
        <div
          key={detalle.id}
          className="flex justify-between items-center border-b py-4"
        >
          <div>
            <p className="font-semibold">{detalle.producto}</p>
            <p className="text-gray-600">
              {detalle.cantidad} x ${detalle.valorUnitario}
            </p>
          </div>
          <div className="flex items-center gap-4">
            <p className="font-bold">${detalle.valor}</p>
            <button
              onClick={() => eliminarProducto(detalle.id)}
              className="bg-red-500 text-white px-2 py-1 rounded hover:bg-red-700"
            >
              Eliminar
            </button>
          </div>
        </div>
      ))}
      
      {/* Resumen */}
      <div className="border-t pt-4 mt-4 space-y-2">
        <div className="flex justify-between">
          <span>Subtotal:</span>
          <span>${compra?.subtotal}</span>
        </div>
        <div className="flex justify-between">
          <span>Descuento:</span>
          <span>${compra?.descuentoTotal}</span>
        </div>
        <div className="flex justify-between">
          <span>IVA (19%):</span>
          <span>${compra?.iva}</span>
        </div>
        <div className="flex justify-between text-xl font-bold">
          <span>Total:</span>
          <span>${compra?.total}</span>
        </div>
      </div>

      <button
        onClick={() => compraService.procesarCompra(idEncabezado)}
        className="w-full mt-4 bg-green-600 text-white p-2 rounded hover:bg-green-700"
      >
        Procesar Compra
      </button>
    </div>
  );
};
```

## 🎨 Paleta de Colores (Tailwind)

```css
/* Admin Dashboard profesional */
Primary: bg-blue-600
Secondary: bg-gray-900
Success: bg-green-600
Warning: bg-yellow-500
Danger: bg-red-600
Info: bg-cyan-500
Light: bg-gray-100
Dark: bg-gray-900
```

## 📊 Página de Dashboard

```typescript
// pages/Dashboard.tsx
import { useEffect, useState } from 'react';
import { compraService } from '../services/compra.service';
import { productoService } from '../services/producto.service';

export const Dashboard = () => {
  const [stats, setStats] = useState({
    totalClientes: 0,
    totalProductos: 0,
    totalVentas: 0,
    productosActivos: 0,
  });

  useEffect(() => {
    cargarEstadisticas();
  }, []);

  const cargarEstadisticas = async () => {
    // Cargar datos desde la API
  };

  return (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
      <div className="bg-white p-6 rounded shadow">
        <h3 className="text-gray-600 text-sm font-semibold">Total Clientes</h3>
        <p className="text-3xl font-bold text-blue-600">{stats.totalClientes}</p>
      </div>
      
      <div className="bg-white p-6 rounded shadow">
        <h3 className="text-gray-600 text-sm font-semibold">Productos</h3>
        <p className="text-3xl font-bold text-green-600">{stats.totalProductos}</p>
      </div>
      
      <div className="bg-white p-6 rounded shadow">
        <h3 className="text-gray-600 text-sm font-semibold">Total Ventas</h3>
        <p className="text-3xl font-bold text-purple-600">${stats.totalVentas}</p>
      </div>
      
      <div className="bg-white p-6 rounded shadow">
        <h3 className="text-gray-600 text-sm font-semibold">Activos</h3>
        <p className="text-3xl font-bold text-orange-600">{stats.productosActivos}</p>
      </div>
    </div>
  );
};
```

## 🔐 Autenticación

```typescript
// hooks/useAuth.ts
import { useContext } from 'react';
import { AuthContext } from '../context/AuthContext';

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth debe ser usado dentro de AuthProvider');
  }
  return context;
};
```

## 🚀 Iniciar desarrollo

```bash
# Terminal 1: Backend
cd ComprasSystem
mvn spring-boot:run

# Terminal 2: Frontend
cd compras-frontend
npm run dev
```

## 📡 Endpoints disponibles en Backend

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/productos` | Obtener todos los productos |
| POST | `/productos` | Crear producto |
| GET | `/clientes` | Obtener todos los clientes |
| POST | `/clientes` | Crear cliente |
| POST | `/compras/crear` | Crear nueva compra |
| POST | `/compras/{id}/agregar-producto` | Agregar producto a compra |
| DELETE | `/compras/{id}/producto/{detailId}` | Eliminar producto |
| POST | `/compras/{id}/procesar` | Procesar compra |
| GET | `/compras/cliente/{idCliente}` | Historial de compras |

¡Listo para comenzar! 🚀
