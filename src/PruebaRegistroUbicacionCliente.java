
public class PruebaRegistroUbicacionCliente {

    public static void main(String[] args) {

        Tienda tienda = new Tienda();
        Grafo grafo = tienda.getGrafo();

        // Prueba 1: registrar una ubicación nueva
        Cliente cliente1 = new Cliente("Valentina", "1187", 1, "Turrialba");

        tienda.encolarCliente(cliente1);

        verificar(
                grafo.existeUbicacion("Turrialba"),
                "Registro automático de ubicación nueva"
        );

        // Prueba 2: verificar que el cliente fue encolado
        verificar(
                tienda.verSiguienteCliente() == cliente1,
                "Cliente agregado a la cola"
        );

        // Prueba 3: ubicación nueva sin conexiones
        verificar(
                !grafo.existeRuta("San Jose", "Turrialba"),
                "Ubicación nueva sin conexiones"
        );

        // Prueba 4: ubicación existente
        Cliente cliente2 = new Cliente("Sebastian", "2356", 1, "Turrialba");

        tienda.encolarCliente(cliente2);

        verificar(
                cliente2.getUbicacion().equals("Turrialba"),
                "Cliente con ubicación existente"
        );

        // Prueba 5: ubicación en mayúsculas
        Cliente cliente3 = new Cliente("Isabella", "3428", 1, "TURRIALBA");

        tienda.encolarCliente(cliente3);

        verificar(
                cliente3.getUbicacion().equals("Turrialba"),
                "Normalización de mayúsculas"
        );

        // Prueba 6: ubicación con espacios externos
        Cliente cliente4 = new Cliente("Mateo", "4562", 1, "  turrialba  ");

        tienda.encolarCliente(cliente4);

        verificar(
                cliente4.getUbicacion().equals("Turrialba"),
                "Normalización de espacios externos"
        );

        // Prueba 7: cliente ubicado en la tienda
        Cliente cliente5 = new Cliente("Camila", "5731", 1, "San Jose");

        tienda.encolarCliente(cliente5);

        verificar(
                grafo.existeRuta(
                        tienda.getUbicacion(),
                        cliente5.getUbicacion()),
                "Cliente ubicado en la misma tienda"
        );

        // Prueba 8: cliente nulo
        verificarExcepcion(
                () -> tienda.encolarCliente(null),
                "Rechazar cliente nulo"
        );

        // Prueba 9: cliente sin ubicación
        Cliente clienteSinUbicacion =
                new Cliente("Andres", "6849", 3);

        verificarExcepcion(
                () -> tienda.encolarCliente(clienteSinUbicacion),
                "Rechazar cliente sin ubicación"
        );

        // Prueba 10: conservar la cola ante registros inválidos
        Tienda tiendaVacia = new Tienda();

        verificarExcepcion(
                () -> tiendaVacia.encolarCliente(clienteSinUbicacion),
                "Rechazar cliente inválido en una cola vacía"
        );

        verificar(
                tiendaVacia.verSiguienteCliente() == null,
                "Conservar la cola vacía"
        );

        // Prueba 11: conservar una conexión existente
        grafo.agregarArista("San Jose", "Curridabat", 7);

        Cliente cliente6 = new Cliente("Natalia", "7925", 1, "curridabat");

        tienda.encolarCliente(cliente6);

        verificar(
                cliente6.getUbicacion().equals("Curridabat")
                        && grafo.existeRuta("San Jose", "Curridabat"),
                "Conservar ubicación y conexión existente"
        );

        // Prueba 12: conservar la prioridad de atención
        Cliente clientePremium =
                new Cliente("Gabriel", "8136", 3, "Grecia");

        tienda.encolarCliente(clientePremium);

        verificar(
                tienda.verSiguienteCliente() == clientePremium,
                "Conservar la prioridad de atención"
        );

        System.out.println(
                "\nTodas las pruebas de registro automático fueron exitosas."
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


