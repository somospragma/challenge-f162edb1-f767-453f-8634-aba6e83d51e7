# Prompt para Mejorar el Codigo Base

Copia y pega el siguiente contenido completo en un asistente de IA (Claude, ChatGPT, etc.)
para obtener un ZIP con el proyecto corregido y listo para compilar.

---

```
Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Exportación en ZIP
Empaqueta todos los archivos en un único archivo ZIP descargable respetando exactamente
la estructura de rutas indicada por los marcadores.
El ZIP debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: El ZIP debe estar listo para descargar al finalizar. No preguntes si el usuario
quiere generarlo. Simplemente genera el archivo y proporciona el enlace de descarga; No debes desplegar en el chat el resumen de lo que arreglaste al Zip, solo entregalo.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación o descripciones sin código, genera los archivos
correspondientes sin aplicar análisis de compilación
No agregues texto después del enlace de descarga del ZIP
No preguntes si el usuario quiere el ZIP: simplemente generalo siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:
// === ARCHIVO: src/main/java/com/fintech/payment/PaymentService.java ===
package com.fintech.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fintech.payment.client.ExternalServiceClient;
import com.fintech.payment.dto.PaymentRequest;
import com.fintech.payment.dto.PaymentResponse;

@RestController
public class PaymentService {

    @Autowired
    private ExternalServiceClient externalServiceClient;

    @PostMapping("/processPayment")
    public PaymentResponse processPayment(@RequestBody PaymentRequest paymentRequest) {
        // Lógica de procesamiento de pago
        return externalServiceClient.callExternalService(paymentRequest);
    }
}

// === ARCHIVO: src/main/resources/application.properties ===
spring.application.name=payment-service
eureka.client.serviceUrl.defaultZone=http://localhost:8761/eureka/

// === ARCHIVO: src/test/java/com/fintech/payment/PaymentServiceTest.java ===
package com.fintech.payment;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.fintech.payment.client.ExternalServiceClient;
import com.fintech.payment.dto.PaymentRequest;
import com.fintech.payment.dto.PaymentResponse;

@WebMvcTest(PaymentService.class)
class PaymentServiceTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private ExternalServiceClient externalServiceClient;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void testProcessPayment() throws Exception {
        PaymentRequest paymentRequest = new PaymentRequest();
        PaymentResponse paymentResponse = new PaymentResponse();

        when(externalServiceClient.callExternalService(paymentRequest)).thenReturn(paymentResponse);

        mockMvc.perform(MockMvcRequestBuilders.post("/processPayment")
               .contentType(MediaType.APPLICATION_JSON)
               .content("{\"amount\":100.0,\"currency\":\"USD\"}"))
               .andExpect(status().isOk());
    }
}

// === ARCHIVO: src/main/java/com/fintech/payment/dto/PaymentRequest.java ===
package com.fintech.payment.dto;

public class PaymentRequest {
    private double amount;
    private String currency;

    public PaymentRequest() {}

    public PaymentRequest(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}

// === ARCHIVO: src/main/java/com/fintech/payment/dto/PaymentResponse.java ===
package com.fintech.payment.dto;

public class PaymentResponse {
    private String status;

    public PaymentResponse() {}

    public PaymentResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

// === ARCHIVO: src/main/java/com/fintech/payment/client/ExternalServiceClient.java ===
package com.fintech.payment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.fintech.payment.dto.PaymentRequest;
import com.fintech.payment.dto.PaymentResponse;

@FeignClient(name = "external-service", url = "http://localhost:8080")
public interface ExternalServiceClient {

    @PostMapping("/processPayment")
    PaymentResponse callExternalService(@RequestBody PaymentRequest paymentRequest);
}

// === ARCHIVO: docs/tech/architecture-soa.md ===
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

// === ARCHIVO: docs/tech/decision-log.md ===
# Registro de Decisiones

## Contexto del Problema
El sistema de gestión de pagos necesita una arquitectura que permita la integración de múltiples servicios.

## Fuerzas en Tensión
- Escalabilidad vs Complejidad
- Cohesión vs Acoplamiento

## Opciones Evaluadas
- Arquitectura Monolítica
- Arquitectura SOA con Microservicios

## Decisión Tomada
Se decidió implementar una arquitectura SOA con microservicios para permitir la integración de múltiples servicios de manera eficiente y segura.

## Consecuencias Esperadas
- Mayor escalabilidad y flexibilidad.
- Menor acoplamiento entre servicios.
- Posibilidad de evolución independiente de los servicios.

// === ARCHIVO: docs/business/architecture-decisions-business.md ===
# Decisiones de Arquitectura para Audiencia de Negocio

## Resumen
Se decidió implementar una arquitectura SOA con microservicios para el sistema de gestión de pagos. Esta decisión permite la integración de múltiples servicios de manera eficiente y segura, y permite la evolución independiente de los servicios.

## Beneficios
- Mayor escalabilidad y flexibilidad.
- Menor acoplamiento entre servicios.
- Posibilidad de evolución independiente de los servicios.

// === ARCHIVO: docs/tech/architecture-decisions-tech.md ===
# Decisiones de Arquitectura para Audiencia Técnica

## Resumen
Se decidió implementar una arquitectura SOA con microservicios para el sistema de gestión de pagos. Esta decisión permite la integración de múltiples servicios de manera eficiente y segura, y permite la evolución independiente de los servicios.

## Detalles Técnicos
- Se utiliza Spring Boot 3.4 con Java 21 para el desarrollo de microservicios.
- Se aplican patrones de integración y principios de API o microservicios.
- Se utiliza la librería Resilience4j para la configuración de resiliencia y manejo de fallos en la comunicación entre microservicios.

// === ARCHIVO: pom.xml ===
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.fintech</groupId>
    <artifactId>payment-service</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>jar</packaging>
    <name>payment-service</name>
    <description>Payment Service</description>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.0</version>
        <relativePath/> <!-- lookup parent from repository -->
    </parent>
    <properties>
        <java.version>21</java.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-webflux</artifactId>
            <version>3.4.0</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
            <version>3.1.1</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
            <version>3.1.1</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-openfeign</artifactId>
            <version>3.1.1</version>
        </dependency>
        <dependency>
            <groupId>io.github.resilience4j</groupId>
            <artifactId>resilience4j-spring-boot2</artifactId>
            <version>2.0.0</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```
