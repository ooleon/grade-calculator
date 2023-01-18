# Guía de Instalación y Ejecución

## Requisitos Previos

### Backend
- Java 17 o superior
- Maven 3.6+

### Frontend
- Node.js 16+ y npm

## Instalación

### 1. Backend (Spring Boot)

```bash
# Navegar al directorio del backend
cd backend

# Compilar el proyecto
./mvnw clean install

# O en Windows
mvnw.cmd clean install
```

### 2. Frontend (React)

```bash
# Navegar al directorio del frontend
cd frontend

# Instalar dependencias
npm install
```

## Ejecución

### Opción 1: Ejecutar Backend y Frontend por separado

#### Backend
```bash
cd backend
./mvnw spring-boot:run

# O en Windows
mvnw.cmd spring-boot:run
```

El backend estará disponible en: **http://localhost:8080**

#### Frontend
```bash
cd frontend
npm start
```

El frontend estará disponible en: **http://localhost:3000**

### Opción 2: Usar scripts combinados

Puedes crear un script en la raíz del proyecto:

**start.sh** (Linux/Mac):
```bash
#!/bin/bash
# Iniciar backend en background
cd backend && ./mvnw spring-boot:run &
# Iniciar frontend
cd ../frontend && npm start
```

**start.bat** (Windows):
```batch
@echo off
start cmd /k "cd backend && mvnw.cmd spring-boot:run"
start cmd /k "cd frontend && npm start"
```

## Verificación

1. **Backend API**: Abre http://localhost:8080/api/grades
   - Deberías ver un array JSON vacío `[]`

2. **Frontend**: Abre http://localhost:3000
   - Deberías ver la interfaz de la calculadora de calificaciones

3. **Base de datos H2 Console**: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:gradecalculator`
   - Username: `sa`
   - Password: (dejar en blanco)

## Pruebas de API con cURL

### Crear una calificación
```bash
curl -X POST http://localhost:8080/api/grades \
  -H "Content-Type: application/json" \
  -d '{
    "studentId": "S001",
    "studentName": "Juan Pérez",
    "subject": "Matemáticas",
    "score": 85.5,
    "weight": 40,
    "category": "Exam"
  }'
```

### Obtener todas las calificaciones
```bash
curl http://localhost:8080/api/grades
```

### Calcular promedio de un estudiante
```bash
curl http://localhost:8080/api/grades/calculate/S001
```

### Obtener calificaciones por estudiante
```bash
curl http://localhost:8080/api/grades/student/S001
```

## Arquitectura del Proyecto

### Backend - Arquitectura Hexagonal

```
backend/
├── domain/                 # Capa de Dominio
│   ├── model/             # Entidades de negocio
│   ├── port/              # Puertos (interfaces)
│   │   ├── in/           # Puertos de entrada (casos de uso)
│   │   └── out/          # Puertos de salida (repositorios)
│   └── exception/         # Excepciones de dominio
├── application/           # Capa de Aplicación
│   └── service/          # Implementación de casos de uso
├── infrastructure/        # Capa de Infraestructura
│   ├── persistence/      # Adaptadores de persistencia
│   │   ├── entity/       # Entidades JPA
│   │   ├── repository/   # Repositorios JPA
│   │   ├── mapper/       # Mappers
│   │   └── adapter/      # Adaptadores de repositorio
│   └── web/              # Adaptadores web
│       ├── controller/   # Controladores REST
│       ├── dto/          # DTOs
│       ├── mapper/       # Mappers de DTO
│       └── exception/    # Manejadores de excepciones
└── configuration/         # Configuración de Spring
```

### Frontend - React con TypeScript

```
frontend/
├── src/
│   ├── components/       # Componentes React
│   ├── services/         # Servicios de API
│   ├── types/            # Tipos TypeScript
│   ├── App.tsx           # Componente principal
│   ├── App.css           # Estilos
│   └── index.tsx         # Punto de entrada
└── public/
    └── index.html        # HTML principal
```

## Características

### Backend
- ✅ Arquitectura Hexagonal (Ports & Adapters)
- ✅ Clean Architecture
- ✅ Separación de responsabilidades
- ✅ Validación de datos
- ✅ Manejo global de excepciones
- ✅ CORS configurado
- ✅ Base de datos H2 en memoria
- ✅ API REST RESTful

### Frontend
- ✅ React 18 con TypeScript
- ✅ Componentes funcionales con Hooks
- ✅ Comunicación con API mediante Axios
- ✅ Formularios con validación
- ✅ Interfaz responsive
- ✅ Cálculo de promedios
- ✅ Filtrado de datos

## Endpoints Disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/grades` | Crear nueva calificación |
| GET | `/api/grades` | Obtener todas las calificaciones |
| GET | `/api/grades/{id}` | Obtener calificación por ID |
| PUT | `/api/grades/{id}` | Actualizar calificación |
| DELETE | `/api/grades/{id}` | Eliminar calificación |
| GET | `/api/grades/student/{studentId}` | Calificaciones por estudiante |
| GET | `/api/grades/subject/{subject}` | Calificaciones por materia |
| GET | `/api/grades/calculate/{studentId}` | Calcular promedio del estudiante |

## Solución de Problemas

### El backend no inicia
- Verifica que Java 17+ esté instalado: `java -version`
- Verifica que el puerto 8080 no esté en uso

### El frontend no inicia
- Elimina `node_modules` y ejecuta `npm install` nuevamente
- Verifica que Node.js esté instalado: `node -v`

### Error de CORS
- Verifica que el backend esté corriendo en el puerto 8080
- Revisa la configuración en `application.yml`

### No se conecta al backend
- Verifica que ambos servicios estén corriendo
- Comprueba la configuración en `.env` del frontend

## Próximos Pasos

- Agregar autenticación y autorización
- Implementar base de datos persistente (PostgreSQL/MySQL)
- Agregar tests unitarios e integración
- Dockerizar la aplicación
- Implementar paginación en el listado
- Agregar gráficas de rendimiento
