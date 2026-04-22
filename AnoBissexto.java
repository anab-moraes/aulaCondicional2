package aulaCondicional2;

import java.util.Scanner;

public class AnoBissexto {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe o ano");
		int ano = ler.nextInt();
		
		System.out.println((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0) ? "O ano é bissexto" : "O ano não é bissexto");
		
ler.close();
	}

}
