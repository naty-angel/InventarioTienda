package app;

import tienda.modelos.ComputadoraPortatil;
import tienda.modelos.Televisor;
import tienda.modelos.TiendaElectrica;

//Clase principal donde se ejecuta el programa
public class Aplicacion {

    public  static void main(String[] args) {
        //Creamos la tienda
        TiendaElectrica tienda = new TiendaElectrica();
        //Iniciamos los productos, Creamos 2 televisores con: nombre, precio, cantidad, tamaño, resolucion
        Televisor tv1 = new Televisor("Samsung QLED", 599990, 5, 55, "4k" );
        Televisor tv2 = new Televisor("LG OLED", 799990, 3, 65, "4k");

        //Creamos 2 computadoras con: nombre, precio, cantidad, marca, RAM, serie
        ComputadoraPortatil pc1= new ComputadoraPortatil(
                "MacBook Air", 999990, 4, "Apple", 16, "SN-MAC-001");
        ComputadoraPortatil pc2= new ComputadoraPortatil(
                "Lenovo IdeaPad", 449990, 2, "Lenovo", 8, "SN-LEN-202");

        //Agregamos los productos del inventario
        System.out.println("===== AGREGANDO PRODUCTOS =====");
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(pc1);
        tienda.agregarProducto(pc2);

        //Mostramos el inventario inicial
        tienda.mostrarTodosLosProductos();

        //Realizamos ventas para probar el sistema
        System.out.println("===== Realizando Ventas====");
        tienda.realizarVenta("Samsung QLED", 2);
        tienda.realizarVenta("Lenovo IdeaPad", 2);
        tienda.realizarVenta("Lenovo IdeaPad", 1);
        tienda.realizarVenta("LG OLED", 5);

        //Mostramos el inventario final para verificar los cambios
        tienda.mostrarTodosLosProductos();
    }
}
