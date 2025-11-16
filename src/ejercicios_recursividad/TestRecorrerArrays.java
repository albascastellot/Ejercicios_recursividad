package ejercicios_recursividad;

import static org.junit.Assert.*;

import org.junit.Test;

public class TestRecorrerArrays {

	@Test
	public void testRecorrerArrays() throws Exception {
		Ej_2_3_RecorrerArrays ej = new Ej_2_3_RecorrerArrays();
		int[] array = {1,2,3,4,5,6,7,8,9,10};
		assertEquals(55.0, ej.sumaArrayIterativo(array),0.0);
		assertEquals(55.0, ej.sumaArrayRecursivo(array),0.0);
	}

}
