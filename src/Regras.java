import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Regras {

	public static void main(String[] args) {
		// Regras ao utilizar expressoes lambdas
		// parenteses opcionais

		List<Integer> listaNum = Arrays.asList(1, 2, 3, 4, 100, 8);
		List<Integer> numPar = new ArrayList<>();

		final int i =10; // é acessivel em uma expressao lambda pois outra nao é acessive,l
		//int i = 10; tmb é uma final pois o valor e fixo 
		// i++; aqui nao é possivel pois o valor nao é fixo
		
		// tirou os parenteses
		listaNum.forEach(numero -> {
			System.out.println("Valor de i: " + i);
			if (numero % 2 == 0) {
				numPar.add(numero);
			}
		});
		// usou o parenteses pois tem um tipo especifico
		//tmb nao é necessario utilizar as {} pois é opcional
		listaNum.forEach((Integer numero) -> {
			if (numero % 2 == 0)
				numPar.add(numero);

		});

		// chaves opcionais
		System.out.println("Numeros Pares: " + numPar);
	}

}
