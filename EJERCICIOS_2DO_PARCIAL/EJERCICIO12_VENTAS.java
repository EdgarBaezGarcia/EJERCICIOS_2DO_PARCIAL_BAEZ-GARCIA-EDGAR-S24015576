import java.util.Scanner;
public class EJERCICIO12_VENTAS{
	public static void main(String [] args){
	Scanner sc=new Scanner(System.in);
	double [] ventas=new double[7];
	double total=0;
	int diamayor=0;
	double ventamayor=0;
		for(int i=0;i<ventas.length;i++){
		System.out.println("Ingresa tu venta del dia "+(i+1)+": ");
		ventas[i]=sc.nextDouble();
		total=total+ventas[i];
		if(i==0||ventas[i]>ventamayor){
		ventamayor=ventas[i];
		diamayor=i;
		}
	}
	System.out.println("--La venta total de la semana es :"+total);
	System.out.println("--El dia con la mayor venta es el :"+(diamayor+1)+ " con la cantidad de "+ventamayor);
	sc.close();
	}
}