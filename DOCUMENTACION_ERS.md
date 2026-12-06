# ESPECIFICACIÓN DE REQUISITOS DEL SISTEMA (ERS)
## Proyecto: PagoFlex Microservicios
**Estándar IEEE 830 / ISO/IEC/IEEE 29148**

---

### FICHA DEL DOCUMENTO
* **Nombre del Proyecto:** PagoFlex Microservicios
* **Versión:** 1.0.0
* **Fecha:** Octubre 2026
* **Organización / Institución:** Duoc UC
* **Arquitectura:** Microservicios con Spring Boot 3, Spring Cloud Gateway, Netflix Eureka, MySQL 8.4 y Docker Compose.

---

## 1. INTRODUCCIÓN

### 1.1 Propósito
El propósito de este documento de Especificación de Requisitos del Sistema (ERS) es definir formalmente los requisitos funcionales, no funcionales y arquitectónicos del sistema **PagoFlex Microservicios**. Este documento sirve como guía para desarrolladores, evaluadores y administradores de sistemas.

### 1.2 Alcance del Sistema
PagoFlex es una plataforma distribuida orientada al procesamiento y gestión de compromisos financieros, cuotas y pagos de usuarios finales. El sistema está estructurado bajo una arquitectura de microservicios desatendida y containerizada que abarca:
* Registro y consulta de usuarios.
* Gestión de compromisos de pago y actualización de estados.
* Registro de comprobantes y procesamiento de pagos.
* Enrutamiento dinámico y descubrimiento de servicios centralizado.

### 1.3 Definiciones, Acrónimos y Abreviaturas
* **ERS / SRS:** Especificación de Requisitos del Sistema.
* **API Gateway:** Punto de entrada único encargado del enrutamiento de peticiones HTTP.
* **Eureka Server:** Servidor de descubrimiento de servicios dinámico (Service Discovery).
* **DTO:** Data Transfer Object.
* **Folio:** Identificador único alfanumérico asociado a un compromiso de pago.

---

## 2. DESCRIPCIÓN GENERAL

### 2.1 Perspectiva del Producto
El sistema PagoFlex se compone de 5 módulos principales interconectados en un entorno de red privada administrada mediante Docker Compose:
1. **Eureka Server (`eureka-server`):** Registro de instancias (Puerto 8761).
2. **API Gateway (`api-gateway`):** Router centralizado (Puerto 8080).
3. **Microservicio Usuarios (`usuario-service`):** Gestión de usuarios (Puerto 8081 / DB `pagoflex_usuarios`).
4. **Microservicio Compromisos (`compromiso-service`):** Gestión de compromisos y cuotas (Puerto 8082 / DB `pagoflex_compromisos`).
5. **Microservicio Pagos (`pago-service`):** Gestión de pagos y comprobantes (Puerto 8083 / DB `pagoflex_pagos`).

### 2.2 Requisitos del Entorno (Tecnologías)
* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.2.0, Spring Cloud 2023.0.0
* **Base de Datos:** MySQL 8.4 (Instancias de BD independientes por microservicio)
* **Contenedores:** Docker y Docker Compose
* **Pruebas y Cobertura:** JUnit 5, Mockito, JaCoCo Maven Plugin

---

## 3. REQUISITOS FUNCIONALES (RF)

### 3.1 Módulo: Servidor de Descubrimiento (`eureka-server`)
* **RF-EUR-01 (Registro Dinámico):** El servidor debe permitir el autorregistro automático de todos los microservicios (`usuario-service`, `compromiso-service`, `pago-service`, `api-gateway`).
* **RF-EUR-02 (Health Check):** El servidor monitoreará periódicamente el estado de salud de cada instancia registrada.

### 3.2 Módulo: API Gateway (`api-gateway`)
* **RF-GW-01 (Enrutamiento Centralizado):** Redirigir las solicitudes entrantes desde el puerto `8080` hacia los microservicios correspondientes basándose en el nombre del servicio registrado en Eureka.
* **RF-GW-02 (Balanceo de Carga):** Balancear las peticiones HTTP entre múltiples instancias disponibles del mismo microservicio.

### 3.3 Módulo: Microservicio de Usuarios (`usuario-service`)
* **RF-USU-01 (Listado de Usuarios):**
  * **Endpoint:** `GET /api/usuarios`
  * **Descripción:** Retorna la lista completa de usuarios registrados.
* **RF-USU-02 (Registro de Usuario):**
  * **Endpoint:** `POST /api/usuarios`
  * **Descripción:** Permite crear un nuevo usuario recibiendo datos como RUT, nombres, apellidos, correo, código, teléfono y comuna.
* **RF-USU-03 (Búsqueda de Usuario por ID):**
  * **Endpoint:** `GET /api/usuarios/{id}`
  * **Descripción:** Retorna la información detallada de un usuario según su ID primario.

### 3.4 Módulo: Microservicio de Compromisos (`compromiso-service`)
* **RF-CMP-01 (Listado de Compromisos):**
  * **Endpoint:** `GET /api/compromisos`
  * **Descripción:** Retorna el listado global de compromisos financieros.
* **RF-CMP-02 (Registro de Compromiso):**
  * **Endpoint:** `POST /api/compromisos`
  * **Descripción:** Crea un compromiso indicando folio, usuarioId, empresaId, concepto, número de cuota, total de cuotas, monto, fecha de vencimiento y estado.
* **RF-CMP-03 (Actualización de Compromiso por ID):**
  * **Endpoint:** `PUT /api/compromisos/{id}`
  * **Descripción:** Actualiza los campos concepto, monto y/o estado de un compromiso existente.
* **RF-CMP-04 (Actualización por Folio):**
  * **Endpoint:** `PUT /api/compromisos/folio/{folio}/estado/{estado}`
  * **Descripción:** Permite cambiar el estado de un compromiso (`PENDIENTE`, `PAGADO`, `ANULADO`) buscando directamente por su Folio.
* **RF-CMP-05 (Consulta por Usuario):**
  * **Endpoint:** `GET /api/compromisos/usuario/{usuarioId}`
  * **Descripción:** Obtiene todos los compromisos asociados a un usuario específico.

### 3.5 Módulo: Microservicio de Pagos (`pago-service`)
* **RF-PAG-01 (Listado de Pagos):**
  * **Endpoint:** `GET /api/pagos`
  * **Descripción:** Lista la totalidad de comprobantes de pago procesados.
* **RF-PAG-02 (Registro de Pago):**
  * **Endpoint:** `POST /api/pagos`
  * **Descripción:** Registra un nuevo comprobante asociando el número de comprobante, compromisoId, fecha/hora, monto pagado, canal y medio de pago.
* **RF-PAG-03 (Búsqueda por Compromiso ID):**
  * **Endpoint:** `GET /api/pagos/compromiso/{compromisoId}`
  * **Descripción:** Obtiene el comprobante de pago emitido para un compromiso específico.

---

## 4. REQUISITOS NO FUNCIONALES (RNF)

* **RNF-01 (Despliegue Containerizado):** Todo el ecosistema debe ser desplegable mediante un único comando `docker compose up --build -d`.
* **RNF-02 (Aislamiento de Bases de Datos):** Cada microservicio posee su propio esquema de base de datos (`pagoflex_usuarios`, `pagoflex_compromisos`, `pagoflex_pagos`), garantizando independencia y bajo acoplamiento.
* **RNF-03 (Documentación de API OpenAPI / Swagger):** Cada microservicio expone su documentación interactiva Swagger UI en la ruta `/swagger-ui.html`.
* **RNF-04 (Cobertura de Pruebas Unitarias):** El proyecto incluye pruebas unitarias automatizadas ejecutables mediante Maven y evaluables con el plugin JaCoCo.
* **RNF-05 (Resiliencia y Reinicio Automático):** Los contenedores están configurados con políticas `restart: on-failure` y verificaciones de salud (`healthcheck`) para el contenedor MySQL.

---

## 5. ESTRUCTURA DE BASE DE DATOS (ESQUEMA RELACIONAL)

```sql
-- BD: pagoflex_usuarios
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50),
    rut VARCHAR(20),
    nombres VARCHAR(100),
    apellidos VARCHAR(100),
    correo VARCHAR(100),
    password VARCHAR(100),
    telefono VARCHAR(30),
    comuna VARCHAR(50)
);

-- BD: pagoflex_compromisos
CREATE TABLE compromisos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    folio VARCHAR(50),
    usuario_id BIGINT,
    empresa_id BIGINT,
    concepto VARCHAR(100),
    numero_cuota INT,
    total_cuotas INT,
    monto INT,
    fecha_vencimiento VARCHAR(50),
    estado VARCHAR(50)
);

-- BD: pagoflex_pagos
CREATE TABLE pagos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_comprobante VARCHAR(50),
    compromiso_id BIGINT,
    fecha_hora VARCHAR(50),
    monto_pagado INT,
    canal VARCHAR(50),
    medio_pago VARCHAR(50)
);
```

---

## 6. MATRIZ DE TRAZABILIDAD Y VERIFICACIÓN

| Código REQ | Descripción | Módulo Responsable | Método de Verificación |
| :--- | :--- | :--- | :--- |
| **RF-USU-01** | Listar todos los usuarios | `usuario-service` | Pruebas HTTP / Unitarias |
| **RF-USU-02** | Crear usuario | `usuario-service` | Pruebas HTTP / Unitarias |
| **RF-CMP-04** | Cambiar estado por folio | `compromiso-service` | Pruebas HTTP / Unitarias |
| **RF-PAG-02** | Generar comprobante pago | `pago-service` | Pruebas HTTP / Unitarias |
| **RNF-01** | Despliegue Docker Compose | `docker-compose.yml` | Ejecución en contenedor |
