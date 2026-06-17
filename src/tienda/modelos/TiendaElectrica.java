package tienda.modelos;

import java.util.ArrayList;

// Clase que representa la tienda y gestiona el inventario de productos
public class TiendaElectrica {

    // ATRIBUTO Lista que almacena todos los productos del inventario
    // Usamos el tipo padre (ProductoElectrodomestico) para guardar cualquier tipo de producto
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    // ---- CONSTRUCTOR ----
    // Inicializa la lista vacía cuando se crea la tienda
    public TiendaElectrica() {
        listaDeProductos = new ArrayList<>();
    }

    // ---- metodo agregarProducto ----
    // Recibe cualquier producto (Televisor, ComputadoraPortatil, etc.) y lo agrega a la lista
    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }

    // ---- Metodo mostrarTodosLosProductos ----
    // Recorre la lista y muestra la información de cada producto
    public void mostrarTodosLosProductos() {
        System.out.println("\n===== INVENTARIO DE LA TIENDA =====");
        // Si la lista está vacía mostramos un mensaje
        if (listaDeProductos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            // Recorremos cada producto y llamamos a su mostrarInformacion()
            for (ProductoElectrodomestico p : listaDeProductos) {
                p.mostrarInformacion(); // llama al metodo sobrescrito según el tipo
                System.out.println("-----------------------------");
            }
        }
    }

    // metodo buscarProducto Busca un producto por nombre y lo retorna
    // Si no lo encuentra retorna null y muestra un mensaje
    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico p : listaDeProductos) {
            // equalsIgnoreCase compara sin importar mayúsculas o minúsculas
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p; // encontrado, lo retornamos
            }
        }
        // Si el for terminó sin encontrar nada
        System.out.println("Producto no encontrado: " + nombre);
        return null;
    }

    // metodo realizarVenta reduce la cantidad disponible del producto vendido
    // Si la cantidad llegó a 0 muestra "Producto agotado"
    public void realizarVenta(String nombre, int cantidadVendida) {
        // Primero buscamos el producto
        ProductoElectrodomestico producto = buscarProducto(nombre);

        if (producto != null) {
            // Verificamos si el producto ya está agotado
            if (producto.getCantidadDisponible() == 0) {
                System.out.println("Producto agotado: " + nombre);
            } else {
                // Calculamos la nueva cantidad después de la venta
                int nuevaCantidad = producto.getCantidadDisponible() - cantidadVendida;

                // Verificamos que no quede en negativo
                if (nuevaCantidad < 0) {
                    System.out.println("Stock insuficiente. Solo hay " +
                            producto.getCantidadDisponible() + " unidades de " + nombre);
                } else {
                    // Todo bien, actualizamos la cantidad
                    producto.setCantidadDisponible(nuevaCantidad);
                    System.out.println("Venta realizada: " + cantidadVendida +
                            " unidad(es) de " + nombre +
                            ". Stock restante: " + nuevaCantidad);
                }
            }
        }
    }
}