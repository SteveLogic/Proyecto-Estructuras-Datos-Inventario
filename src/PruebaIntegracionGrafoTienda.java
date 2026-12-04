
public class PruebaIntegracionGrafoTienda {

    public static void main(String[] args) {

        // Prueba 1: ubicación predeterminada
        Tienda tienda = new Tienda();

        verificar(
                tienda.getUbicacion().equals("San Jose"),
                "Ubicación predeterminada"
        );

        // Prueba 2: ubicación específica
        Tienda tienda2 = new Tienda("Heredia");

        verificar(
                tienda2.getUbicacion().equals("Heredia"),
                "Ubicación específica"
        );

        // Prueba 3: espacios externos
        Tienda tienda3 = new Tienda("  Cartago  ");

        verificar(
                tienda3.getUbicacion().equals("Cartago"),
                "Ubicación con espacios externos"
        );

        // Prueba 4: ubicación vacía
        verificarExcepcion(
                () -> new Tienda(""),
                "Ubicación vacía"
        );

        // Prueba 5: ubicación con solo espacios
        verificarExcepcion(
                () -> new Tienda("   "),
                "Ubicación con solo espacios"
        );

        // Prueba 6: ubicación nula
        verificarExcepcion(
                () -> new Tienda(null),
                "Ubicación nula"
        );

        // Prueba 7: inicialización del inventario
        verificar(
                tienda.getInventario() != null,
                "Inicialización del inventario"
        );

        // Prueba 8: inicialización de la cola
        verificar(
                tienda.getColaClientes() != null
                        && tienda.verSiguienteCliente() == null,
                "Inicialización de la cola vacía"
        );

        // Prueba 9: inicialización del grafo
        verificar(
                tienda.getGrafo() != null,
                "Inicialización del grafo"
        );

        // Prueba 10: registro de ubicación predeterminada
        verificar(
                tienda.getGrafo().existeUbicacion("San Jose"),
                "Registro de ubicación predeterminada"
        );

        // Prueba 11: registro de ubicación específica
        verificar(
                tienda2.getGrafo().existeUbicacion("Heredia"),
                "Registro de ubicación específica"
        );

        // Prueba 12: ruta hacia la misma ubicación
        verificar(
                tienda.getGrafo().existeRuta("San Jose", "San Jose"),
                "Ruta hacia la misma ubicación"
        );

        // Prueba 13: acceso a la misma instancia
        Grafo grafo = tienda.getGrafo();

        verificar(
                grafo == tienda.getGrafo(),
                "Acceso a la misma instancia del grafo"
        );

        // Prueba 14: agregar conexión mediante el getter
        grafo.agregarArista("San Jose", "Escazu", 8);

        verificar(
                tienda.getGrafo().existeRuta("San Jose", "Escazu"),
                "Conexión disponible en Tienda"
        );

        // Prueba 15: grafos independientes
        verificar(
                tienda.getGrafo() != tienda2.getGrafo()
                        && !tienda2.getGrafo().existeUbicacion("Escazu"),
                "Grafos independientes entre tiendas"
        );

        System.out.println(
                "\nTodas las pruebas de integración entre Grafo y Tienda fueron exitosas."
        );
    }

    // Verifica que se cumpla una condición
    private static void verificar(boolean condicion, String descripcion) {

        if (!condicion) {
            throw new AssertionError("Error: " + descripcion);
        }

        System.out.println("OK: " + descripcion);
    }

    // Verifica que se genere la excepción esperada
    private static void verificarExcepcion(
            Runnable operacion, String descripcion) {

        try {
            operacion.run();
        } catch (IllegalArgumentException e) {
            System.out.println("OK: " + descripcion);
            return;
        }

        throw new AssertionError(
                "No se generó la excepción esperada: " + descripcion
        );
    }
}
