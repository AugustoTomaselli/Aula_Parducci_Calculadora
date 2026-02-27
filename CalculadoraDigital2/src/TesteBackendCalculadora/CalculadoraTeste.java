package TesteBackendCalculadora;


import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import FontesBackendCalculadora.Calculadora;

public class CalculadoraTeste {
	
	private static int contadorTeste = 0;
	private String nomeTeste;
	private double resultadoReal = 0;
	
	 private Calculadora calculadora = new Calculadora();
	
	//preparação do teste
	@Before
	public void prepararTeste() {
		nomeTeste = "Teste de somar 4 com 4";
    	contadorTeste = contadorTeste + 1;
        System.out.println("Iniciando o teste numero " + contadorTeste);
		
	}
	
	//Encerramento do teste
	@After
	public void encerrarteste() {
		System.out.print(nomeTeste);
        System.out.print(" - resultado = ");
        System.out.println(resultadoReal);
	}

    


    @Test
    public void testeSoma4Com4() {
    	
    	nomeTeste = "Teste de somar 4 com 4";
    	contadorTeste = contadorTeste + 1;
        System.out.println("Iniciando o teste numero" + contadorTeste);

        int resultadoEsperado = 8;
         resultadoReal = calculadora.somar(4, 4);  
        assertEquals(resultadoEsperado, resultadoReal, 0);
    }

    @Test
    public void testeSubtracao10Com3() {
    	nomeTeste = "Teste de subtrair 10 com 3";
        int resultadoEsperado = 7;
         resultadoReal = calculadora.subtrair(10, 3);
        assertEquals(resultadoEsperado, resultadoReal, 0);
    }

    @Test
    public void testeMultiplicacao3Com5() {
    	nomeTeste = "Teste de multiplicar 3 com 5";
        int resultadoEsperado = 15;
        resultadoReal = calculadora.multiplicar(3, 5);
        assertEquals(resultadoEsperado, resultadoReal, 0);
    }

    @Test
    public void testeDivisao20Com4() {
    	nomeTeste = "Teste de dividir 20 com 4";
        int resultadoEsperado = 5;
        resultadoReal = calculadora.dividir(20, 4);
        assertEquals(resultadoEsperado, resultadoReal, 0);
    }
}
