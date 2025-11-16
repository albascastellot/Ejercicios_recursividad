package ejercicios_recursividad;

public class UsaRecorrerArrays {

	public static void main (String[]args) throws Exception {
		
		//comprobamos el correcto funcionamiento de los dos métodos sumaArray (iterativo y recursivo)
		// mostrando por pantalla el resultado de sumar los 10 primeros elementos de la serie aritmética
		//sumatorio desde i=1 hasta n=10 de los i -> 1+2+3+4+5+6+7+8+9+10
		
		int[] array = {1,2,3,4,5,6,7,8,9,10};
		
		Ej_2_3_RecorrerArrays ej = new Ej_2_3_RecorrerArrays();
		System.out.println("La suma usando el método iterativo es igual a " + ej.sumaArrayIterativo(array));
		System.out.println("La suma usando el método recursivo es igual a " + ej.sumaArrayRecursivo(array));
		
	}
}
