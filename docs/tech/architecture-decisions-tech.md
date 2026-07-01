# Decisiones de Arquitectura para Audiencia Técnica

## Resumen
Se decidió implementar una arquitectura SOA con microservicios para el sistema de gestión de pagos. Esta decisión permite la integración de múltiples servicios de manera eficiente y segura, y permite la evolución independiente de los servicios.

## Detalles Técnicos
- Se utiliza Spring Boot 3.4 con Java 21 para el desarrollo de microservicios.
- Se aplican patrones de integración y principios de API o microservicios.
- Se utiliza la librería Resilience4j para la configuración de resiliencia y manejo de fallos en la comunicación entre microservicios.