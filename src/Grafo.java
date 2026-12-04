import java.util.*;

public class Grafo {

    // Atributos
    private final Map<String, List<Arista>> listaAdyacencia;

    // Métodos
    // Constructor
    public Grafo() {
        listaAdyacencia = new HashMap<>();
    }

    // Validar y normalizar el nombre de una ubicación
    private String normalizarUbicacion(String ubicacion) {

        // Se verifica que la ubicación no sea nula ni esté vacía
        if (ubicacion == null || ubicacion.isBlank()) {
            throw new IllegalArgumentException(
                    "La ubicación no puede estar vacía.");
        }

        // Se eliminan los espacios al inicio y al final
        ubicacion = ubicacion.trim();

        // Se verifica si la ubicación ya existe en el grafo
        for (String vertice : listaAdyacencia.keySet()) {

            if (vertice.equalsIgnoreCase(ubicacion)) {
                return vertice;
            }
        }

        // Si la ubicación no existe, se devuelve el nombre ingresado
        return ubicacion;
    }


    // Se verifica si una ubicación existe en el grafo
    public boolean existeUbicacion(String ubicacion) {
        ubicacion = normalizarUbicacion(ubicacion);
        return listaAdyacencia.containsKey(ubicacion);
    }


    // Se obtiene el nombre de una ubicación registrada en el grafo
    public String obtenerUbicacion(String ubicacion) {

        ubicacion = normalizarUbicacion(ubicacion);

        if (!listaAdyacencia.containsKey(ubicacion)) {
            throw new IllegalArgumentException(
                    "La ubicación no existe en el grafo.");
        }

        return ubicacion;
    }

    public void agregarVertice(String nuevaVertice) {

        // Se valida y normaliza el nombre de la ubicación
        nuevaVertice = normalizarUbicacion(nuevaVertice);

        listaAdyacencia.putIfAbsent(nuevaVertice, new ArrayList<>());
    }

    public void agregarArista(String origen, String nuevoDestino, int pesoArista) {

        // Se validan y normalizan las ubicaciones
        origen = normalizarUbicacion(origen);
        nuevoDestino = normalizarUbicacion(nuevoDestino);

        // Se verifica que las ubicaciones sean diferentes
        if (origen.equalsIgnoreCase(nuevoDestino)) {
            throw new IllegalArgumentException(
                    "No se puede conectar una ubicación consigo misma.");
        }

        // Se valida la distancia de la conexión
        if (pesoArista <= 0 || pesoArista == Integer.MAX_VALUE) {
            throw new IllegalArgumentException(
                    "La distancia debe ser mayor que cero y menor que Integer.MAX_VALUE.");
        }

        agregarVertice(origen); // El algoritmo se asegura de agregar los vértices si son nuevos
        agregarVertice(nuevoDestino);

        // Se verifica que la conexión no exista previamente
        for (Arista arista : listaAdyacencia.get(origen)) {
            if (arista.getDestino().equals(nuevoDestino)) {
                throw new IllegalArgumentException(
                        "Ya existe una conexión entre estas ubicaciones.");
            }
        }

        // El algoritmo agrega la arista a ambos vértices involucrados
        listaAdyacencia.get(origen).add(new Arista(nuevoDestino, pesoArista));
        listaAdyacencia.get(nuevoDestino).add(new Arista(origen, pesoArista));
    }

    public void mostrarGrafo() {
        for (Map.Entry<String, List<Arista>> entry : listaAdyacencia.entrySet()) {
            System.out.print(entry.getKey() + " -> ");
            for (Arista arista : entry.getValue()) {
                System.out.print("(" + arista.getDestino() + "," + arista.getPeso() + ") ");
            }
            System.out.println();
        }
    }

    public void algoritmoDijkstra(String inicio,
                                  Map<String, Integer> distancias,
                                  Map<String, String> predecesores) {

        // Se valida y normaliza la ubicación de inicio
        inicio = normalizarUbicacion(inicio);

        // Se verifica que la ubicación de inicio exista en el grafo
        if (!listaAdyacencia.containsKey(inicio)) {
            throw new IllegalArgumentException(
                    "La ubicación de inicio no existe en el grafo.");
        }

        // Se inicializa una cola de prioridad (funcionalidad min-heap) para explorar los vértices
        PriorityQueue<Vertice> colaVertices = new PriorityQueue<>(Comparator.comparingInt(Vertice::getDistancia));

        // Inicialización
        for (String vertice : listaAdyacencia.keySet()) {
            distancias.put(vertice, Integer.MAX_VALUE);  // Inicialmente, todas las distancias son infinitas por defecto
            predecesores.put(vertice, null);
        }

        distancias.put(inicio, 0);  // La distancia al vértice de inicio es 0 por defecto
        colaVertices.add(new Vertice(inicio, 0));

        while (!colaVertices.isEmpty()) {
            Vertice v = colaVertices.poll();
            String verticeActual = v.getNombre();

            // Se descartan las entradas desactualizadas de la cola
            if (v.getDistancia() > distancias.get(verticeActual)) {
                continue;
            }

            // Explorar todos los vecinos
            for (Arista arista : listaAdyacencia.get(verticeActual)) {
                String vecino = arista.getDestino();

                // Se evita el desbordamiento al sumar las distancias
                if (distancias.get(verticeActual) >= Integer.MAX_VALUE - arista.getPeso()) {
                    continue;
                }

                int nuevaDistancia = distancias.get(verticeActual) + arista.getPeso();

                if (nuevaDistancia < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDistancia);
                    predecesores.put(vecino, verticeActual);
                    colaVertices.add(new Vertice(vecino, nuevaDistancia));
                }
            }
        }
    }

    public List<String> reconstruirCamino(String inicio, String destino, Map<String, String> predecesores) {


        // Se normalizan las ubicaciones de inicio y destino
        inicio = normalizarUbicacion(inicio);
        destino = normalizarUbicacion(destino);

        // Se verifica que ambas ubicaciones existan en el grafo
        if (!listaAdyacencia.containsKey(inicio)) {
            throw new IllegalArgumentException(
                    "La ubicación de inicio no existe en el grafo.");
        }

        if (!listaAdyacencia.containsKey(destino)) {
            throw new IllegalArgumentException(
                    "La ubicación de destino no existe en el grafo.");
        }

        List<String> camino = new ArrayList<>();

        for (String verticeActual = destino;
             verticeActual != null;
             verticeActual = predecesores.get(verticeActual)) {
            camino.add(verticeActual);
        }

        Collections.reverse(camino);

        // Se verifica que el camino no esté vacío
        // y que comience en la ubicación de inicio
        if (!camino.isEmpty() && camino.get(0).equals(inicio)) {
            return camino;
        }

        return new ArrayList<>();
    }


    // Se verifica si existe una ruta entre dos ubicaciones
    public boolean existeRuta(String inicio, String destino) {

        inicio = normalizarUbicacion(inicio);
        destino = normalizarUbicacion(destino);

        // Se verifica que ambas ubicaciones existan
        if (!existeUbicacion(inicio) || !existeUbicacion(destino)) {
            return false;
        }

        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> predecesores = new HashMap<>();

        algoritmoDijkstra(inicio, distancias, predecesores);

        return distancias.get(destino) != Integer.MAX_VALUE;
    }

}