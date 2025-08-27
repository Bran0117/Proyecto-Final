
package ejercicios.proyectoprogcs;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Test {

    public static void main(String[] args) {
        try {
            Producto nuevoproducto = new Producto("n", "12", 300, 8, "l");
            System.out.println("Objeto Producto creado: " + nuevoproducto);

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("test.txt"))) {
                System.out.println("Serializando objeto Producto...");
                oos.writeObject(nuevoproducto);
                System.out.println("Objeto Producto serializado correctamente.");
            } catch (IOException e) {
                System.out.println("Error al serializar el objeto Producto: " + e.getMessage());
            }

            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("test.txt"))) {
                System.out.println("Deserializando objeto Producto...");
                Producto nProducto = (Producto) ois.readObject();
                System.out.println("Objeto Producto deserializado: " + nProducto);
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error al deserializar el objeto Producto: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("No se puede registrar el producto: " + e.getMessage());
            }
    }
    
}
