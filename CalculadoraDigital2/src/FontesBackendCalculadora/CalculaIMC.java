package FontesBackendCalculadora;

public class CalculaIMC {
	
	public double calcularIMC(double peso, double quadradoAltura) {
		double resultado = 0;
		Calculadora calc = new Calculadora();
		resultado = calc.dividir(peso, quadradoAltura);
		return resultado;
	}

}
