package factorial;

public class Factorial {
	public int calculaFactorial(int valor) throws Exception{
		if(valor<0)
			throw new Exception("No se puede introducir un valor negativo");
		return valor * calculaFactorial(valor-1);
			
	}

}
