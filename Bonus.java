package aulaCondicional2;

import java.util.Scanner;

public class Bonus {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
	
	
	System.out.println("Informe quantos anos de empresa você tem?: ");
	int anos = ler.nextInt();
	
	System.out.println(3>= anos ? "Você tem 5% de bônus" : "Você tem 7% de bônus");

	
	
	
ler.close();
	}

}
