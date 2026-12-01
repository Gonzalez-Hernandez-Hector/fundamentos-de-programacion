import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class problema2 {

    static BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        String[] opciones = {
            "Productos",
            "Punto de Venta",
            "Inventario",
            "Ventas",
            "Salida"
        };

        int opcionSeleccionada;

        do {
            MostrarMenu(opciones);
            opcionSeleccionada = leerOpcionValidada(opciones.length);
            ejecutarOpcion(opcionSeleccionada);
        } while (opcionSeleccionada != 5);
    }

    public static void MostrarMenu(String opciones[]) {
        System.out.println("=======================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    public static String leerTexto(String mensaje) throws IOException {
        System.out.print(mensaje);
        String linea = lector.readLine();
        return (linea != null) ? linea : "";
    }

    public static int leerOpcionValidada(int totalOpciones) throws IOException {
        while (true) {
            String entrada = leerTexto("Seleccione una opcion: ");

            if (entrada.trim().isEmpty()) {
                System.out.println("Error: La opcion no puede estar vacia. Intente de nuevo.");
                continue;
            }

            entrada = entrada.trim();

            if (!entrada.matches("-?\\d+")) {
                System.out.println("Error: Opcion fuera de rango. Ingrese un numero del 1 al " + totalOpciones + ".");
                continue;
            }

            int opcion = Integer.parseInt(entrada);

            if (opcion < 1 || opcion > totalOpciones) {
                System.out.println("Error: Opcion fuera de rango. Ingrese un numero del 1 al " + totalOpciones + ".");
                continue;
            }

            return opcion;
        }
    }

    public static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                break;
            case 2:
                System.out.println("Menu Punto de Venta");
                break;
            case 3:
                System.out.println("Menu Inventario");
                break;
            case 4:
                System.out.println("Menu Ventas");
                break;
            case 5:
                System.out.println("Salida del Sistema");
                break;
        }
    }
}