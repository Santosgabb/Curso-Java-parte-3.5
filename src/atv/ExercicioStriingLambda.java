package atv;

import java.util.ArrayList;
import java.util.List;

public class ExercicioStriingLambda {

	public static void main(String[] args) {
		//Criação do Array
		List<String> listaFrutas = new ArrayList<>();
		
		//add elementos
		
		listaFrutas.add("Maça");
		listaFrutas.add("Banana");
		listaFrutas.add("Goiaba");
		listaFrutas.add("Maracuja");
		
		//reovendo elementos que tem mais de 6 caractere
		listaFrutas.removeIf(s ->s.length() > 6);
		System.out.println(listaFrutas);
		
		//add elemento com indice
		listaFrutas.add(0, "Uva");
		
		System.out.println("Exibindo todos os elementos: ");
		listaFrutas.forEach(System.out::println);
		
	}

}
