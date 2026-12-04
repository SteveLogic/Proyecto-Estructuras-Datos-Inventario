
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PruebaValidacionesDijkstra {

    public static void main(String[] args) {

        Grafo grafo = new Grafo();

        // Se crea el grafo de prueba
        grafo.agregarArista("San Jose", "Escazu", 8);
        grafo.agregarArista("Escazu", "Santa Ana", 5);
        grafo.agregarArista("San Jose", "Santa Ana", 20);
        grafo.agregarVertice("Cartago");

        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> predecesores = new HashMap<>();


        // Prueba 1: Normalización de mayúsculas y minúsculas
        grafo.algoritmoDijkstra("san jose", distancias, predecesores);

        List<String> camino = grafo.reconstruirCamino(
                "san jose", "SANTA ANA", predecesores);

        if (distancias.get("Santa Ana") != 13 ||
                !camino.equals(List.of("San Jose", "Escazu", "Santa Ana"))) {

            throw new AssertionError("Error en la normalización de ubicaciones.");
        }

        System.out.println("OK: Normalización de mayúsculas y minúsculas.");


        // Prueba 2: Normalización de espacios adicionales
        grafo.algoritmoDijkstra("  SAN JOSE  ", distancias, predecesores);

        camino = grafo.reconstruirCamino(
                "  SAN JOSE  ", "  santa ana  ", predecesores);

        if (distancias.get("Santa Ana") != 13 ||
                !camino.equals(List.of("San Jose", "Escazu", "Santa Ana"))) {

            throw new AssertionError("Error en la normalización de espacios.");
        }

        System.out.println("OK: Normalización de espacios adicionales.");


        // Prueba 3: Origen inexistente
        try {
            grafo.algoritmoDijkstra("Heredia", distancias, predecesores);

            throw new AssertionError("No se rechazó el origen inexistente.");

        } catch (IllegalArgumentException e) {
            System.out.println("OK: Origen inexistente. " + e.getMessage());
        }


        // Prueba 4: Destino inexistente
        grafo.algoritmoDijkstra("San Jose", distancias, predecesores);

        try {
            grafo.reconstruirCamino("San Jose", "Heredia", predecesores);

            throw new AssertionError("No se rechazó el destino inexistente.");

        } catch (IllegalArgumentException e) {
            System.out.println("OK: Destino inexistente. " + e.getMessage());
        }


        // Prueba 5: Origen vacío
        try {
            grafo.algoritmoDijkstra("", distancias, predecesores);

            throw new AssertionError("No se rechazó el origen vacío.");

        } catch (IllegalArgumentException e) {
            System.out.println("OK: Origen vacío. " + e.getMessage());
        }


        // Prueba 6: Destino con únicamente espacios
        try {
            grafo.reconstruirCamino("San Jose", "   ", predecesores);

            throw new AssertionError("No se rechazó el destino vacío.");

        } catch (IllegalArgumentException e) {
            System.out.println("OK: Destino vacío. " + e.getMessage());
        }


        // Prueba 7: Origen nulo
        try {
            grafo.algoritmoDijkstra(null, distancias, predecesores);

            throw new AssertionError("No se rechazó el origen nulo.");

        } catch (IllegalArgumentException e) {
            System.out.println("OK: Origen nulo. " + e.getMessage());
        }


        // Prueba 8: Destino nulo
        try {
            grafo.reconstruirCamino("San Jose", null, predecesores);

            throw new AssertionError("No se rechazó el destino nulo.");

        } catch (IllegalArgumentException e) {
            System.out.println("OK: Destino nulo. " + e.getMessage());
        }


        // Prueba 9: Desbordamiento de enteros
        Grafo grafoDesbordamiento = new Grafo();

        grafoDesbordamiento.agregarArista("A", "B", 2000000000);
        grafoDesbordamiento.agregarArista("B", "C", 500000000);

        Map<String, Integer> distanciasDesbordamiento = new HashMap<>();
        Map<String, String> predecesoresDesbordamiento = new HashMap<>();

        grafoDesbordamiento.algoritmoDijkstra(
                "A", distanciasDesbordamiento, predecesoresDesbordamiento);

        List<String> caminoDesbordamiento =
                grafoDesbordamiento.reconstruirCamino(
                        "A", "C", predecesoresDesbordamiento);

        if (distanciasDesbordamiento.get("B") != 2000000000 ||
                distanciasDesbordamiento.get("C") != Integer.MAX_VALUE ||
                !caminoDesbordamiento.isEmpty()) {

            throw new AssertionError("Error en la prevención del desbordamiento.");
        }

        System.out.println("OK: Prevención del desbordamiento de enteros.");


        // Prueba 10: Distancia igual a Integer.MAX_VALUE
        Grafo grafoLimite = new Grafo();

        grafoLimite.agregarArista("A", "B", 2000000000);
        grafoLimite.agregarArista("B", "C", 147483647);

        Map<String, Integer> distanciasLimite = new HashMap<>();
        Map<String, String> predecesoresLimite = new HashMap<>();

        grafoLimite.algoritmoDijkstra(
                "A", distanciasLimite, predecesoresLimite);

        List<String> caminoLimite = grafoLimite.reconstruirCamino(
                "A", "C", predecesoresLimite);

        if (distanciasLimite.get("B") != 2000000000 ||
                distanciasLimite.get("C") != Integer.MAX_VALUE ||
                !caminoLimite.isEmpty()) {

            throw new AssertionError("Error en la validación del valor límite.");
        }

        System.out.println("OK: Distancia igual a Integer.MAX_VALUE.");


        // Prueba 11: Ruta óptima ante entradas desactualizadas
        Grafo grafoCola = new Grafo();

        grafoCola.agregarArista("A", "B", 10);
        grafoCola.agregarArista("A", "C", 3);
        grafoCola.agregarArista("C", "B", 2);
        grafoCola.agregarArista("B", "D", 4);
        grafoCola.agregarArista("C", "D", 20);

        Map<String, Integer> distanciasCola = new HashMap<>();
        Map<String, String> predecesoresCola = new HashMap<>();

        grafoCola.algoritmoDijkstra(
                "A", distanciasCola, predecesoresCola);

        List<String> caminoCola = grafoCola.reconstruirCamino(
                "A", "D", predecesoresCola);

        if (distanciasCola.get("B") != 5 ||
                distanciasCola.get("C") != 3 ||
                distanciasCola.get("D") != 9 ||
                !caminoCola.equals(List.of("A", "C", "B", "D"))) {

            throw new AssertionError("Error en el cálculo de la ruta óptima.");
        }

        System.out.println("OK: Ruta óptima ante entradas desactualizadas.");

        System.out.println("\nTodas las pruebas de Dijkstra fueron exitosas.");

    }
}

