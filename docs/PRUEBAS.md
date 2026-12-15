# Registro de pruebas — GA7-220501096-AA2-EV02

## Pruebas unitarias automatizadas

| ID | Escenario | Resultado esperado |
|---|---|---|
| UT-01 | Datos completos y válidos | La validación devuelve `null`. |
| UT-02 | Torre vacía | Se informa que todos los campos son obligatorios. |
| UT-03 | Teléfono con letras | Se rechaza el teléfono. |
| UT-04 | Tipo de dispositivo no permitido | Se rechaza el tipo. |

Ejecutar con `mvn test`.

## Pruebas de integración manuales

| ID | Escenario | Resultado esperado |
|---|---|---|
| IT-01 | GET `/apartamentos` con base de datos disponible | Se muestra la lista de apartamentos. |
| IT-02 | POST con datos válidos | Se guardan apartamento y dispositivo y se redirige al listado. |
| IT-03 | POST con datos incompletos | Se vuelve al formulario con mensaje de validación. |
| IT-04 | Registro duplicado | Se informa que la vivienda o el serial ya existen. |
| IT-05 | Filtrar por texto o estado | La tabla muestra únicamente las filas coincidentes. |

Las pruebas de integración deben ejecutarse en el entorno local con MariaDB y Tomcat configurados. No se marcan como ejecutadas automáticamente en este paquete.
