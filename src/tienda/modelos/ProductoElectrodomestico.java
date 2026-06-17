package tienda.modelos;

//Clase bas(padre), que repsenta cualquier produicto electrodomestico, las demas clases van a heredar de esta
public class ProductoElectrodomestico {
    //Atributos : son privados para proteger los datos
    private String nombre;
    private double precio;
    private int cantidadDisponible;

    //Contructor completo: este se usa cuando queremos inicializar los 3 atributos al crear el objeto
    public ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    //Construtor sobrecargado: se usa cuando no sabemos la cantidad disponible aun , por defecto queda la cantidad en 0
    public ProductoElectrodomestico(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = 0;//valor por defecto
    }

    //Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getCantidadDisponible() { return cantidadDisponible; }
    public  void  setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    //Metodo mostrarInformacion imprime los datos basicos del producto, las clases hijas van sobrescribir
    // este metodo para agregar propios datos
    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad disponible: " + cantidadDisponible);
    }


}
