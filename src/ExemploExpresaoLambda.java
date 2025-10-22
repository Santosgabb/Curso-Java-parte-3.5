import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExemploExpresaoLambda {

	public static void main(String[] args) {
		// Como utilizar uma expressao Lambda
		List<Integer> listDEelmen = Arrays.asList(1, 2, 3, 4, 5);
		for (Integer ele : listDEelmen) {
			System.out.println(ele);
		}
		System.out.println();
		System.out.println("Expressao lamba a seguir");

		// agora utilizando uma expressao lamba
		List<Integer> listDois = Arrays.asList(1, 2, 3, 4, 5,100);
		listDois.forEach((Integer numo) -> System.out.println(numo));
		//Expressao lambda com corpo
		List<Integer> listaPares = new  ArrayList<>();
		listDois.forEach((Integer num) ->{
			if(num % 2 == 0) {
				listaPares.add(num);
			}
			});
		System.out.println("Numeros Pares: " + listaPares);
	}

}
