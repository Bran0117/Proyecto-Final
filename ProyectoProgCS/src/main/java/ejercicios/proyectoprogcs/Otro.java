
package ejercicios.proyectoprogcs;

public class Otro extends Producto {
    private String tipo;

    public Otro(String tipo, String nombre, String codigo, int precio, int cantidad, String descripcion) {
        super(nombre, codigo, precio, cantidad, descripcion);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
}
