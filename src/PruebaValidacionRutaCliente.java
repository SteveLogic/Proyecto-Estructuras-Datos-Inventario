
public class PruebaValidacionRutaCliente {

    public static void main(String[] args) {

        Tienda tienda = new Tienda();
        Grafo grafo = tienda.getGrafo();

        // Prueba 1: cola vacía
        verificar(
                tienda.atenderSiguienteCliente() == null,
                "Atender con la cola vacía"
        );

        // Crear conexiones iniciales
        grafo.agregarArista("San Jose", "Moravia", 9);
        grafo.agregarArista("Moravia", "Coronado", 6);

        // Prueba 2: cliente con conexión directa
        Cliente cliente1 = new Cliente(
                "Adriana", "1258", 1, "Moravia");

        tienda.encolarCliente(cliente1);

        verificar(
                tienda.atenderSiguienteCliente() == cliente1,
                "Atender cliente con conexión directa"
        );

        // Prueba 3: retirar al cliente atendido
        verificar(
                tienda.verSiguienteCliente() == null,
                "Retirar al cliente atendido de la cola"
        );

        // Prueba 4: cliente con conexión indirecta
        Cliente cliente2 = new Cliente(
                "Esteban", "2369", 2, "Coronado");

        tienda.encolarCliente(cliente2);

        verificar(
                tienda.atenderSiguienteCliente() == cliente2,
                "Atender cliente con conexión indirecta"
        );

        // Prueba 5: cliente sin conexiones
        Cliente cliente3 = new Cliente(
                "Mariana", "3471", 1, "Orotina");

        tienda.encolarCliente(cliente3);

        verificarExcepcion(
                () -> tienda.atenderSiguienteCliente(),
                "Impedir atención de cliente sin conexiones"
        );

        // Prueba 6: conservar al cliente en la cola
        verificar(
                tienda.verSiguienteCliente() == cliente3,
                "Conservar cliente sin ruta en la cola"
        );

        // Prueba 7: conectar posteriormente su ubicación
        grafo.agregarArista("San Jose", "Orotina", 65);

        verificar(
                tienda.atenderSiguienteCliente() == cliente3,
                "Atender cliente después de agregar conexión"
        );

        // Prueba 8: cliente ubicado en la misma tienda
        Cliente cliente4 = new Cliente(
                "Alejandro", "4582", 2, "San Jose");

        tienda.encolarCliente(cliente4);

        verificar(
                tienda.atenderSiguienteCliente() == cliente4,
                "Atender cliente ubicado en la misma tienda"
        );

        // Prueba 9: componente desconectado
        grafo.agregarArista("Liberia", "Bagaces", 25);

        Cliente cliente5 = new Cliente(
                "Luciana", "5693", 1, "Bagaces");

        tienda.encolarCliente(cliente5);

        verificarExcepcion(
                () -> tienda.atenderSiguienteCliente(),
                "Impedir atención en componente desconectado"
        );

        verificar(
                tienda.verSiguienteCliente() == cliente5,
                "Conservar cliente del componente desconectado"
        );

        // Conectar el componente con el resto del grafo
        grafo.agregarArista("Orotina", "Liberia", 145);

        verificar(
                tienda.atenderSiguienteCliente() == cliente5,
                "Atender cliente después de conectar componente"
        );

        // Prueba 10: cliente Premium sin ruta
        Cliente clienteBasico = new Cliente(
                "Javier", "6714", 1, "Moravia");

        Cliente clientePremium = new Cliente(
                "Renata", "7825", 3, "Sarchi");

        tienda.encolarCliente(clienteBasico);
        tienda.encolarCliente(clientePremium);

        verificarExcepcion(
                () -> tienda.atenderSiguienteCliente(),
                "Impedir atención de cliente Premium sin ruta"
        );

        // Prueba 11: respetar el orden de prioridad
        verificar(
                tienda.verSiguienteCliente() == clientePremium,
                "Conservar el orden de prioridad"
        );

        // Prueba 12: conectar ubicación del cliente Premium
        grafo.agregarArista("Orotina", "Sarchi", 35);

        verificar(
                tienda.atenderSiguienteCliente() == clientePremium,
                "Atender primero al cliente Premium"
        );

        // Prueba 13: atender al cliente Básico pendiente
        verificar(
                tienda.atenderSiguienteCliente() == clienteBasico,
                "Atender posteriormente al cliente Básico"
        );

        // Prueba 14: tienda con una ubicación diferente
        Tienda tienda2 = new Tienda("Perez Zeledon");

        tienda2.getGrafo().agregarArista(
                "Perez Zeledon", "Dominical", 35);

        Cliente cliente6 = new Cliente(
                "Fernanda", "8936", 2, "Dominical");

        tienda2.encolarCliente(cliente6);

        verificar(
                tienda2.atenderSiguienteCliente() == cliente6,
                "Atender desde una tienda con ubicación diferente"
        );

        // Prueba 15: verificar que ambas colas estén vacías
        verificar(
                tienda.atenderSiguienteCliente() == null
                        && tienda2.atenderSiguienteCliente() == null,
                "Colas vacías después de atender a todos los clientes"
        );

        System.out.println(
                "\nTodas las pruebas de validación de rutas fueron exitosas."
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
        } catch (IllegalStateException e) {
            System.out.println("OK: " + descripcion);
            return;
        }

        throw new AssertionError(
                "No se generó la excepción esperada: " + descripcion
        );
    }
}
