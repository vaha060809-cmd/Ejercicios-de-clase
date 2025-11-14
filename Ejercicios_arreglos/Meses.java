import java.util.Scanner;
public class Meses{
	public static void main(String args[]){
	int mes[]=new int[12];
	Scanner sc=new Scanner(System.in);
		for(int dia=0;dia<12;dia++){
		System.out.println("Introduce los dia del mes: ");
		mes[dia]=sc.nextInt();
		}
		for(int j=0;j<12;j++){
		System.out.println("los dias de los meses son: " + mes[j]);



		}
	}
}