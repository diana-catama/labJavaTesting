package testUnit.TallerTest;

public class producto {
    private String nombre;
    private double precioBase;
    private double descuento;

    public producto(String nombre, double precioBase, double descuento) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.descuento = descuento;
    }

    public double calcularPrecioFinal(){
        return precioBase - (precioBase * descuento);
    }

    public String getNombre() {
        return nombre;
    }
}
