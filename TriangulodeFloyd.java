import java.util.Scanner;

public class TriangulodeFloyd {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

	System.out.print("Introduce la altura del triángulo de Floyd: ");
	int altura = sc.nextInt();

	int numero = 1;

	System.out.println("\nTriángulo de Floyd:\n");

	for (int fila = 1; fila <= altura; fila++) {
		for (int col = 1; col <= fila; col++) {
		System.out.print(numero + "\t");
		numero++;
	}
		System.out.println();
	}

	sc.close();
	}
}