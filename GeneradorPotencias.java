import java.util.Scanner;

public class GeneradorPotencias {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);


	System.out.print("Introduce el número base: ");
	int base = sc.nextInt();

	System.out.print("Introduce la potencia máxima: ");
	int potenciaMax = sc.nextInt();

	System.out.println("\nSecuencia de potencias:");
	for (int i = 1; i <= potenciaMax; i++) {
		double resultado = Math.pow(base, i);
		System.out.println(base + "^" + i + " = " + resultado);
	}
	sc.close();
	}
}