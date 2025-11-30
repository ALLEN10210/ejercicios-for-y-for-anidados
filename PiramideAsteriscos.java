import java.util.Scanner;

public class PiramideAsteriscos {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

	System.out.print("Introduce la altura de la pirámide: ");
	int altura = sc.nextInt();

	System.out.println("\nPirámide centrada:\n");

	for (int fila = 1; fila <= altura; fila++) {

	for (int espacio = 1; espacio <= altura - fila; espacio++) {
		System.out.print(" ");
	}
	for (int asterisco = 1; asterisco <= (2 * fila - 1); asterisco++) {
		System.out.print("*");
	}
		System.out.println();
	}

	sc.close();
    }
}