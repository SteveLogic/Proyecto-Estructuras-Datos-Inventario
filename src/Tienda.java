public class Tienda {

    // Atributos
    private ArbolProductos inventario;
    private ColaClientes colaClientes;
    private final String ubicacion;
    private final Grafo grafo;

    // Constructor
    public Tienda() {
        this("San Jose");
    }

    public Tienda(String ubicacion) {

        if (ubicacion == null || ubicacion.isBlank()) {
            throw new IllegalArgumentException(
                    "La ubicación de la tienda no puede estar vacía.");
        }

        this.ubicacion = ubicacion.trim();
        this.inventario = new ArbolProductos();
        this.colaClientes = new ColaClientes();
        this.grafo = new Grafo();
        this.grafo.agregarVertice(this.ubicacion);
    }

    // Agregar un producto al inventario
    public void agregarProducto(Producto producto) {
        inventario.insertar(producto);
    }

    // Buscar un producto en el inventario
    public Producto buscarProducto(String nombre) {

        NodoArbolProducto nodo = inventario.buscar(nombre);

        if (nodo == null) {
            return null;
        }

        return nodo.getProducto();
    }

    // Mostrar los productos del inventario
    public void mostrarInventario() {
        inventario.enOrden();
    }

    // Getter
    public ArbolProductos getInventario() {
        return inventario;
    }

    // Obtener la ubicación de la tienda
    public String getUbicacion() {
        return ubicacion;
    }


    // Obtener el grafo de ubicaciones de la tienda
    public Grafo getGrafo() {
        return grafo;
    }


    // Agregar un cliente a la cola de atención
    // y registrar automáticamente su ubicación en el grafo
    public void encolarCliente(Cliente cliente) {

        // Validar que el cliente exista
        if (cliente == null) {
            throw new IllegalArgumentException(
                    "El cliente no puede ser nulo.");
        }

        // Validar que el cliente tenga una ubicación
        if (cliente.getUbicacion() == null
                || cliente.getUbicacion().isBlank()) {
            throw new IllegalArgumentException(
                    "El cliente debe tener una ubicación asignada.");
        }

        // Registrar la ubicación en el grafo
        grafo.agregarVertice(cliente.getUbicacion());

        // Asignar al cliente el nombre registrado en el grafo
        cliente.setUbicacion(
                grafo.obtenerUbicacion(cliente.getUbicacion()));

        // Agregar el cliente a la cola de atención
        colaClientes.encolar(cliente);
    }

    // Ver el próximo cliente sin retirarlo
    public Cliente verSiguienteCliente() {
        return colaClientes.verSiguiente();
    }


    // Atender al siguiente cliente si existe una ruta
    // entre la tienda y su ubicación
    public Cliente atenderSiguienteCliente() {

        // Consultar el siguiente cliente sin retirarlo de la cola
        Cliente cliente = colaClientes.verSiguiente();

        // Validar si la cola está vacía
        if (cliente == null) {
            return null;
        }

        // Validar que exista una ruta hacia el cliente
        if (!grafo.existeRuta(this.ubicacion, cliente.getUbicacion())) {
            throw new IllegalStateException(
                    "No existe una ruta desde " + this.ubicacion
                            + " hasta " + cliente.getUbicacion()
                            + ". El cliente permanece en la cola.");
        }

        // Atender al cliente y retirarlo de la cola
        return colaClientes.atender();
    }

    // Mostrar la cola de clientes
    public void mostrarColaClientes() {
        colaClientes.mostrarCola();
    }

    // Obtener la cola de clientes
    public ColaClientes getColaClientes() {
        return colaClientes;
    }

    // Preparar un producto para agregarlo al carrito
    public Producto prepararProductoCarrito(String nombre, int cantidad) {

        Producto productoInventario = buscarProducto(nombre);

        // Verificar que el producto exista
        if (productoInventario == null) {
            return null;
        }

        // Verificar que la cantidad sea válida
        if (cantidad <= 0) {
            return null;
        }

        // Verificar que exista suficiente inventario
        if (cantidad > productoInventario.getCantidad()) {
            return null;
        }

        // Crear un producto independiente para el carrito
        Producto productoCarrito = new Producto(
                productoInventario.getNombre(),
                productoInventario.getPrecio(),
                productoInventario.getCategoria(),
                productoInventario.getFechaVencimiento(),
                cantidad
        );

        // Descontar del inventario
        productoInventario.setCantidad(
                productoInventario.getCantidad() - cantidad
        );

        return productoCarrito;
    }

        // Agregar un producto del inventario a un carrito
    public boolean agregarProductoAlCarrito(
            ListaProductos carrito,
            String nombre,
            int cantidad) {

        Producto productoCarrito =
                prepararProductoCarrito(nombre, cantidad);

        if (productoCarrito == null) {
            return false;
        }

        carrito.insertarFinal(productoCarrito);

        return true;
    }
        // Agregar un producto del inventario al carrito de un cliente
    public boolean agregarProductoAlCarrito(
            Cliente cliente,
            String nombre,
            int cantidad) {

        Producto productoCarrito =
                prepararProductoCarrito(nombre, cantidad);

        if (productoCarrito == null) {
            return false;
        }

        cliente.agregarAlCarrito(productoCarrito);

        return true;
    }

}