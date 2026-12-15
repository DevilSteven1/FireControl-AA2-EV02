# FireControl.app — GA7-220501096-AA2-EV02

Módulo web de registro de viviendas/apartamentos y dispositivos de detección de incendios. Esta versión conserva el frontend HTML/CSS/JavaScript de FireControl.app y añade procesamiento en servidor mediante Java Servlets y JSP.

## Alcance implementado

- Formulario JSP para registrar torre, número de apartamento, residente, teléfono y dispositivo.
- Servlet `ApartamentoServlet` con `doGet()` para consultar y `doPost()` para registrar.
- Validación de campos en Java antes de acceder a la base de datos.
- Persistencia transaccional en MariaDB: inserta el apartamento y su dispositivo asociado.
- Vista JSP de monitoreo que muestra los registros recuperados desde la base de datos.
- Búsqueda y filtro por estado en la tabla.
- Pruebas unitarias para las reglas de validación.
- Proyecto Maven empaquetado como WAR para Apache Tomcat 10.1 o superior compatible con Jakarta Servlet 6.

> El módulo implementa el registro y consulta de viviendas y dispositivos. No representa una conexión física con sensores ni una detección de incendios en tiempo real; esos procesos pertenecen a una integración posterior con hardware o servicios de monitoreo.

## Tecnologías

- Java 17
- Jakarta Servlet 6.0
- JSP y JSTL 3
- HTML5, CSS3 y JavaScript
- Apache Maven
- Apache Tomcat 10.1+
- MariaDB
- Git

## Requisitos previos

1. JDK 17 o superior.
2. Apache Maven 3.8 o superior.
3. Apache Tomcat 10.1 o superior.
4. MariaDB Server en ejecución.

## Configuración de la base de datos

Desde una terminal, ejecutar el script incluido:

```bash
mariadb -u root -p < database/firecontrol_ev02.sql
```

El script crea `firecontrol_db` y las tablas `apartamento` y `dispositivo` si todavía no existen. Se conservan las entidades principales del modelo relacional de FireControl.app; se agregan `nombre_residente` y `telefono_residente` a `apartamento` para almacenar los campos del formulario que ya existía en el frontend.

Si la instalación local usa otro usuario, contraseña o puerto, configurar estas variables de entorno antes de iniciar Tomcat:

```bash
export FIRECONTROL_DB_URL='jdbc:mariadb://localhost:3306/firecontrol_db'
export FIRECONTROL_DB_USER='root'
export FIRECONTROL_DB_PASSWORD='TU_CLAVE_MARIADB'
```

No se incluye ninguna contraseña real en el repositorio.

## Compilar y ejecutar pruebas

Desde la carpeta raíz del proyecto:

```bash
mvn clean test package
```

El archivo generado será `target/FireControl.war`.

Copiarlo al directorio `webapps` de Tomcat:

```bash
cp target/FireControl.war "$CATALINA_HOME/webapps/"
```

Iniciar Tomcat según la instalación local y abrir:

```text
http://localhost:8080/FireControl/
```

El módulo de monitoreo está disponible en:

```text
http://localhost:8080/FireControl/apartamentos
```

## Pruebas funcionales sugeridas

1. Abrir el formulario desde el botón **Registrar vivienda**.
2. Enviar el formulario con todos los campos completos y verificar la redirección al monitoreo.
3. Comprobar que la vivienda y el dispositivo aparezcan en la tabla.
4. Intentar enviar campos obligatorios vacíos y comprobar la validación del navegador/servidor.
5. Intentar registrar de nuevo la misma torre y número o el mismo serial; debe mostrarse un mensaje de duplicado.
6. Probar la búsqueda y el filtro por estado de la tabla.
7. Consultar la base de datos para verificar la relación entre `apartamento` y `dispositivo`.

Las pruebas unitarias de `ApartamentoValidator` se ejecutan con Maven mediante `mvn test`. Las pruebas de integración requieren que MariaDB y Tomcat estén configurados localmente.

## Estructura principal

```text
FireControl/
├── database/
│   └── firecontrol_ev02.sql
├── src/
│   ├── main/
│   │   ├── java/com/firecontrol/
│   │   │   ├── config/DatabaseConnection.java
│   │   │   ├── dao/ApartamentoDAO.java
│   │   │   ├── model/Apartamento.java
│   │   │   ├── servlet/ApartamentoServlet.java
│   │   │   └── validation/ApartamentoValidator.java
│   │   └── webapp/
│   │       ├── WEB-INF/views/
│   │       ├── css/
│   │       ├── js/
│   │       └── páginas HTML existentes
│   └── test/java/com/firecontrol/validation/
├── pom.xml
└── README.md
```

## Versionamiento Git y repositorio remoto

El proyecto se inicializa como repositorio Git local. Para vincularlo con un repositorio remoto propio en GitHub:

```bash
git remote add origin https://github.com/USUARIO/REPOSITORIO.git
git branch -M main
git push -u origin main
```

Después de crear el repositorio remoto, reemplazar el texto de `ENLACE_REPOSITORIO.txt` por la URL real. No se ha inventado una dirección de GitHub.
