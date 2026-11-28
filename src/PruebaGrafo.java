
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PruebaGrafo {

    public static void main(String[] args) {
        Grafo grafo = new Grafo();

        // Crear mapa de prueba
        grafo.agregarArista("San Jose", "Escazu", 8);
        grafo.agregarArista("Escazu", "Santa Ana", 5);
        grafo.agregarArista("San Jose", "Santa Ana", 20);

        // Ubicaciones desconectadas
        grafo.agregarVertice("Cartago");
        grafo.agregarArista("Limon", "Siquirres", 10);

        // Verificar caminos optimos
        verificarRuta(grafo, "San Jose", "Santa Ana", 13,
                List.of("San Jose", "Escazu", "Santa Ana"));

        verificarRuta(grafo, "Santa Ana", "San Jose", 13,
                List.of("Santa Ana", "Escazu", "San Jose"));

        // Verificar destinos desconectados
        verificarRuta(grafo, "San Jose", "Cartago", Integer.MAX_VALUE, List.of());
        verificarRuta(grafo, "San Jose", "Limon", Integer.MAX_VALUE, List.of());

        // Verificar origen y destino iguales
        verificarRuta(grafo, "San Jose", "San Jose", 0, List.of("San Jose"));

        // Conectar una ubicacion previamente aislada
        grafo.agregarArista("Cartago", "San Jose", 25);
        verificarRuta(grafo, "San Jose", "Cartago", 25, List.of("San Jose", "Cartago"));

        System.out.println("\nTodas las pruebas fueron exitosas.");
    }

    private static void verificarRuta(Grafo grafo, String origen, String destino,
            int distanciaEsperada, List<String> caminoEsperado) {

        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> predecesores = new HashMap<>();

        grafo.algoritmoDijkstra(origen, distancias, predecesores);

        List<String> camino = grafo.reconstruirCamino(origen, destino, predecesores);

        if (distancias.get(destino) != distanciaEsperada || !camino.equals(caminoEsperado)) {
            throw new AssertionError("Ruta incorrecta: " + origen + " -> " + destino);
        }

        String resultado = camino.isEmpty() ? "Sin ruta"
                : String.join(" -> ", camino) + " | " + distanciaEsperada + " km";

        System.out.println("OK: " + origen + " -> " + destino + ": " + resultado);
    }
}
