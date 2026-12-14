# Simulador de concesionario con hilos

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white) ![Concurrencia](https://img.shields.io/badge/concurrencia-Semaphore-blue)

Programa de consola en Java que simula un concesionario con **4 vehículos de prueba** y **9 clientes** que quieren probarlos a la vez. Cada cliente es un hilo, y un `Semaphore` controla que nunca haya más de 4 pruebas simultáneas.

Proyecto del ciclo de **Desarrollo de Aplicaciones Multiplataforma (DAM)**.

## Qué demuestra

- Creación y arranque de **hilos** extendiendo `Thread` y sobrescribiendo `run()`.
- Control de acceso a un **recurso compartido limitado** con `java.util.concurrent.Semaphore` (`acquire()` / `release()`).
- Liberación segura del recurso en un bloque `finally`, aunque el hilo se interrumpa.
- Simulación del tiempo de uso con `Thread.sleep()`.

## Cómo funciona

1. `Main` crea un semáforo con 4 permisos, uno por vehículo.
2. Lanza 9 clientes; a cada uno se le asigna un vehículo del 1 al 4 de forma cíclica.
3. Cada cliente pide permiso, prueba el vehículo 2 segundos y lo libera para el siguiente.

## Cómo ejecutarlo

Ábrelo con **NetBeans** (incluye `build.xml` de Ant) y pulsa Run, o desde la terminal:

```bash
javac -d out src/concesionario/*.java
java -cp out concesionario.Main
```

## Estructura

```
src/concesionario/
├── Main.java      # crea el semáforo y lanza los clientes
└── Cliente.java   # hilo que representa a un cliente
```
