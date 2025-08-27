
package ejercicios.proyectoprogcs;

public class Carne extends Producto {
    private String tipo;
    private String corte;
    private int peso;

    public Carne(String tipo, String corte, int peso, String nombre, String codigo, int precio, int cantidad, String descripcion) {
        super(nombre, codigo, precio, cantidad, descripcion);
        this.tipo = tipo;
        this.corte = corte;
        this.peso = peso;
    }

    

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCorte() {
        return corte;
    }

    public void setCorte(String corte) {
        this.corte = corte;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }
    
}
