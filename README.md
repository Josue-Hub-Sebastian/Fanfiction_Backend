# Foro de Historias – Backend 

Hola :D

El proyecto que tienes ahora presente es un **foro para compartir historias**.
La idea original nació inspirada en foros que ya existen en internet y en cómo funcionan.
Durante el desarrollo la idea fue cambiando un poco, y terminó convirtiéndose más en **una especie de biblioteca digital**, donde cualquier usuario puede subir y compartir distintos tipos de historias o contenido.

Este repositorio contiene **solo la parte del backend**.
El **frontend se los dejo a ustedes amigos**.

---

## Tecnologías utilizadas

**Lenguaje**

* Java

**Framework**

* Spring Boot (arquitectura de microservicios)

**Bases de datos**

* MongoDB
* MySQL

**Comunicación**

* APIs REST mediante endpoints

---

## Arquitectura del sistema

El sistema está construido con una arquitectura de **microservicios**.

**Frontend**

* Angular

**Backend**

* Spring Boot Microservices

### Servicios

* Eureka Server (registro de servicios)
* API Gateway (puerta de entrada a los microservicios)
* User Service (gestión de usuarios)
* Comment Service (gestión de comentarios)
* History Service (historial de actividad)
* Search Service (búsqueda de contenido)

### Bases de datos

* MySQL → información estructurada de usuarios
* MongoDB → historial y datos más flexibles

---

## Notas

* Los servicios se comunican entre sí mediante **endpoints REST**.
* Cada microservicio es independiente y puede ejecutarse por separado.
* El sistema usa **Eureka para descubrimiento de servicios** y un **API Gateway para centralizar las peticiones**.

---

Si quieres usar el proyecto, mejorar algo o construir el frontend, adelante amigos

---

Orden de ejecucion:

1.-Eureka-Server
2.- Apigateway
3.-user-service
4.-(de aqui en adelante ejecutar los proyectos restantes en el orden que tu prefieras)



