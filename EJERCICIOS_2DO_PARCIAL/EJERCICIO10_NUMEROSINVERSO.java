import java.util.Scanner;
public class EJERCICIO10_NUMEROSINVERSO{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int [] numeros=new int [10];
	for(int i=0;i<numeros.length;i++){
		System.out.println("Ingresa el numero "+(i+1)+": ");
		numeros[i]=sc.nextInt();
	}
	System.out.println("Los numeros ahora en orden inverso:");
	for(int i=numeros.length-1;i>=0;i--){
		System.out.println(numeros[i]);
	}
	sc.close();
	}
}