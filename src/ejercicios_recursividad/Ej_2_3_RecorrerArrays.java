package ejercicios_recursividad;

public class Ej_2_3_RecorrerArrays {
	/**
	 * 
	 * @param array
	 * @return
	 * @throws Exception
	 */

	public int sumaArrayIterativo(int[] array) throws Exception{
		if(array == null || array.length == 0)
			throw new Exception ("El array es nulo o está vacío.");
		int suma = 0;
		for(int n: array)
			suma+= n;
		return suma;
	}
	
	/**
	 * Método fachada de la recursividad
	 * @param array array de enteros cuyos elementos vamos a sumar
	 * @return la suma de todos los elementos del array
	 * @throws Exception 
	 */
	public int sumaArrayRecursivo (int[] array) throws Exception{
		if(array == null || array.length == 0)
			throw new Exception ("El array es nulo o está vacío.");
		return sumaArrayRecursivo(array, 0);
	}
	
	/**
	 * Método recursivo
	 * @param array
	 * @param indice
	 * @return la suma de todos los elementos del array desde un cierto n
	 */
	private int sumaArrayRecursivo (int[] array, int indice){
		//paso recursivo
		if(indice == array.length-1)
			return array[indice];
		//paso recursivo
		return array[indice]+sumaArrayRecursivo(array, indice+1);
	}
	
	/**la idea es preguntarle a cada casilla ¿cuanto da la suma de todos los elementos
	 * del array? y te dirá cada casilla: ni pajolera idea pero te puedo decir que será lo
	 * tengo almacenado yo + la suma de todo lo demás.
	 * El único elemento que no te va a vacilar y te va a decir realmente cuánto vale la suma
	 * es el último elemento del array (el de la ultima casilla, posicion length -1) porque 
	 * cuando llegue a ese elemento y le preguntes cuanto suman los elementos desde él hacia
	 * la derecha te va a decir que suman ÉL, es solo ÉL, no tiene mas elementos a su derecha 
	 * así que te dirá que la suma es igual a su valor
	 */
	
}
