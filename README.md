# Hum_Incidencias

Sistema de gestión de incidencias de soporte TI para **Colegio Peruano Alemán (Alexander von Humboldt)**, desarrollado con backend en **Java / Spring Boot**, base de datos **MySQL** y cliente web en **`hum-incidencias-web`**.

## Arquitectura del repositorio
- `src/` — Backend Spring Boot (API REST, lógica de tickets y webhook de WhatsApp).
- `hum-incidencias-web/` — Aplicación frontend (React / Vite).
- `pom.xml` / `mvnw` — Configuración y wrapper de Maven.

## Endpoints principales
- `GET / POST /api/incidencias` — Consulta y registro de tickets de soporte.
- `POST /api/whatsapp/mensaje` — Recepción de incidencias reportadas desde WhatsApp.

## Ejecución local
1. Configurar credenciales de MySQL en `src/main/resources/application.properties` (o variables de entorno).
2. Levantar el backend: `./mvnw spring-boot:run`
3. Levantar el frontend: entrar a `hum-incidencias-web/`, ejecutar `npm install` y luego `npm run dev`.

## Diseño objetivo (Móvil + Dashboard)
- **Móvil (técnicos en pasillo/aulas):** login, acceso rápido/invitado, vista de incidencia en curso con cronómetro, botones **Tomar caso / Voy en camino**, **Finalizar atención** y nota rápida.
- **Escritorio (coordinación TI):** KPIs (`Tickets Totales`, `Tiempo Promedio`, `Tickets Atendidos Hoy`, `Incidentes Activos`), ranking de colaboradores, salones con mayor recurrencia y categorías.
