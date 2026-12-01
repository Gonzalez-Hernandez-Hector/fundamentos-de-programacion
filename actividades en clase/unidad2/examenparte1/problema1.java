import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class problema1 {

    static BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        String[][] productos = new String[10][4];
        leerProductos(productos);
        procesarInventario(productos);
    }

    public static void leerProductos(String[][] productos) throws IOException {
        for (int i = 0; i < 10; i++) {
            System.out.println("--- Producto " + (i + 1) + " ---");
            productos[i][0] = leerDato("Codigo: ");
            productos[i][1] = leerDato("Nombre: ");
            productos[i][2] = leerDato("Precio: ");
            productos[i][3] = leerDato("Cantidad: ");
        }
    }

    public static String leerDato(String mensaje) throws IOException {
        System.out.print(mensaje);
        String linea = lector.readLine();
        return (linea != null) ? linea : "";
    }

    public static void procesarInventario(String[][] productos) {
        int stockTotal = 0;
        int productosAgotados = 0;
        int mayorStock = convertirEntero(productos[0][3]);
        String codigoMayor = productos[0][0];

        for (int i = 0; i < 10; i++) {
            int cantidad = convertirEntero(productos[i][3]);
            stockTotal = stockTotal + cantidad;

            if (cantidad <= 0) {
                productosAgotados = productosAgotados + 1;
            }

            if (cantidad > mayorStock) {
                mayorStock = cantidad;
                codigoMayor = productos[i][0];
            }
        }

        System.out.println("Stock Total = " + stockTotal);
        System.out.println("Productos Agotados = " + productosAgotados);
        System.out.println("Mayor Stock = " + mayorStock);
        System.out.println("Codigo Mayor Stock = " + codigoMayor);
    }

    public static int convertirEntero(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return 0;
        }
        return Integer.parseInt(valor.trim());
    }
}