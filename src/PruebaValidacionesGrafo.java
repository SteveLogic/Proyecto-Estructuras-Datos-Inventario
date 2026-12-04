
public class PruebaValidacionesGrafo {

    public static void main(String[] args) {

        Grafo grafo = new Grafo();

        // Prueba 1: ubicaciones válidas
        grafo.agregarVertice("San Jose");
        grafo.agregarVertice("Escazu");

        // Prueba 2: ubicaciones duplicadas
        grafo.agregarVertice("San Jose");
        grafo.agregarVertice("san jose");
        grafo.agregarVertice("  SAN JOSE  ");

        System.out.println("UBICACIONES REGISTRADAS:");
        grafo.mostrarGrafo();

        // Prueba 3: ubicación vacía
        try {
            grafo.agregarVertice("");
        } catch (IllegalArgumentException e) {
            System.out.println("Ubicación vacía: " + e.getMessage());
        }

        // Prueba 4: ubicación con espacios
        try {
            grafo.agregarVertice("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Ubicación con espacios: " + e.getMessage());
        }

        // Prueba 5: ubicación nula
        try {
            grafo.agregarVertice(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ubicación nula: " + e.getMessage());
        }


        System.out.println("\nPRUEBAS DE CONEXIONES:");

        // Prueba 6: conexión válida
        grafo.agregarArista("San Jose", "Escazu", 8);

        // Prueba 7: conexión con una ubicación nueva
        grafo.agregarArista("Escazu", "Santa Ana", 5);

        // Prueba 8: normalización de ubicaciones
        grafo.agregarArista("  SAN JOSE  ", "santa ana", 20);

        // Prueba 9: conexión consigo misma
        try {
            grafo.agregarArista("San Jose", "SAN JOSE", 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Conexión consigo misma: " + e.getMessage());
        }

        // Prueba 10: distancia negativa
        try {
            grafo.agregarArista("San Jose", "Cartago", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Distancia negativa: " + e.getMessage());
        }

        // Prueba 11: distancia igual a cero
        try {
            grafo.agregarArista("San Jose", "Cartago", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Distancia cero: " + e.getMessage());
        }

        // Prueba 12: distancia igual a Integer.MAX_VALUE
        try {
            grafo.agregarArista("San Jose", "Cartago", Integer.MAX_VALUE);
        } catch (IllegalArgumentException e) {
            System.out.println("Distancia máxima: " + e.getMessage());
        }

        // Prueba 13: conexión duplicada
        try {
            grafo.agregarArista("San Jose", "Escazu", 8);
        } catch (IllegalArgumentException e) {
            System.out.println("Conexión duplicada: " + e.getMessage());
        }

        // Prueba 14: conexión duplicada en sentido contrario
        try {
            grafo.agregarArista("Escazu", "San Jose", 8);
        } catch (IllegalArgumentException e) {
            System.out.println("Conexión inversa duplicada: " + e.getMessage());
        }

        // Prueba 15: conexión duplicada con diferente distancia
        try {
            grafo.agregarArista("San Jose", "Escazu", 15);
        } catch (IllegalArgumentException e) {
            System.out.println("Conexión con diferente distancia: " + e.getMessage());
        }

        // Prueba 16: conexión con ubicación inválida
        try {
            grafo.agregarArista("San Jose", "", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Conexión con ubicación inválida: " + e.getMessage());
        }

        // Se muestra el estado final del grafo
        System.out.println("\nESTADO FINAL DEL GRAFO:");
        grafo.mostrarGrafo();

    }
}
