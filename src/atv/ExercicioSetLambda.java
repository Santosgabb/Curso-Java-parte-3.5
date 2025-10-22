package atv;

import java.util.HashSet;
import java.util.Set;

public class ExercicioSetLambda {

	public static void main(String[] args) {
		// criação do set
		Set<Integer> num = new HashSet<>();

		// add elementos
		num.add(9);
		num.add(3);
		num.add(21);
		num.add(7);
		num.add(8);

		// expressao lambda
		num.removeIf(n -> n % 2 == 0);

		// saida
		System.out.println("Numeros Impares: "+num);
	}

}
