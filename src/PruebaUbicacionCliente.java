
public class PruebaUbicacionCliente {

    public static void main(String[] args) {

        // Prueba 1: ubicación válida
        Cliente cliente = new Cliente("Ana", "123", 3, "Escazu");

        verificar(
                cliente.getUbicacion().equals("Escazu"),
                "Constructor con ubicación válida"
        );

        // Prueba 2: espacios externos
        Cliente cliente2 = new Cliente("Luis", "456", 2, "  Heredia  ");

        verificar(
                cliente2.getUbicacion().equals("Heredia"),
                "Ubicación con espacios externos"
        );

        // Prueba 3: mayúsculas
        Cliente cliente3 = new Cliente("Maria", "789", 1, "CARTAGO");

        verificar(
                cliente3.getUbicacion().equals("CARTAGO"),
                "Ubicación en mayúsculas"
        );

        // Prueba 4: ubicación vacía
        verificarExcepcion(
                () -> new Cliente("Ana", "123", 3, ""),
                "Ubicación vacía"
        );

        // Prueba 5: ubicación con solo espacios
        verificarExcepcion(
                () -> new Cliente("Ana", "123", 3, "   "),
                "Ubicación con solo espacios"
        );

        // Prueba 6: ubicación nula
        verificarExcepcion(
                () -> new Cliente("Ana", "123", 3, null),
                "Ubicación nula"
        );

        // Prueba 7: modificar ubicación
        cliente.setUbicacion("Santa Ana");

        verificar(
                cliente.getUbicacion().equals("Santa Ana"),
                "Modificar ubicación"
        );

        // Prueba 8: modificación inválida
        verificarExcepcion(
                () -> cliente.setUbicacion(""),
                "Modificar ubicación con un valor inválido"
        );

        verificar(
                cliente.getUbicacion().equals("Santa Ana"),
                "Conservar la ubicación anterior"
        );

        // Prueba 9: compatibilidad con el constructor original
        Cliente clienteAnterior = new Cliente("Pedro", "321", 1);

        verificar(
                clienteAnterior.getUbicacion() == null,
                "Compatibilidad con el constructor original"
        );

        // Prueba 10: mostrar ubicación
        verificar(
                cliente.toString().contains("Ubicación: Santa Ana"),
                "Mostrar ubicación en toString"
        );

        // Prueba 11: mostrar cliente sin ubicación
        verificar(
                clienteAnterior.toString().contains("Ubicación: Sin asignar"),
                "Mostrar cliente sin ubicación en toString"
        );

        // Prueba 12: conservar validación de prioridad
        verificarExcepcion(
                () -> new Cliente("Ana", "123", 4, "Escazu"),
                "Validación de prioridad"
        );

        // Prueba 13: inicialización del carrito
        verificar(
                cliente.getCarrito() != null,
                "Inicialización del carrito"
        );

        System.out.println(
                "\nTodas las pruebas de ubicación del cliente fueron exitosas."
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
