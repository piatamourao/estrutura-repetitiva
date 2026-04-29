package estruturaderepeticao;

import java.util.Scanner;

public class segundarepeticao {

	public static void main(String[] args) {
		int numero, resultado;
		 Scanner ler = new Scanner(System.in);
		 System.out.println("informe o número para ver a tabuada");
		 numero = ler.nextInt();
		 for(int i =1; i <=10; i++) {
			 resultado = numero * i;
			 System.out.println(numero + "x" + i + "="+ resultado + "\n");
		 }

	}

}
