import java.util.Scanner;
public class EJERCICIO15_TEMPERATURAS{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	String [] paises=new String[4];
	double [][] temperaturas=new double[4][3];
	double [] medias=new double[4];
		for (int i=0;i<4;i++){
			System.out.println("--Ingrese el nombre del pais :"+(i+1)+": ");
			paises[i]=sc.next();
			for(int j=0;j<3;j++){
				System.out.println("--Ingrese ahora la temperatura mensual "+(j+1)+ " de " + paises[i]+" : ");
				temperaturas[i][j]=sc.nextDouble();
			}
		}
		System.out.println ("Temperaturas Reegistradas :");
			for(int i=0;i<4;i++){
				System.out.print(paises[i]+": ");
				double suma=0.0;
					for(int j=0;j<3;j++){
						System.out.print(temperaturas[i][j]+" ");
						suma=suma+temperaturas[i][j];
					}
				medias[i]=suma/3.0;
				System.out.println();
			}
		System.out.println("--La temperatura media trimestral por cada pais");
			for(int i=0;i<4;i++){
			System.out.println(paises[i]+": "+medias[i]);
			}
		int indicemayor=0;
			for(int i=1;i<4;i++){
				if(medias[i]>medias[indicemayor]){
				indicemayor=i;
				}
			}
		System.out.println("El pais con la mayor temperatura Trimestral es : " +paises[indicemayor]+ " con " + medias[indicemayor]);
	sc.close();
	}
}