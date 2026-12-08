<p align="center"><img src="./BE/docs/assets/images/pokemon-tcg.png" alt="Pokemon TCG"/></p>

# Pokémon TCG Online

Versión digital y multijugador del juego de cartas coleccionables Pokémon, desarrollada como trabajo práctico integrador de **Programación III** en la Tecnicatura Universitaria en Programación (UTN FRC).

El jugador recorre un mundo 2D, arma sus mazos con las 146 cartas del set XY1, compra sobres en una tienda y se enfrenta a otros jugadores en partidas en tiempo real con las reglas del TCG.

## Funcionalidades

- **Mundo explorable** en 2D desde el que se accede a cada sección.
- **Batallas en tiempo real** entre dos jugadores, con turnos, ataques, debilidades, resistencias y efectos especiales de cada carta.
- **Lobby multijugador** con creación de salas (públicas o con contraseña) y chat.
- **Constructor de mazos** con validación de las reglas del juego (60 cartas, máximo 4 copias por carta).
- **Pokeshop**: compra de sobres y cartas con monedas del juego; las monedas se pueden adquirir con MercadoPago.
- **Perfil** con estadísticas y colección de cartas.
- **Minijuego** de tragamonedas.
- **Multilenguaje**: español, inglés, italiano y portugués.

## Tecnologías

| Capa | Stack |
|---|---|
| Frontend | Angular 21 (standalone components, signals), TypeScript, Tailwind CSS, Three.js, GSAP, ngx-translate |
| Backend | Java 21, Spring Boot 4 (Web, Data JPA, Validation, WebSocket, Mail, Actuator), Lombok, ModelMapper |
| Tiempo real | WebSocket con STOMP + SockJS |
| Base de datos | MySQL 8 (H2 en memoria para tests) |
| Almacenamiento | MinIO (imágenes de cartas) |
| Integraciones | MercadoPago (pagos), Google Sign-In |
| Calidad | JUnit 5, Mockito, JaCoCo, Checkstyle, PMD, Karma + Jasmine |
| Infraestructura | Docker Compose, Swagger / OpenAPI |

El motor de juego está aislado de Spring y aplica patrones de diseño como **State** (fases del turno), **Strategy** (efectos de ataque por carta), **Chain of Responsibility** (resolución de ataques), **Observer** (eventos de partida) y **Adapter** (pasarela de pagos).

## Estructura

```
BE/   API REST + WebSocket (Spring Boot)
FE/   Aplicación web (Angular)
```

## Cómo ejecutarlo

Requisitos: Java 21, Node.js y Docker.

```bash
# Backend
cd BE
cp .env.example .env          # completar credenciales
cp src/main/resources/application-dev.properties.example src/main/resources/application-dev.properties
docker-compose up -d          # MySQL + MinIO
./mvnw spring-boot:run        # http://localhost:8080 (Swagger en /swagger-ui.html)

# Frontend
cd FE
npm install
npm start                     # http://localhost:4200
```
