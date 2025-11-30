import java.util.Scanner;
public class EJERCICIO14_SUELDOS{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	String[] nombres=new String[4];
	double[][] sueldos=new double[4][3];
	double[] totales=new double[4];
	double totalgeneral=0.0;
		for(int i=0;i<4;i++){
			System.out.print("--Ingrese el nombre del empleado "+(i+1)+": ");
			nombres[i]=sc.next();
				for(int j=0;j<3;j++){
				System.out.print("--Ahora ingrese su sueldo del mes "+(j+1)+" de "+nombres[i]+": ");
				sueldos[i][j]=sc.nextDouble();
				totales[i]=totales[i]+sueldos[i][j];
				}
				totalgeneral=totalgeneral+totales[i];
		}
		int indicemayor=0;
			for(int i=1;i<4;i++){
				if(totales[i]>totales[indicemayor]){
				indicemayor=i;
			}
				}
		System.out.println("--El Total pagado en sueldos a todos los empleados en 3 meses: "+totalgeneral);
		System.out.println("El empleado con mayor ingreso acumulado es : "+nombres[indicemayor]+" con un total de : "+totales[indicemayor]);
	sc.close();
	}
}
