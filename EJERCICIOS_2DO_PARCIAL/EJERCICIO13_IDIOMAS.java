import java.util.Scanner;
public class EJERCICIO13_IDIOMAS{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int [][]alumnos=new int[3][4];
		for (int i=1;i<=12;i++){
		System.out.println("--Indique el nivel del estudiante :"+i);
		System.out.println("NIVEL  -1=Basico");
		System.out.println("NIVEL  -2=Medio");
		System.out.println("NIVEL  -3=Perfeccionando");
		int nivel = sc.nextInt();
		System.out.println("--Indique el idioma del estudiante :"+i);
		System.out.println("-1=Ingles");
		System.out.println("-2=Frances");
		System.out.println("-3=Aleman");
		System.out.println("-4=Ruso");
		int idioma= sc.nextInt();
			if(nivel>=1 && nivel<=3 && idioma>=1 && idioma<=4){
				alumnos[nivel-1][idioma-1]=alumnos[nivel-1][idioma-1]+1;
			}else{
				System.out.println("Dato no validoo");
			}
		}
		        String[] niveles={"Basico","Medio","Perfeccionando"};
			String[] idiomas={"Ingles","Frances","Aleman","Ruso"};
			System.out.println("\n--- Distribución de alumnos por nivel e idioma ---");
		System.out.println("Esta es la distribucion de alumnos por su nivel de idioma");
			for(int i=0;i<3;i++){
				System.out.println ("nivel "+niveles[i]+":");
			for(int j=0;j<4;j++){
					System.out.println(" "+idiomas[j]+" :" + alumnos[i][j]+" ");
				}
			 System.out.println();
			}
		sc.close();
		}
}	