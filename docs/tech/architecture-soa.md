# Arquitectura SOA para Sistema de Gestión de Pagos

## Descripción
La arquitectura SOA propuesta para el sistema de gestión de pagos se basa en el patrón de microservicios. Cada microservicio se encarga de una funcionalidad específica del sistema, lo que permite la escalabilidad, mantener la cohesión y el acoplamiento bajo, y permite la evolución independiente de los servicios.

## Componentes
- **PaymentService**: Servicio principal encargado del procesamiento de pagos.
- **ExternalServiceClient**: Cliente HTTP que se comunica con otro servicio externo.

## Patrón de Microservicios
El patrón de microservicios se aplica para permitir la integración de múltiples servicios de manera eficiente y segura.

## Configuración de Resiliencia y Manejo de Fallos
Se utiliza la librería Resilience4j para la configuración de resiliencia y manejo de fallos en la comunicación entre microservicios.