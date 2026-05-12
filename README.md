# Plataforma de Monitoreo Inteligente - Grupo Cordillera

## Descripción del Proyecto
La **Plataforma de Monitoreo Inteligente** es una solución robusta y escalable diseñada para el **Grupo Cordillera**. Su objetivo principal es consolidar información de retail, calcular indicadores clave de rendimiento (KPIs) en tiempo real y proporcionar una interfaz visual avanzada para la toma de decisiones estratégicas.

El sistema se basa en una arquitectura de microservicios, diseñada para ser altamente modular y fácil de mantener, siguiendo estrictamente los principios de **Clean Code** y **Solid**.

## Arquitectura y Patrones de Diseño

### Estructura del Proyecto
- `backend/`: Microservicios basados en Spring Boot.
- `frontend/`: Aplicación web moderna en React/Angular.
- `docs/`: Documentación técnica y estratégica.

### Justificación de Patrones
Para asegurar la escalabilidad y mantenibilidad, se han implementado los siguientes patrones:
- **Repository Pattern**: Utilizado en la gestión de datos para desacoplar la lógica de negocio de la persistencia (Base de Datos). Facilita las pruebas unitarias y el intercambio de proveedores de datos.
- **Factory Method**: Aplicado en el BFF (Backend For Frontend) para centralizar la creación y transformación de respuestas consolidadas, asegurando un contrato único con el frontend.
- **Circuit Breaker (Resilience4j)**: Implementado en el BFF para manejar fallos en cascada y asegurar que la plataforma permanezca operativa incluso si un microservicio experimenta latencia o caídas.

## Requisitos Previos
- **Java 17+**
- **Maven 3.8+**
- **Node.js 18+** & **NPM**
- **Docker** (Opcional, para contenedores)

## Instalación Paso a Paso

### 1. Clonar el Proyecto
```bash
git clone <url-del-repositorio>
cd cordillera-platform
```

### 2. Configuración del Backend
Navegar al directorio del arquetipo base e instalar las dependencias:
```bash
cd backend/cordillera-archetype
mvn clean install
```
Luego, proceder con los microservicios individuales.

### 3. Configuración del Frontend
Navegar al directorio de la UI e instalar módulos:
```bash
cd frontend/cordillera-ui
npm install
```

### 4. Ejecución
Para desarrollo local, cada componente se puede iniciar de forma independiente según su documentación específica.

---
© 2026 Grupo Cordillera - Todos los derechos reservados.
