# Proyecto de Gestión de Inventarios

Proyecto desarrollado para el curso **Estructuras de Datos (SOFT-10)** de la Universidad CENFOTEC, correspondiente a la entrega final del periodo C3-2026.

## Descripción

Aplicación de consola desarrollada en Java que simula un sistema de ventas, gestión de inventario y entrega de pedidos. Integra estructuras de datos dinámicas para administrar productos, carritos de compra, clientes por prioridad y rutas óptimas de entrega.

## Estructuras de datos utilizadas

| Estructura | Implementación | Propósito |
| --- | --- | --- |
| Árbol binario de búsqueda | `ArbolProductos`, `NodoArbolProducto` | Organizar el inventario por nombre; insertar, buscar, eliminar y recorrer productos. |
| Lista enlazada simple | `ListaProductos`, `NodoProducto` | Almacenar los productos del carrito y calcular el costo de la compra. |
| Cola de prioridad | `ColaClientes`, `NodoCliente` | Administrar los clientes pendientes de atención. |
| Grafo ponderado no dirigido | `Grafo`, `Arista`, `Vertice` | Representar ubicaciones y conexiones con distancias simétricas. |

La cola atiende primero a los clientes Premium (3), luego a los Afiliados (2) y finalmente a los Básicos (1). Los clientes de igual prioridad conservan su orden de llegada (FIFO).

El grafo utiliza listas de adyacencia y el algoritmo de Dijkstra para calcular el camino más corto y su distancia total. La implementación parte del ejemplo proporcionado por el docente, adaptado al proyecto y a Java 17.

## Clases principales

- `Producto`: representa los productos del inventario.
- `Cliente`: almacena los datos del cliente, su prioridad, ubicación y carrito.
- `Tienda`: integra el inventario, la cola de clientes, la ubicación de la tienda y el grafo de entregas.
- `Main`: contiene el punto de entrada, el menú y la presentación de facturas y rutas.

## Menú principal

1. Agregar producto al inventario.
2. Registrar cliente y realizar compra.
3. Mostrar inventario.
4. Mostrar cola de clientes.
5. Atender siguiente cliente.
6. Agregar ubicación al mapa.
7. Agregar conexión entre ubicaciones.
8. Mostrar mapa de ubicaciones.
9. Salir.

## Gestión de pedidos y entregas

Al agregar productos al carrito se descuentan las unidades disponibles en el inventario. Al encolar al cliente, su ubicación se registra automáticamente en el grafo si todavía no existe.

Antes de atender al siguiente cliente se verifica que exista una ruta desde la tienda hasta su ubicación. Si no existe, el cliente permanece en la cola, conserva su prioridad y los productos de su pedido permanecen reservados. Se puede agregar la conexión faltante mediante la opción 7 y volver a intentar la atención.

Cuando la entrega es posible, la opción 5 retira al cliente de la cola y muestra su información, factura, ruta óptima y distancia total.

## Mapa inicial

La tienda se encuentra en `San Jose`. El programa inicia con cinco ubicaciones y siete conexiones bidireccionales. Las distancias son ficticias y se expresan en kilómetros.

| Origen | Destino | Distancia (km) |
| --- | --- | ---: |
| San Jose | Escazu | 8 |
| San Jose | Heredia | 15 |
| Escazu | Heredia | 12 |
| Escazu | Santa Ana | 5 |
| San Jose | Santa Ana | 20 |
| Heredia | Alajuela | 10 |
| San Jose | Alajuela | 22 |

Por ejemplo, para un pedido con destino a `Santa Ana`, Dijkstra selecciona:

```text
San Jose -> Escazu -> Santa Ana
Distancia total: 13 km
```

Esta ruta es menor que la conexión directa de 20 km.

Los nombres de las ubicaciones ignoran mayúsculas, minúsculas y espacios externos, pero distinguen tildes. No se permiten conexiones duplicadas, conexiones consigo mismas ni distancias no positivas. Se utilizan distancias enteras y los caminos de costo igual o superior a `Integer.MAX_VALUE` no son representables.

## Requisitos y ejecución

- JDK 17 o superior.
- Terminal o IDE compatible con Java.
- No requiere dependencias externas.

Desde la carpeta raíz del proyecto, compilar y ejecutar:

```powershell
javac --release 17 -encoding UTF-8 -d out src/*.java
java -cp out Main
```

También se puede ejecutar directamente la clase `Main.java` desde un IDE.

Los datos se almacenan en memoria durante la ejecución. Al reiniciar el programa, se restablece el mapa inicial y se pierde el inventario, los clientes y las conexiones agregadas durante la sesión anterior.

## Pruebas

El proyecto contiene 11 clases de prueba:

- `PruebaArbolProductos.java`
- `PruebaColaClientes.java`
- `PruebaGrafo.java`
- `PruebaIntegracionGrafoTienda.java`
- `PruebaMetodosAuxiliaresGrafo.java`
- `PruebaRegistroUbicacionCliente.java`
- `PruebaTienda.java`
- `PruebaUbicacionCliente.java`
- `PruebaValidacionRutaCliente.java`
- `PruebaValidacionesDijkstra.java`
- `PruebaValidacionesGrafo.java`

Estas pruebas incluyen verificaciones automáticas y visuales del inventario, la cola de prioridad, los carritos, la facturación, el grafo, Dijkstra y la integración de las estructuras. También se realizaron pruebas funcionales desde el menú principal.

Para ejecutar las clases de prueba después de compilar, desde PowerShell:

```powershell
Get-ChildItem .\src\Prueba*.java | ForEach-Object {
    Write-Host "`n===== $($_.BaseName) ====="
    java -cp out $_.BaseName
    if ($LASTEXITCODE -ne 0) {
        throw "Error en $($_.BaseName)"
    }
}
```

## Contribuciones

**Desarrollo e integración de la entrega final:**

- MONICA LUCIA ALVARADO QUIROS
- STEVEN GEOVANNY LORIA SEGURA


## Curso

- **Universidad:** CENFOTEC
- **Curso:** Estructuras de Datos
- **Código:** SOFT-10
- **Sección:** SCV3
- **Periodo:** C3-2026
- **Docente:** Romario Salas Cerdas
