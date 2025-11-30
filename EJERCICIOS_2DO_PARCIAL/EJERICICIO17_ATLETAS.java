import java.util.Scanner;
public class EJERICICIO17_ATLETAS{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Numero de atletas: ");
	int n=sc.nextInt();
	String[][] datos=new String[n][3];
	double[] tiempos=new double[n];
		for(int i=0;i<n;i++){
			System.out.print("--Ingresa el nombre del atleta "+(i+1)+": ");
			datos[i][0]=sc.next();
			System.out.print("--Ingresa el apellido del atleta "+(i+1)+": ");
			datos[i][1]=sc.next();
				System.out.print("--Especialidad del atleta "+(i+1)+": ");
				datos[i][2]=sc.next();
				System.out.print("Tiempo registrado (segundos) del atleta "+(i+1)+": ");
 				tiempos[i]=sc.nextDouble();
		}
				int indiceMejor=0;
					for(int i=1;i<n;i++){
						if(tiempos[i]<tiempos[indiceMejor]){
						indiceMejor=i;
						}
					}
			System.out.println("Nombre Apellido Especialidad Tiempo(s)");
				for(int i=0;i<n;i++){
					System.out.println(datos[i][0]+" "+datos[i][1]+" "+datos[i][2]+" "+tiempos[i]);
				}
				System.out.println("Mejor tiempo: "+datos[indiceMejor][0]+" "+datos[indiceMejor][1]+" con "+tiempos[indiceMejor]+" segundos");
	sc.close();
	}
}
