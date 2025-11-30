import java.util.Scanner;
public class EJERCICIO16_ROPA{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int filas = 3;
	int columna = 3;
        
	String[][] inventario = new String[filas][columna];
	String[] nombresarticulos = {"Camisa", "Zapato", "Pantalón"};

	System.out.println("____Registro de ropa___");
	for (int i = 0; i < filas; i++) {
		inventario[i][0] = nombresarticulos[i];
		System.out.println("Ingresando características para: " + inventario[i][0]);
		System.out.print("  Talla: ");
		inventario[i][1] = sc.nextLine();
		System.out.print("  Color: ");
		inventario[i][2] = sc.nextLine();
	}
	System.out.println("\n--- Inventario Capturado ---");
	System.out.printf("%-15s | %-10s | %-10s\n", "Artículo", "Talla", "Color");
	System.out.println("__________________________________________");
	for (int i = 0; i < filas; i++) {
	System.out.printf("%-15s | %-10s | %-10s\n",inventario[i][0],inventario[i][1],inventario[i][2]);
	}
	}
}