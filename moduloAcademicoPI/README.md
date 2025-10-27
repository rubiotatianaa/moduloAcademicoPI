
Documentación del Proyecto — Módulo Académico (Spring Boot)

1. Introducción

El presente proyecto tiene como objetivo la creación de una aplicación web académica que permite gestionar la información relacionada con estudiantes, materias, grupos, matrículas y notas. Para el desarrollo del backend se utilizó Spring Boot (Java), el cual se encargó de construir la base de datos y proveer los servicios necesarios para la interacción con el frontend.



La base de datos es una parte fundamental del sistema, ya que alberga toda la información relacionada con los usuarios y estudiantes. Su correcta estructuración y conexión garantizan el funcionamiento eficiente del sitio web.

2. Arquitectura y Tecnologías Utilizadas

El proyecto se construyó bajo una arquitectura por capas, lo que permitió una separación clara de responsabilidades y una mayor mantenibilidad del código. Las principales tecnologías utilizadas fueron:

- Backend: Spring Boot (Java)

- Base de datos: MySQL (gestionada mediante PHPMyAdmin)

- Frontend: React (con conexión al backend en Java)

- Intermediario / Procesamiento adicional: Python (conectado tanto al frontend como a la base de datos)

- Pruebas y consumo de servicios: Postman

3. Modelo de Datos

La base de datos está compuesta por seis tablas principales:



1. Usuario – Contiene la información general de los usuarios del sistema.

2. Estudiante – Almacena los datos personales y académicos de los estudiantes.

3. Nota – Guarda los registros de las calificaciones por materia.

4. Matrícula – Relaciona al estudiante con las materias en las que está inscrito.

5. Materia – Define las asignaturas disponibles en el sistema.

6. Grupo – Permite organizar a los estudiantes por clases o cursos.



Estas tablas se encuentran relacionadas entre sí, permitiendo que la información sea más personalizada y completa.

4. Módulo Desarrollado: Notas

Nuestro equipo se encargó específicamente del módulo de notas, encargado de gestionar las calificaciones de los estudiantes y su relación con las demás entidades del sistema (estudiantes, materias, matrículas y grupos). Este módulo permite registrar, consultar, actualizar y eliminar notas, garantizando la correcta asociación con cada estudiante y materia correspondiente.

4.1 Estructura del Módulo

Para su desarrollo se implementó el modelo por capas, dividiendo las responsabilidades del código en distintas secciones que facilitan la organización, mantenimiento y escalabilidad del sistema:

Modelos: Contiene las entidades que representan las tablas de la base de datos, como la entidad Nota. Estas entidades están mapeadas con anotaciones de JPA como @Entity, @Table, @Id, @ManyToOne, etc.

Repositorios: Incluye las interfaces que extienden de JpaRepository, las cuales permiten realizar las operaciones CRUD sin necesidad de consultas SQL manuales.

Servicios: Implementa la lógica de negocio, validaciones y flujo de información entre controladores y repositorios.

Controladores: Expone los endpoints REST para interactuar con el frontend (GET, POST, PUT, DELETE).

4.2 DTOs (Data Transfer Objects)

Se implementaron DTOs para transferir datos de manera controlada entre las capas del backend y el frontend, evitando exponer directamente las entidades y asegurando que solo se envíe la información necesaria.

4.3 Mappers

Los mappers son clases que convierten datos entre entidades y DTOs, utilizando librerías como MapStruct. Esto permite mantener un intercambio de información más limpio y menos propenso a errores manuales.

4.4 Helpers o Utilidades

Incluyen funciones comunes utilizadas en diferentes partes del módulo, como formatear datos, validar campos o generar respuestas estandarizadas. Estas ayudan a mantener el código limpio y organizado.

4.5 Pruebas y Verificación

Para comprobar el correcto funcionamiento del módulo de notas, se realizaron pruebas exhaustivas con Postman, enviando solicitudes a los endpoints configurados (GET, POST, PUT y DELETE) para verificar el flujo completo de los datos.

5. Conexión del Sistema

El flujo de conexión general del proyecto es el siguiente:



Spring Boot (Java) → gestiona la base de datos y expone los servicios REST

Frontend (React) → consume los endpoints del backend

Python → se conecta tanto con el frontend como con la base de datos para procesamiento adicional

MySQL / PHPMyAdmin → almacena y administra los datos del sistema



De esta forma, todos los componentes se encuentran correctamente integrados, permitiendo la comunicación fluida entre las distintas partes del sistema.

6. Retos y Aprendizajes

Durante el desarrollo del proyecto se presentaron diversos desafíos, especialmente relacionados con errores de sintaxis, configuraciones y conexiones entre capas. A pesar de la frustración inicial, mediante la revisión constante del código y la colaboración entre los miembros del equipo, se lograron superar los obstáculos. Cada integrante asumió una parte del trabajo, garantizando una distribución equitativa y un aprendizaje integral del proceso.

7. Conclusión

El desarrollo de este proyecto permitió comprender de manera práctica el funcionamiento de una arquitectura por capas con Spring Boot, así como la importancia de la conexión entre backend, frontend y base de datos. Además, el trabajo en equipo y el uso de herramientas como Postman y PHPMyAdmin facilitaron la depuración y validación de los datos. Finalmente, la integración completa del sistema refleja un flujo de información sólido y eficiente entre todos los componentes.



No se ha seleccionado ningún archivoNo se ha seleccionado ningún archivo
