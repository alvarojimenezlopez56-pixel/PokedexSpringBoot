# Pokedex Spring Boot API 🚀

Este proyecto es una API RESTful desarrollada con **Spring Boot** para gestionar una Pokedex. Implementa un CRUD completo para las entidades principales del ecosistema Pokemon siguiendo la arquitectura por capas, creado para un ejercicio académico.

## 📋 Características

- **Arquitectura por capas:** Controladores, Servicios, Repositorios y Modelos.
- **Base de Datos:** H2 Database (En memoria) para facilitar el desarrollo y las pruebas.
- **DataLoader:** Inicialización automática de datos de prueba al arrancar la aplicación.
- **Consola SQL Interactiva:** Incluye un endpoint personalizado (`/h2-console`) con una consola interactiva para ejecutar sentencias SQL reales (como `SELECT`) directamente sobre la base de datos desde el navegador.

## 🛠️ Tecnologías Utilizadas

- Java 17 / Spring Boot 3
- Spring Data JPA
- Base de datos H2
- Lombok
- Maven

## 📦 Entidades (Modelos)

El proyecto implementa el CRUD para las siguientes clases:

1. **Pokemon** (id, nombre, tipo, nivel)
2. **Entrenador** (id, nombre, edad, medallas)
3. **Region** (id, nombre, clima)

## 🚀 Instalación y Ejecución

1. Clona el repositorio:
   ```bash
   git clone https://github.com/alvarojimenezlopez56-pixel/PokedexSpringBoot.git
   ```
2. Ejecuta el proyecto usando Maven Wrapper en la raíz:
   ```bash
   .\mvnw.cmd spring-boot:run
   ```
3. Accede a la Consola SQL interactiva desde tu navegador para ver la base de datos:
   ```text
   http://localhost:8080/h2-console
   ```

## 🧪 Pruebas en Postman

En la raíz del proyecto encontrarás el archivo `postman_collection.json`. Puedes importarlo directamente en Postman Web o Desktop para tener acceso rápido a todas las peticiones (GET, POST, PUT, DELETE) organizadas por carpetas y listas para ejecutar.
