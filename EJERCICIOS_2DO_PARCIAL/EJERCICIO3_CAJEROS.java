import java.util.Scanner;
public class EJERCICIO3_CAJEROS{
	public static void main (String args []){
	Scanner sc = new Scanner(System.in);
	int opcion;
	char continuar='s';
	double adeudo=1000.0;
		while(continuar == 's' || continuar == 'S'){
		System.out.println("--Bienvenido al cajero de servicio de energia electrica CFE--");
		System.out.println("--¿Que desea realizar?");
		System.out.println("1. Consulta");
		System.out.println("2. Pago del mes");
		System.out.println("3. Pago de adeudo");
		System.out.println("4. Salir");
		opcion=sc.nextInt();
			if(opcion==1){
					System.out.println("Su adeudo total es de : "+ adeudo);
			}else if(opcion==2){
					System.out.println("Pago del mes realizado le resta un adeudo de : "+ adeudo);
			}else if(opcion==3){
					System.out.println("Pago del adeudo realizado");
			}else if(opcion==4){
					System.out.println("Gracias por utilizar el servicio");
					break;
			}else{
				System.out.println("Opcion no valida");
			}
				System.out.println("Desea continuar con otra operacion? (s/n):");
				continuar = sc.next().charAt(0);
			}
				System.out.println("Programa terminado hasta luego");
	sc.close();
	}
}