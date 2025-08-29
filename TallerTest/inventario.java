package testUnit.TallerTest;

public class inventario {
    protected int cantidadCamisas;

    public void agregarStock(int cantidad){
        cantidadCamisas+=cantidad;
    }
    public void reducirStock(int cantidad){
        if(cantidadCamisas >= cantidad){
            cantidadCamisas -= cantidad;
        } else {
            throw new IllegalArgumentException("no se puede reducir más de lo disponible");
        }
    }

    public int getStock(){
        return cantidadCamisas;
    }
}
