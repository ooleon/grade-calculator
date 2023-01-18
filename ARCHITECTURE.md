# Arquitectura Hexagonal - Documentación

## Visión General

Esta aplicación implementa **Arquitectura Hexagonal** (también conocida como Ports & Adapters) combinada con principios de **Clean Architecture**.

## Principios Clave

### 1. Independencia del Framework
El dominio no depende de Spring Boot, JPA, o cualquier framework externo.

### 2. Independencia de la Base de Datos
La lógica de negocio no conoce si usamos H2, PostgreSQL o MongoDB.

### 3. Independencia de la UI
El dominio no sabe si es una API REST, GraphQL o interfaz de línea de comandos.

### 4. Testeable
La lógica de negocio puede probarse sin frameworks externos.

## Capas de la Arquitectura

### 📦 Capa de Dominio (Core)
**Responsabilidad**: Contiene la lógica de negocio pura.

**Componentes**:
- `Grade.java`: Entidad de dominio con lógica de negocio
- `GradeRepository` (Puerto de Salida): Interface que define operaciones de persistencia
- `GradeUseCase` (Puerto de Entrada): Interface que define casos de uso
- Excepciones de dominio

**Características**:
- ✅ Sin dependencias externas
- ✅ POJO (Plain Old Java Objects)
- ✅ Reglas de negocio encapsuladas
- ✅ Validaciones de dominio

```java
// Ejemplo: Regla de negocio en el dominio
public boolean isPassingGrade() {
    return this.score >= 60.0;
}
```

### 🔧 Capa de Aplicación
**Responsabilidad**: Orquesta el flujo de la aplicación.

**Componentes**:
- `GradeService.java`: Implementa `GradeUseCase`
- Coordina llamadas entre puertos
- Implementa la lógica de casos de uso

**Características**:
- ✅ Depende solo del dominio
- ✅ Implementa casos de uso
- ✅ No conoce detalles de infraestructura

```java
@Override
public Double calculateWeightedAverage(String studentId) {
    List<Grade> grades = gradeRepository.findByStudentId(studentId);
    // Lógica de aplicación
}
```

### 🔌 Capa de Infraestructura
**Responsabilidad**: Implementa adaptadores para tecnologías externas.

#### Adaptadores de Entrada (Driving Adapters)
**REST Controller**:
- `GradeController.java`: Expone endpoints HTTP
- Convierte HTTP requests a llamadas de casos de uso
- Usa DTOs para comunicación externa

```java
@PostMapping
public ResponseEntity<GradeResponse> createGrade(@Valid @RequestBody GradeRequest request) {
    Grade grade = mapper.toDomain(request);
    Grade created = gradeUseCase.createGrade(grade);
    return ResponseEntity.ok(mapper.toResponse(created));
}
```

#### Adaptadores de Salida (Driven Adapters)
**Repository Adapter**:
- `GradeRepositoryAdapter.java`: Implementa `GradeRepository`
- Traduce entre dominio y tecnología de persistencia
- Usa JPA para acceso a datos

```java
@Override
public Grade save(Grade grade) {
    GradeEntity entity = mapper.toEntity(grade);
    GradeEntity saved = jpaRepository.save(entity);
    return mapper.toDomain(saved);
}
```

## Flujo de Datos

```
┌─────────────────────────────────────────────────────────┐
│                     FRONTEND (React)                    │
└─────────────────────────────────────────────────────────┘
                            ↓
                    HTTP Request (JSON)
                            ↓
┌─────────────────────────────────────────────────────────┐
│              INFRASTRUCTURE LAYER (Adapters)            │
│  ┌───────────────────────────────────────────────────┐  │
│  │  REST Controller (GradeController)                │  │
│  │  - Recibe HTTP Request                            │  │
│  │  - Valida DTO                                     │  │
│  │  - Convierte DTO → Domain Model                   │  │
│  └───────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                            ↓
                    Domain Model (Grade)
                            ↓
┌─────────────────────────────────────────────────────────┐
│              APPLICATION LAYER (Use Cases)              │
│  ┌───────────────────────────────────────────────────┐  │
│  │  GradeService (implements GradeUseCase)           │  │
│  │  - Ejecuta lógica de aplicación                   │  │
│  │  - Valida reglas de negocio                       │  │
│  │  - Llama a puerto de repositorio                  │  │
│  └───────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                            ↓
              Llama a GradeRepository (Puerto)
                            ↓
┌─────────────────────────────────────────────────────────┐
│              INFRASTRUCTURE LAYER (Adapters)            │
│  ┌───────────────────────────────────────────────────┐  │
│  │  GradeRepositoryAdapter                           │  │
│  │  - Implementa puerto GradeRepository              │  │
│  │  - Convierte Domain → JPA Entity                  │  │
│  │  - Usa Spring Data JPA                            │  │
│  └───────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
                            ↓
                      Base de Datos (H2)
```

## Puertos e Interfaces

### Puertos de Entrada (Driving Ports)
Definen **QUÉ** puede hacer la aplicación.

```java
public interface GradeUseCase {
    Grade createGrade(Grade grade);
    Grade getGradeById(String id);
    Double calculateStudentAverage(String studentId);
    // ...
}
```

### Puertos de Salida (Driven Ports)
Definen **QUÉ** necesita la aplicación del mundo exterior.

```java
public interface GradeRepository {
    Grade save(Grade grade);
    Optional<Grade> findById(String id);
    List<Grade> findAll();
    // ...
}
```

## Inversión de Dependencias

```
┌──────────────────────────────────────────┐
│           DOMAIN LAYER                   │
│  ┌────────────────────────────────────┐  │
│  │  GradeRepository (Interface)       │  │
│  │  GradeUseCase (Interface)          │  │
│  │  Grade (Entity)                    │  │
│  └────────────────────────────────────┘  │
└──────────────────────────────────────────┘
           ↑                    ↑
           │                    │
    implementa            implementa
           │                    │
┌──────────────────┐  ┌──────────────────┐
│  APPLICATION     │  │  INFRASTRUCTURE  │
│  GradeService    │  │  RepositoryAdptr │
└──────────────────┘  └──────────────────┘
```

Las capas externas dependen de las internas, nunca al revés.

## Beneficios

### 1. Flexibilidad
Podemos cambiar:
- Base de datos (H2 → PostgreSQL)
- Framework web (Spring → Micronaut)
- Interfaz (REST → GraphQL)

Sin tocar el dominio.

### 2. Testabilidad
```java
// Test unitario del dominio sin frameworks
@Test
void shouldCalculateWeightedScore() {
    Grade grade = new Grade("S1", "John", "Math", 80.0, 50.0, "Exam");
    assertEquals(40.0, grade.getWeightedScore());
}

// Test del servicio con mock del repositorio
@Test
void shouldCreateGrade() {
    GradeRepository mockRepo = mock(GradeRepository.class);
    GradeService service = new GradeService(mockRepo);
    // ...
}
```

### 3. Mantenibilidad
- Código organizado por responsabilidades
- Fácil de entender y modificar
- Cambios aislados en capas específicas

### 4. Escalabilidad
- Agregar nuevos adaptadores es sencillo
- Múltiples implementaciones del mismo puerto
- Microservicios pueden extraerse fácilmente

## Ejemplo de Extensión

### Agregar GraphQL como adaptador de entrada

1. Crear nuevo adaptador en `infrastructure/graphql/`:
```java
@GraphQLController
public class GradeGraphQLController {
    private final GradeUseCase gradeUseCase;
    
    @QueryMapping
    public List<Grade> grades() {
        return gradeUseCase.getAllGrades();
    }
}
```

2. El dominio y aplicación **no cambian**.

### Agregar MongoDB como adaptador de salida

1. Crear nuevo adaptador:
```java
@Component
public class MongoGradeRepositoryAdapter implements GradeRepository {
    private final MongoTemplate mongoTemplate;
    
    @Override
    public Grade save(Grade grade) {
        // Implementación con MongoDB
    }
}
```

2. El dominio y aplicación **no cambian**.

## Comparación con Arquitectura Tradicional

### Arquitectura en Capas Tradicional
```
Controller → Service → Repository → Database
```
- ❌ Alto acoplamiento
- ❌ Difícil de testear
- ❌ Dependencias hacia abajo

### Arquitectura Hexagonal
```
         ┌─────────────┐
         │   DOMAIN    │
         └─────────────┘
           ↑         ↑
     Implements  Implements
           │         │
    ┌──────────┐ ┌──────────┐
    │  Service │ │ Adapter  │
    └──────────┘ └──────────┘
```
- ✅ Bajo acoplamiento
- ✅ Fácil de testear
- ✅ Dependencias invertidas

## Patrones Utilizados

### 1. Repository Pattern
Abstrae el acceso a datos.

### 2. Use Case Pattern
Encapsula lógica de negocio.

### 3. Dependency Inversion
Las abstracciones no dependen de detalles.

### 4. Adapter Pattern
Convierte interfaces incompatibles.

### 5. DTO Pattern
Objetos para transferencia de datos.

## Conclusión

La arquitectura hexagonal proporciona:
- 🎯 **Separación clara de responsabilidades**
- 🔄 **Flexibilidad para cambios**
- ✅ **Alta testabilidad**
- 📦 **Independencia de frameworks**
- 🚀 **Facilidad de mantenimiento**

Esta estructura permite que la aplicación crezca y evolucione sin comprometer la calidad del código.
