# Los Pollos Hermanos

Aplicación de consola en Java para administrar almacenes, productos, vehículos y sucursales. Incluye una sección restringida para controlar las existencias de ESPECIAS y un registro de ventas.

## Requisitos

- JDK 25 o posterior. El punto de entrada `Main` usa la forma flexible de método `main` que admite Java 25.
- PowerShell (o una terminal compatible) para seguir los comandos de compilación de abajo.

El proyecto no utiliza Maven ni Gradle; se compila directamente con `javac`.

## Compilar y ejecutar

Ejecuta los comandos desde la carpeta raíz de este repositorio (`Los-Poyos-Hermanos`). La aplicación busca los archivos de persistencia en `src/persistence`, por lo que debe iniciarse desde esta carpeta.

```powershell
$sources = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force out | Out-Null
javac -d out $sources
java -cp out Main
```

Al elegir la opción de salida, los datos de la sesión se guardan en los CSV de `src/persistence`. Los cambios guardados sobrescriben esos archivos.

## Funciones

- **Almacenes y productos:** crear, consultar y eliminar almacenes; administrar productos y existencias; buscar productos por nombre.
- **Vehículos:** registrar, consultar, editar y eliminar vehículos tipo `Sprinter`, `SUV` y `Truck`, con sus atributos particulares.
- **Sucursales:** registrar, consultar, modificar y desactivar sucursales; consultar la suma de ingresos de las sucursales activas.
- **ESPECIAS:** ingresar desde el menú principal la clave `FR1NG` y validarla dos veces para consultar o ajustar kilogramos y administrar registros de ventas.
- **Persistencia:** carga y guardado de los datos en CSV mediante `FileReader`, `FileWriter` y `ApplicationFacade`.

## Organización

```text
src/
  application/       Coordinación de la aplicación y acceso a la sección secreta
  cli/               Menús y administradores de operaciones
  model/             Modelos de almacén, producto, vehículo, sucursal y ESPECIAS
  persistence/       Lectura, escritura y datos CSV de ejemplo
  util/              Lectura y presentación en consola
report/report.tex    Reporte del proyecto en LaTeX
videoExplicativo.txt Enlace al video explicativo
```

La clase principal es `Main`. La clase abstracta `Vehicle` se extiende mediante `Sprinter`, `SUV` y `Truck`, que implementan interfaces para sus capacidades. `ApplicationFacade` concentra la persistencia general y `SecretSectionProxy` controla el acceso al módulo reservado.

## Persistencia CSV

Los archivos de datos están en `src/persistence`:

| Archivo | Contenido |
| --- | --- |
| `vehicles.csv` | Vehículos y atributos por tipo |
| `warehouses.csv` | Almacenes y sus direcciones |
| `products.csv` | Datos descriptivos de productos |
| `inventory.csv` | Relación entre almacenes, productos y cantidades |
| `addresses.csv` | Direcciones de sucursales |
| `branches.csv` | Datos y estado de sucursales |
| `especias.csv` | Existencia en kilogramos |
| `sales.csv` | Fecha e importe de cada registro de venta |

Los campos se separan por comas; actualmente el lector no admite comas dentro de los valores. Conserva una copia de los CSV antes de ejecutar y guardar si necesitas mantener los datos de ejemplo originales.

## Limitaciones conocidas

- La lista de sucursales no se ordena alfabéticamente y no se valida que la zona/ciudad sea única.
- El historial de ventas se presenta en orden ascendente por fecha, no del más reciente al más antiguo; tampoco hay una operación para consultar el total acumulado.
- Los CSV se leen separando campos por comas, sin soporte para campos entrecomillados ni validación completa de filas malformadas.
- El diagrama UML y su archivo editable se encuentran en la carpeta `solution_design` del workspace del proyecto, fuera de este repositorio.

## Documentación y video

- [Reporte LaTeX](report/report.pdf)
- [Enlace al video explicativo](https://youtu.be/x2vxG_n0Dek)

El reporte incluye el análisis de requisitos, los conceptos de POO, los patrones Facade y Proxy, la persistencia y el estado observado de las funciones.
