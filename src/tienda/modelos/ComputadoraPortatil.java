package tienda.modelos;

// Clase HIJA que hereda de ProductoElectrodomestico
// Representa una computadora portátil con atributos específicos
public class ComputadoraPortatil extends ProductoElectrodomestico {

    // ---- ATRIBUTOS PROPIOS DE LA COMPUTADORA ----
    // Estos atributos no existen en la clase padre, son exclusivos de la computadora
    private String marca;
    private int memoriaRAM;
    private String numeroSerie;

    // ---- CONSTRUCTOR ----
    // Inicializa tanto los atributos propios como los heredados del padre
    public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible,
                               String marca, int memoriaRAM, String numeroSerie) {
        // super() llama al constructor de la clase padre (ProductoElectrodomestico)
        super(nombre, precio, cantidadDisponible);
        // Inicializamos los atributos propios de la computadora
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

    // ---- GETTERS Y SETTERS PROPIOS ----

    // Retorna la marca
    public String getMarca() { return marca; }
    // Modifica la marca
    public void setMarca(String marca) { this.marca = marca; }

    // Retorna la memoria RAM
    public int getMemoriaRAM() { return memoriaRAM; }
    // Modifica la memoria RAM
    public void setMemoriaRAM(int memoriaRAM) { this.memoriaRAM = memoriaRAM; }

    // Retorna el número de serie
    public String getNumeroSerie() { return numeroSerie; }
    // Modifica el número de serie
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    // ---- MÉTODO SOBRESCRITO mostrarInformacion ----
    // @Override indica que estamos reemplazando el método del padre
    // Muestra la información del padre MÁS los datos específicos de la computadora
    @Override
    public void mostrarInformacion() {
        System.out.println("--- Computadora Portátil ---");
        super.mostrarInformacion(); // llama al mostrarInformacion() del padre
        // Agregamos los datos específicos de la computadora
        System.out.println("Marca: " + marca);
        System.out.println("Memoria RAM: " + memoriaRAM + " GB");
        System.out.println("Número de serie: " + numeroSerie);
    }
}