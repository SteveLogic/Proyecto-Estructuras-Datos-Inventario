
public class PruebaMetodosAuxiliaresGrafo {

    public static void main(String[] args) {

        Grafo grafo = new Grafo();

        grafo.agregarArista("San Jose", "Escazu", 8);
        grafo.agregarArista("Escazu", "Santa Ana", 5);
        grafo.agregarVertice("Cartago");

        // Prueba 1: Ubicación existente
        if (!grafo.existeUbicacion("San Jose")) {
            throw new AssertionError("No se reconoció la ubicación.");
        }
        System.out.println("OK: Ubicación existente.");

        // Prueba 2: Normalización de ubicación existente
        if (!grafo.existeUbicacion("  SAN JOSE  ")) {
            throw new AssertionError("No se normalizó la ubicación.");
        }
        System.out.println("OK: Normalización de ubicación existente.");

        // Prueba 3: Ubicación inexistente
        if (grafo.existeUbicacion("Heredia")) {
            throw new AssertionError("Se reconoció una ubicación inexistente.");
        }
        System.out.println("OK: Ubicación inexistente.");

        // Prueba 4: Obtener nombre original de la ubicación
        if (!grafo.obtenerUbicacion("  ESCAZU  ").equals("Escazu")) {
            throw new AssertionError("No se obtuvo el nombre original.");
        }
        System.out.println("OK: Obtención del nombre original.");

        // Prueba 5: Obtener ubicación inexistente
        try {
            grafo.obtenerUbicacion("Heredia");
            throw new AssertionError("No se rechazó la ubicación inexistente.");
        } catch (IllegalArgumentException e) {
            System.out.println("OK: Rechazo de ubicación inexistente.");
        }

        // Prueba 6: Ruta existente
        if (!grafo.existeRuta("San Jose", "Santa Ana")) {
            throw new AssertionError("No se reconoció la ruta existente.");
        }
        System.out.println("OK: Ruta existente.");

        // Prueba 7: Ruta bidireccional
        if (!grafo.existeRuta("Santa Ana", "San Jose")) {
            throw new AssertionError("No se reconoció la ruta inversa.");
        }
        System.out.println("OK: Ruta bidireccional.");

        // Prueba 8: Ruta hacia una ubicación aislada
        if (grafo.existeRuta("San Jose", "Cartago")) {
            throw new AssertionError("Se reconoció una ruta inexistente.");
        }
        System.out.println("OK: Ubicación aislada sin ruta.");

        // Prueba 9: Ruta hacia una ubicación inexistente
        if (grafo.existeRuta("San Jose", "Heredia")) {
            throw new AssertionError("Se reconoció una ruta inválida.");
        }
        System.out.println("OK: Destino inexistente sin ruta.");

        // Prueba 10: Origen igual al destino
        if (!grafo.existeRuta("San Jose", "San Jose")) {
            throw new AssertionError("No se reconoció la ruta al mismo origen.");
        }
        System.out.println("OK: Origen igual al destino.");

        // Prueba 11: Normalización de ubicaciones en existeRuta
        if (!grafo.existeRuta("  SAN JOSE  ", "santa ana")) {
            throw new AssertionError("No se normalizaron las ubicaciones.");
        }
        System.out.println("OK: Normalización de ubicaciones en existeRuta.");

        // Prueba 12: Conexión de una ubicación aislada
        grafo.agregarArista("San Jose", "Cartago", 25);

        if (!grafo.existeRuta("San Jose", "Cartago")) {
            throw new AssertionError("No se reconoció la nueva ruta.");
        }
        System.out.println("OK: Conexión de una ubicación aislada.");

        System.out.println("\nTodas las pruebas de los métodos auxiliares fueron exitosas.");
    }
}
