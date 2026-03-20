# Dragonbyte: Plataforma Educativa Gamificada

Convierte el progreso académico en recompensas tangibles, fomentando la disciplina mediante el juego.

## Introducción / Contexto

- Descripción del problema: Muchos estudiantes de tecnología abandonan sus cursos debido a la falta de motivación, la complejidad teórica y la ausencia de hábitos de estudio sólidos, percibiendo el aprendizaje como una tarea monótona. 

- Justificación: La gamificación aumenta la retención de conocimientos y el compromiso. Al integrar mecánicas de RPG (juegos de rol), Dragonbyte convierte el progreso académico en recompensas tangibles para una mascota virtual, fomentando la disciplina mediante el juego.

- Breve descripción del dominio: El proyecto se sitúa en el sector EdTech (Tecnología Educativa), combinando un Sistema de Gestión de Aprendizaje (LMS) con elementos de videojuegos multijugador y gestión de mascotas virtuales.

## Objetivos

**Objetivo General**  
Desarrollar una plataforma web educativa gamificada que integre cursos de programación e inglés mediante mecánicas de videojuegos para mejorar la retención y los hábitos de estudio de los usuarios.

**Objetivos Específicos**  
- Implementar un sistema de gestión de usuarios con perfiles de jugador y progresión de niveles vinculada a cursos de programación. 

- Crear un entorno competitivo mediante tablas de clasificación, torneos y desafíos entre estudiantes para fomentar el aprendizaje social.

- Integrar una interfaz interactiva (Mapa de Misiones) para la navegación de contenidos de inglés y desarrollo de software.

- Diseñar un sistema de recompensas y estadísticas que permita al usuario monitorear su crecimiento técnico y sus hábitos diarios.  


## Alcance del Proyecto (Scope)

**Qué se va a desarrollar:**  
- Módulo de Autenticación y Registro de usuarios.
- Sistema de cursos (Lecciones de programación y tests de inglés).

**Qué NO se va a desarrollar en esta versión (fuera de alcance):**  
- Mapa interactivo de niveles para la selección de retos y actividades.
- Backend para la gestión de inventario de premios y niveles de experiencia (XP).

## Tecnologías y Herramientas (Tech Stack)

- **Backend**: Spring Boot 4.0.3, Java 21, Spring Data JPA, PostgreSQL/H2  
- **Frontend**: React.js 
- **Base de datos**: PostgreSQL en producción y entornos de prueba  
- **Otras herramientas**: Git, GitHub, Docker, Postman, etc.

## Integrantes del Equipo

| Nombre              | Rol principal              | Usuario GitHub     |
|---------------------|----------------------------|--------------------|
| [Nelzon Lozano]     | Líder / Backend            | @[RNLOZANO]        |
| [Salomé Alzate]     | Frontend Lead              | @[mariassalome]    |
| [Paulina Londoño]   | Backend / Base de datos    | @[01paulina]       |
| [Paola Molina]      | Full Stack                 | @[Pao-Molina]      |


## Diagrama de Clases del Dominio (v1)

![Diagrama de Dominio v1](./docs/postgres%20-%20postgres%20-%20public.png)  
*Diagrama inicial del modelo de dominio – versión 1. Se actualizará en futuras entregas.*


## Instrucciones de Instalación y Ejecución (para desarrolladores)

### 1. Prerrequisitos 
Tener instalados Java 21, Node.js (v18+) y PostgreSQL.

### 2. Clonar repositorio 
```bash 
git clone https://github.com/[usuario-lider]/[nombre-repo].git 
```
### 3. Configuración del Backend

Navegar a /backend.

Configurar el archivo application.properties con tus credenciales de base de datos.

Ejecutar ./mvnw spring-boot:run.

### 4. Configuración del Frontend

Navegar a /frontend.

Ejecutar npm install.

Ejecutar npm run dev.

### Acceso 

Abrir el navegador en http://localhost:5432

   