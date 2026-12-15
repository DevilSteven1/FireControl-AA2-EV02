# Resultados de verificación técnica del paquete

Fecha de preparación: 14 de diciembre de 2026.

## Verificaciones realizadas en el entorno de preparación

| Verificación | Resultado | Alcance |
|---|---|---|
| Lectura de `pom.xml` y `web.xml` como XML | Correcta | Se comprobó que ambos archivos tienen estructura XML válida. |
| Compilación de `Apartamento` y `ApartamentoValidator` | Correcta | Compilación con JDK 21 disponible en el entorno de preparación. |
| Prueba de validación con datos completos | Correcta | La clase acepta un registro válido. |
| Prueba de validación con teléfono no numérico | Correcta | La clase rechaza el teléfono inválido. |
| Compilación sintáctica de las clases Java principales | Correcta | Se comprobó con stubs mínimos de la API Servlet; no reemplaza la compilación real de Maven. |

## Verificaciones pendientes en el entorno de ejecución

No se ejecutó una compilación Maven completa ni una prueba de integración contra MariaDB/Tomcat en este entorno porque Maven, Tomcat y MariaDB no están instalados aquí. Para completar la prueba funcional se deben ejecutar los pasos de `README.md`, especialmente `mvn clean test package`, desplegar el WAR en Tomcat y probar el formulario con MariaDB activa.

No se debe presentar una prueba de integración como exitosa hasta ejecutarla en ese entorno.
