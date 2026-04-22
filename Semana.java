package aulaCondicional2;

import java.util.Scanner;

public class Semana {

	public static void main(String[] args) {
	 Scanner ler = new Scanner(System.in);
	 
	 
	 System.out.println("Informe um número entre 1 a 7");
	 int dia = ler.nextInt();
	 
	 switch (dia) {
	 case 1:
		 System.out.println("Domingo");
		 break;
	 case 2:
		 System.out.println("Segunda");
		 break;
	 case 3:
		 System.out.println("Terça");
		 break;
	 case 4:
		 System.out.println("Quarta");
		 break;
	 case 5:
		 System.out.println("Quinta");
		 break;
	 case 6:
		 System.out.println("Sexta");
		 break;
	 case 7:
		 System.out.println("Sábado");
		 break;
	 default:
		 System.out.println("O número é inválido! Por favor digite um número entre 1 a 7");			 
	 }
ler.close();
	}

}
