public class Sensor {
    // Atributos
    private String tipo;
    private boolean calibrado;
    private double valor;

    // Constructor
    public Sensor(String tipo) {
        this.tipo = tipo;
        this.calibrado = false;
        this.valor = 0.0;