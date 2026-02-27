package FontesBackendCalculadora;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class CalculaIMCTest {

    private CalculaIMC calculaIMC;

    @Before
    public void setUp() {
        calculaIMC = new CalculaIMC();
    }

    @Test
    public void testCalcularIMC_Exemplo1() {
        double peso = 80.0;
        double altura = 1.8;
        double quadradoAltura = altura * altura;

        double resultadoEsperado = 80.0 / (1.8 * 1.8); // 24.6913
        double resultado = calculaIMC.calcularIMC(peso, quadradoAltura);

        assertEquals(resultadoEsperado, resultado, 0.0001);
    }

    @Test
    public void testCalcularIMC_Exemplo2() {
        double peso = 55.0;
        double altura = 1.6;
        double quadradoAltura = altura * altura;

        double resultadoEsperado = 55.0 / (1.6 * 1.6); // 21.4843
        double resultado = calculaIMC.calcularIMC(peso, quadradoAltura);

        assertEquals(resultadoEsperado, resultado, 0.0001);
    }
}

	

