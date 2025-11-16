package ejercicios_recursividad;

public class Ej_2_7_cuantasVeces {

	/**
	 * Determina cuántas veces aparece un cierto número entero en la lista de enteros.
	 * @param lista lista de enteros en que buscamos
	 * @param numero número buscado
	 * @return número de veces que aparece numero en lista. Si el número no está
	 * en la lista, devuelve 0.
	 */
	//FORMA ITERATIVA
	public int cuantasVecesIterativo(int[] lista, int numero) {
		int numVeces = 0;
		for(int num : lista) {
			if(num == numero)
				numVeces++;
		}
		return numVeces;
	}
	
	//FORMA RECURSIVA
	//metodo fachada
	public int cuantasVecesRecursivo (int[] lista, int numero) {
		return cuantasVecesRecursivo(lista, numero, 0);
	}
	//metodo recursivo
	public int cuantasVecesRecursivo (int[] lista, int numero, int indice) {
		//caso base
		if(indice==lista.length) {
			if(lista[indice]==numero)
				return 1;
			else
				return 0;
		}
		//paso recursivo
		else {
			if(lista[indice]==numero)
				return 1+cuantasVecesRecursivo(lista, numero, indice+1);
			else
				return cuantasVecesRecursivo(lista, numero, indice+1);
		}
		
	}
	
	
}
