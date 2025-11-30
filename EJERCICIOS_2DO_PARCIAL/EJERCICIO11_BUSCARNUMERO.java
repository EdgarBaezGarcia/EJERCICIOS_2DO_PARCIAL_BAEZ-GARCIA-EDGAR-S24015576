import java.util.Scanner;
public class EJERCICIO11_BUSCARNUMERO{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int[] numeros=new int [8];
		for(int i=0;i<numeros.length;i++){
			System.out.print("ingresa tu numero "+(i+1)+": ");
			numeros[i]=sc.nextInt();
		}
	System.out.println("¿Que numero deseas buscar?");
	int buscado=sc.nextInt();
	boolean existe=false;
		for(int i=0;i<numeros.length;i++){
			if(numeros[i]==buscado){
			existe=true;
		}
	}
	if(existe){
		System.out.println("El numero existe en el arreglo.");
	}else{
		System.out.println("El numero no existe en el arreglo.");
	}
	sc.close();
	}
}
