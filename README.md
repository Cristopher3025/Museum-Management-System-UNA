# 🏛️ Museum Management System — UNA

**Proyecto académico** desarrollado para la Universidad Nacional (UNA),  
creado por **Cristopher Ureña Valverde** y **Justin Rojas Jarquín**.  
Integra una aplicación de escritorio (JavaFX), un servidor web (Spring Boot) y una base de datos Oracle.

---

## 🚀 Descripción general

El sistema gestiona la información de **museos, salas, boletos y tarjetas**.  
Incluye cálculos automáticos de comisión, reportes de ventas y una interfaz web funcional.

---

## 🧩 Estructura del proyecto

Museum-Management-System-UNA/
├── AppMuseum/ → Aplicación de escritorio JavaFX
├── webservice/ → Backend Spring Boot + interfaz web (HTML, CSS, JS)
└── scriptDB.sql → Script para crear la base de datos Oracle

yaml
Copiar código

---

## ⚙️ Tecnologías utilizadas

| Módulo | Tecnologías |
|:-------|:-------------|
| 🖥️ **App de escritorio** | JavaFX 15.0.1 |
| 🧠 **Servidor Backend** | Spring Boot 3.5.5 + Maven |
| 💾 **Base de datos** | Oracle Database 23c |
| 🌐 **Interfaz Web** | HTML5, CSS3, JavaScript (Fetch API) |
| 🧮 **IDE** | NetBeans 27, PL/SQL Developer |

---

## 💻 Cómo ejecutar el proyecto

### 1️⃣ Base de datos
- Abre **PL/SQL Developer** o SQL*Plus  
- Ejecuta el archivo:  
scriptDB.sql

markdown
Copiar código
- Verifica que las tablas `MUSEUM`, `ROOM`, `CARDS`, `COMMISSIONREPORTS`, etc. se hayan creado correctamente.

### 2️⃣ Backend (Spring Boot)
Desde PowerShell o terminal:

```bash
cd webservice
mvn clean spring-boot:run
Luego abre en tu navegador:

arduino
Copiar código
http://localhost:8080/
3️⃣ Aplicación JavaFX
Desde NetBeans:

Abre el proyecto AppMuseum

Haz clic en ▶ Run Project

🌐 Interfaz web
Tu sistema web se carga automáticamente al iniciar Spring Boot:

Portal principal: http://localhost:8080/index.html

Tarjetas: http://localhost:8080/pages/cards.html

Museos: http://localhost:8080/pages/museums.html

Salas: http://localhost:8080/pages/rooms.html

👨‍💻 Creadores
Cristopher Ureña Valverde
Justin Rojas Jarquín

📍 Universidad Nacional (UNA) — Costa Rica
📚 Proyecto Académico 2025-II