# Grade Calculator App

Aplicación de calculadora de calificaciones construida con:
- **Backend**: Spring Boot 3.x con Arquitectura Hexagonal y Clean Architecture
- **Frontend**: React 18 con TypeScript
- **Comunicación**: REST API

## Estructura del Proyecto

```
grade-calculator/
├── backend/          # Spring Boot API
│   ├── domain/       # Entidades y lógica de negocio
│   ├── application/  # Casos de uso
│   ├── infrastructure/ # Adaptadores (controladores, repositorios)
│   └── configuration/ # Configuración de Spring
└── frontend/         # React App
    ├── src/
    └── public/
```

## Tecnologías

### Backend
- Java 17+
- Spring Boot 3.2
- Spring Data JPA
- H2 Database (desarrollo)
- Maven
- Lombok

### Frontend
- React 18
- TypeScript
- Axios
- Tailwind CSS

## Ejecución

### Backend
```bash
cd backend
./mvnw spring-boot:run
```
Backend corriendo en: http://localhost:8080

### Frontend
```bash
cd frontend
npm install
npm start
```
Frontend corriendo en: http://localhost:3000

## API Endpoints

- `POST /api/grades` - Crear nueva calificación
- `GET /api/grades` - Obtener todas las calificaciones
- `GET /api/grades/{id}` - Obtener calificación por ID
- `PUT /api/grades/{id}` - Actualizar calificación
- `DELETE /api/grades/{id}` - Eliminar calificación
- `GET /api/grades/student/{studentId}` - Calificaciones por estudiante
- `GET /api/grades/calculate/{studentId}` - Calcular promedio del estudiante
