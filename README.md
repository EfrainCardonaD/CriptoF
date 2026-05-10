# Mini Blockchain (Spring Boot)

Aplicacion demo con Java 17, Spring Boot, Thymeleaf, MySQL y Flyway.

## Requisitos
- Java 17
- Maven
- MySQL en local

## Configuracion
Edita `src/main/resources/application.properties` con tus credenciales.

Crea base de datos:

```sql
CREATE DATABASE mini_blockchain;
```

## Ejecutar
Desde la raiz del proyecto:

```bash
mvn spring-boot:run
```

Luego abre `http://localhost:8080`.

## Probar flujo
1. Agrega varios registros.
2. Pulsa "Verificar cadena".
3. Pulsa "Simular alteracion".
4. Verifica nuevamente.

