# 🚀 Guía de Ejecución - Sistema de Tarjetas de Circulación

## Requisitos Previos
- Java 17 JDK instalado (Eclipse Adoptium)
- Node.js instalado
- Base de datos PostgreSQL en Supabase configurada

## Estado Actual

### Backend
- ✅ Código compilado con Java 17
- ✅ 7 DTOs Request con setters corregidos
- ✅ Dependencias de Spring Boot 4.0.5 descargadas
- 🔄 JAR ejecutable en construcción

### Frontend
- ✅ Componentes React completados
- ✅ 7 páginas CRUD (Dashboard, Vehículos, Propietarios, Marcas, Líneas, Tipos, Colores)
- ✅ API integration layer
- ✅ Dependencias npm instaladas

## Instrucciones de Ejecución

### 1️⃣ Ejecutar el Backend

Después de que termine la compilación:

```bash
cd c:\Users\jralv\Documents\Sistemas e Informática - URL\Quinto Semestre - URL\Bases_de_Datos_I\ProyectoFinal_DBI\ProyectoFinal_BDI

# Con Java 17 configurado:
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.18.8-hotspot"

# Ejecutar el JAR:
java -jar target/ProyectoFinal_BDI-0.0.1-SNAPSHOT.jar
```

El backend estará en: **http://localhost:8080**

### 2️⃣ Ejecutar el Frontend (en otra terminal)

```bash
cd c:\Users\jralv\Documents\Sistemas e Informática - URL\Quinto Semestre - URL\Bases_de_Datos_I\ProyectoFinal_DBI\ProyectoFinal_BDI\frontend

npm start
```

El frontend estará en: **http://localhost:3000**

## Verificación de Endpoints

Una vez ambos servicios estén corriendo:

```bash
# Probar que el backend responde
curl http://localhost:8080/brands

# Abrir en navegador
# http://localhost:3000
```

## Solución de Problemas

### Puerto 8080 en uso
```bash
# Windows - encontrar proceso usando puerto 8080
netstat -ano | findstr :8080

# Matar el proceso
taskkill /PID <PID> /F
```

### Frontend no conecta al backend
- Verificar que `frontend/.env` tiene: `REACT_APP_API_URL=http://localhost:8080`
- Verificar que el backend está corriendo en 8080
- Revisar la consola del navegador para errores CORS

## Endpoints API Disponibles

```
GET    /brands
POST   /brands
PUT    /brands/{id}
DELETE /brands/{id}

GET    /owners
POST   /owners
PUT    /owners/{id}
DELETE /owners/{id}

GET    /lines
POST   /lines
PUT    /lines/{id}
DELETE /lines/{id}

GET    /types
POST   /types
PUT    /types/{id}
DELETE /types/{id}

GET    /colors
POST   /colors
PUT    /colors/{id}
DELETE /colors/{id}

GET    /uses
POST   /uses
PUT    /uses/{id}
DELETE /uses/{id}

GET    /vehicles
POST   /vehicles
PUT    /vehicles/{plate}
DELETE /vehicles/{plate}
```

## Base de Datos

La aplicación usa PostgreSQL en Supabase:
- **Host**: db.rjywajiiemopethvddos.supabase.co:5432
- **DB**: postgres
- **Las tablas se crean automáticamente con Hibernate** (ddl-auto=update)
