# SatPulse

Plataforma open source para recopilar y analizar observaciones de radio satelital de SatNOGS.

## Estado

Proyecto en desarrollo. El primer componente planificado es `satpulse-ingestor`, un servicio Java con Spring Boot que consultara la API de SatNOGS y publicara observaciones para su procesamiento.

## Estructura

- `satpulse-ingestor`: servicio inicial de ingesta en Java y Spring Boot.
- `observation-normalizer`: futuro componente para validar y normalizar observaciones.
- `signal-analyzer`: futuro analizador de señales en Python.
- `query-api`: futura API para consultar observaciones procesadas.
- `deploy`: recursos para ejecutar y observar los servicios localmente.

## Requisitos

- Java 21
- Maven 3.9 o posterior
- Docker Desktop (cuando se incorpore Redpanda/Kafka)

## Compilar y ejecutar pruebas

Desde el directorio `satpulse-ingestor`:

```bash
mvn test
```

## Datos

La primera fuente prevista es la [API de SatNOGS Network](https://network.satnogs.org/api/). Este proyecto es independiente de SatNOGS y no está afiliado al proyecto.