# PracticaCastoresAlmacen
Resolucion de problematica de Almacen 

## IDEs Utilizados
* IntelliJ IDEA
* SQL Server Managment Studio 22

## Versiones de lenguajes
* Java 17
* Spring Boot 4.2.0 


## DBMS
* SQL Server 2022 Developer Edition (16.0.4265.3)

## Entregables adicionales

| Carpeta | Contenido |
|---|---|
| `SCRIPTS/ScriptsPracticaProductosVentas/` | Scripts del ejercicio de productos y ventas de la practica 'CONOCIMIENTO SQL' |
| `PreguntasDeJoins/` | Respuestas a las preguntas de JOINs del PDF de la práctica. 'CONOCIMIENTO SQL'|
| `DiagramaRelacional/` | Diagrama relacional de la base de datos de la prática 'EJERCICIO PRÁICO; BD'|


## Requisitos previos

- JDK 21
- SQL Server Managment Studio 22
- SQL Server (puerto 1433, TCP/IP habilitado)
- Variable de entorno `JAVA_HOME` configurada.
  Verificar con: `echo %JAVA_HOME%` y `java -version`.
  (Si no está definida, en la consola: `set JAVA_HOME={ruta}\jdk-21`)
- (opcional) IntelliJ IDEA

## Usuarios de Prueba

| Correo | Contraseña |
|---|---|
| emi@gmail.com | gatitos12 |
| ram@gmail.com | caballo1 |

# Lista de pasos

## 1 Clonar repositorio

```bash
git clone https://github.com/chrisherrera-dev/PracticaCastoresAlmacen.git
cd PracticaCastoresAlmacen
```

## 2 Crear la base de datos

1. Abrir SSMS y conectarse a la instancia de SQL Server.
2. Abrir el archivo SCRIPTS/ScriptPracticaDeAlmacen/ScriptAlmacen.sql
3. Ejecutarlo completo. Esto crea la base de datos 'CastoresPracticaAlmacen' y todas sus tablas ademas de los dos roles y dos usuarios.
4. Verificar que la base de datos y las tablas se ejecutaron de manera correcta.

> El proyecto usa `spring.jpa.hibernate.ddl-auto=none`, por lo que **Hibernate no crea las tablas**; el script es obligatorio.

### 3. Configurar la conexión a la BD

La URL de conexión ya está configurada en `src/main/resources/application.properties` (`localhost:1433`, base `CastoresPracticaAlmacen`). El usuario y la contraseña de SQL Server **no se escriben en ese archivo**: se leen de las variables de entorno `DB_USER` y `DB_PASSWORD`, que se definen en el paso siguiente. No es necesario editar ningún archivo.

## 4 Ejecutar aplicacion

Desde la raiz del proyecto ejecutar

**Windows (CMD):**
```cmd
set DB_USER=<usuario>
set DB_PASSWORD=<contraseña>
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
export DB_USER=<usuario>
export DB_PASSWORD=<contraseña>
./mvnw spring-boot:run
```
> **Importante:** es necesario definir las variables `DB_USER` y `DB_PASSWORD` en la misma consola donde se ejecuta la aplicación; de lo contrario, la aplicación no arrancará.

La primera vez descargará dependencias y puede tardar unos minutos. Windows puede pedir permiso de Firewall para Java: aceptar.

**Alternativa con IntelliJ:** abrir la carpeta del proyecto, esperar a que Maven descargue las dependencias, abrir la clase con `@SpringBootApplication` y presionar ▶ junto al método `main`.

> **Importante:** es necesario definir las variables `DB_USER` y `DB_PASSWORD`; de lo contrario, la aplicación no arrancará. En consola se definen en la misma ventana donde se ejecuta la app; en IntelliJ, en `Run > Edit Configurations > Environment variables`.

**Alternativa con IntelliJ:** abrir la carpeta del proyecto, esperar a que Maven descargue las dependencias y abrir la clase con `@SpringBootApplication`. Antes de ejecutar, ir a `Run > Edit Configurations > Modify options > Environment variables`
y escribir `DB_USER=<usuario>;DB_PASSWORD=<contraseña>`. presionar apply y ok. Luego presionar ▶ junto al método `main`.


## 5 Verificar que funciona

Abrir en el navegador: **http://localhost:8080/inicioSesion** y se vera la pantalla para iniciar Sesion (con algunos de los usuarios de prueba)

## Problemas comunes

| Problema | Solución |
|---|---|
| `Login failed for user` | Revisar usuario/contraseña en `application.properties` y que SQL Server permita autenticación mixta |
| `Connection refused` | Habilitar TCP/IP en SQL Server Configuration Manager y reiniciar el servicio |
| `Port 8080 already in use` | Cambiar con `server.port=8081` en `application.properties` |
| `JAVA_HOME environment variable is not defined correctly` | Configurar la variable de entorno apuntando al JDK de su equipo|

