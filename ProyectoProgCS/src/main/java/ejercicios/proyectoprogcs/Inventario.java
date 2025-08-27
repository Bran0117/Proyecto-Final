
package ejercicios.proyectoprogcs;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.TreeMap;


public class Inventario {
    private String tienda;
    private String Sede;
    private TreeMap<String, Producto> inventario;

    public Inventario(String tienda, String Sede, TreeMap<String, Producto> inventario) {
        this.tienda = tienda;
        this.Sede = Sede;
        this.inventario = inventario;
    }

    

    

    public String getTienda() {
        return tienda;
    }

    public void setTienda(String tienda) {
        this.tienda = tienda;
    }

    public String getSede() {
        return Sede;
    }

    public void setSede(String Sede) {
        this.Sede = Sede;
    }

    public TreeMap<String, Producto> getInventario() {
        return inventario;
    }

    public void setInventario(TreeMap<String, Producto> inventario) {
        this.inventario = inventario;
    }

    
    
    public void registrarProducto(String nombre, String codigo, int precio, int cantidad, String descripcion, TreeMap<String, Producto> inventario){
        try{
            
            Producto nuevoproducto = new Producto(nombre, codigo, precio, cantidad, descripcion);
            String nombreproducto = nombre;
            inventario.put(nombreproducto, nuevoproducto);
            System.out.println(nuevoproducto); 
            Socket s1 = null;
            try {
                s1 = new Socket("127.0.0.1", 5000);
                ObjectOutputStream oos = new ObjectOutputStream(s1.getOutputStream());
                oos.writeObject(nuevoproducto);
                System.out.println("Se serializo");
                oos.close();
                s1.close();
            }
            catch(IOException e){}
        }
        catch(Exception e){
            System.out.println("No se puede registrar el producto.");
        }
     
    }
    
    public void eliminarProducto(String nombre, TreeMap<String, Producto> inventario) {
        try{
            Connection nuevaConexion = DriverManager.getConnection("jdbc:derby://localhost:1527/Inventario", "abcd", "1234");
            PreparedStatement nuevoStatement = nuevaConexion.prepareStatement("DELETE FROM TIENDA WHERE PRODUCTO = ?");
            nuevoStatement.setString(1, nombre);
            int rowsDeleted = nuevoStatement.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Producto eliminado de la base de datos.");
                inventario.remove(nombre);
            } 
            else {
            System.out.println("No se encontró el producto en la base de datos.");
            }
        } 
        catch (SQLException e) {
            System.out.println("No se puede eliminar el producto: " + e.getMessage());
    }
}
    

}
