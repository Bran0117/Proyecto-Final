
package ejercicios.proyectoprogcs;

import ejercicios.proyectoprogcs.GUI.Principal;
import java.util.Map;
import java.util.TreeMap;

public class ProyectoProgCS {

    public static void main(String[] args) {
        TreeMap<String, Producto> inventario = new TreeMap<>();
        Inventario nuevoinventario = new Inventario("", "", inventario);
        //nuevoinventario.registrarProducto("nombre", "codigo", 1000, 5, "descripcion", inventario);
        //nuevoinventario.registrarProducto("nombre2", "codigo", 1900, 2, "descripcion", inventario);
        //nuevoinventario.registrarProducto("nombre3", "codigo", 1550, 7, "descripcion", inventario);
        //nuevoinventario.registrarProducto("nombre4", "codigo", 1080, 9, "descripcion", inventario);
        Principal loggeo = new Principal();
        loggeo.setVisible(true);
    }
}
