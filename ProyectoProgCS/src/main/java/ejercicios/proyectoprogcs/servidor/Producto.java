
package ejercicios.proyectoprogcs.servidor;


import java.io.Serializable;

public class Producto implements Serializable {

    private String nombre;
    private String codigo;
    private int precio;
    private int cantidad;
    private String descripcion;

    public Producto() {
    }
    
    

    public Producto(String nombre, String codigo, int precio, int cantidad, String descripcion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
        this.cantidad = cantidad;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String mostrarProducto() {
        return "Producto: " + nombre + "\nCodigo: " + codigo + "\nPrecio: " + precio + "\nCantidad: " + cantidad + "\nDescripcion: " + descripcion;
    }
}