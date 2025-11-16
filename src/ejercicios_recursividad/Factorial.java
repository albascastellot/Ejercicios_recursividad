package ejercicios_recursividad;

public class Factorial {

	 //MÉTODO ITERATIVO (con bucles) para calcular el factorial de un nº entero n.
	//lanza excepcion si n es negativo
	 public int factorialIterativo (int n) throws Exception{
		 if(n<0)
			 throw new Exception("No se puede calcular el factorial de un número negativo.");
		 int factorial = 1;
		 for(int i=1; i<=n; i++) 
			 factorial *= i;
		 return factorial; 
	 }
	 
	 //MÉTODO RECURSIVO
	 public int factorialRecursivo (int n) throws Exception{
		 if(n<0)
			 throw new Exception("No se puede calcular el factorial de un número negativo.");
		//caso base
		 int factorial = 0;
		 if(n==0 || n==1)
			 factorial = 1;
		 
		//paso recursivo
		factorial = n*factorialRecursivo(n-1);
		 
		 return factorial;
	 }
}
