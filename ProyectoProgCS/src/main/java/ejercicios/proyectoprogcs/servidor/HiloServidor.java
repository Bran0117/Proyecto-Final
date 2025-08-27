
package ejercicios.proyectoprogcs.servidor;


import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.JTextArea;

public class HiloServidor extends Thread{
    private JTextArea texto;
    private int puerto;

    public HiloServidor(JTextArea texto, int puerto) {
        this.texto = texto;
        this.puerto = puerto;
    }

    public JTextArea getTexto() {
        return texto;
    }

    public void setTexto(JTextArea texto) {
        this.texto = texto;
    }

    public int getPuerto() {
        return puerto;
    }

    public void setPuerto(int puerto) {
        this.puerto = puerto;
    }
    public void run() {
        ServerSocket vSocketServidor;
        this.texto.append("Iniciando servidor");
        try {
            vSocketServidor = new ServerSocket(this.puerto);
            Connection nuevaConexion = DriverManager.getConnection("jdbc:derby://localhost:1527/Inventario","abcd","1234");
            this.texto.append("\nServidor en linea");
            while(true){
                Socket vNuevoSocketCliente;
                vNuevoSocketCliente = vSocketServidor.accept();
                try (ObjectInputStream ois = new ObjectInputStream(vNuevoSocketCliente.getInputStream())) {
                    this.texto.append("\nNueva conexion recibida");
                    ejercicios.proyectoprogcs.Producto nProducto = (ejercicios.proyectoprogcs.Producto) ois.readObject();
                    String comando_Insert = "INSERT INTO TIENDA(PRODUCTO, PRECIO, CANTIDAD, DESCRIPCION) VALUES(?,?,?,?)";
                    PreparedStatement nuevoStatement = nuevaConexion.prepareStatement(comando_Insert);
                    nuevoStatement.setString(1, nProducto.getNombre());
                    nuevoStatement.setInt(2, nProducto.getPrecio());
                    nuevoStatement.setInt(3, nProducto.getCantidad());
                    nuevoStatement.setString(4, nProducto.getDescripcion());
                    nuevoStatement.executeUpdate();
                    this.texto.append("Completado");
                }
                vNuevoSocketCliente.close();
                this.texto.append("\nSe finalizo la conexion");
            }
        }
        catch(Exception ex){
            this.texto.append("\nHa ocurrido un error");
        }
    }
}
