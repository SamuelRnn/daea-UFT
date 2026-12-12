# UFT - Sistema de negocio para Un finde tranqui

## Importar en Spring Tool Suite
1. Descomprimir el ZIP.
2. `File > Import > Maven > Existing Maven Projects`.
3. Seleccionar la carpeta `UFT` (donde se encuentra `pom.xml`).
4. Esperar la actualización de dependencias.
5. Abrir `src/main/resources/application.properties` y cambiar `spring.datasource.password`.
6. Crear la base `bdunfindetranqui` ejecutando los scripts SQL del equipo antes de iniciar la aplicación.

## Pendientes
- **Login:** `POST /login` es un mock, no valida usuario ni clave y redirige directo al menú. Falta autenticación real (por ejemplo Spring Security con la tabla de empleados/roles) y proteger las rutas.
- **Logout:** `GET /logout` solo redirige; no hay sesión que cerrar.
- **Compras y ventas:** las vistas de listar, registrar y detalle (`/compra/*`, `/venta/*`) muestran datos de ejemplo. Falta conectarlas a entidades, repositorios, servicios y controladores reales.
