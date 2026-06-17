package tienda.modelos;

//Clase hija que hereda de ProductosElectrodomestico, representa un televisor con atributos especifico
public class Televisor extends ProductoElectrodomestico {
    //Atributo propios del televisor, estos atributos no existen en la clase padre, son exclusivos del televisor
    private double tamañoPantalla; //tamaño en pulgadas
    private String resolucion;

    //Constructor , Inicializa tanto los atributos porpios como los heraedados del padre
    public Televisor(String nombre, double precio, int cantidadDisponible, double tamañoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamañoPantalla = tamañoPantalla;
        this.resolucion = resolucion;
    }

    // ---- GETTERS Y SETTERS PROPIOS ----

    // Retorna el tamaño de pantalla
    public double getTamañoPantalla() { return tamañoPantalla; }
    // Modifica el tamaño de pantalla
    public void setTamañoPantalla(double tamañoPantalla) { this.tamañoPantalla = tamañoPantalla; }

    // Retorna la resolución
    public String getResolucion() { return resolucion; }
    // Modifica la resolución
    public void setResolucion(String resolucion) { this.resolucion = resolucion; }

    // ---- metodo SOBRESCRITO mostrarInformacion ----
    // @Override indica que estamos reemplazando el método del padre
    // Muestra la información del padre MÁS los datos específicos del televisor
    @Override
    public void mostrarInformacion() {
        System.out.println("--- Televisor ---");
        super.mostrarInformacion(); // llama al mostrarInformacion() del padre
        // Agregamos los datos específicos del televisor
        System.out.println("Tamaño de pantalla: " + tamañoPantalla + " pulgadas");
        System.out.println("Resolución: " + resolucion);
    }
}

