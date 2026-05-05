package org.example;
import org.junit.Test;
import static org.junit.Assert.*;


public class CalculadoraTest {
    @Test
    public void testSuma(){
        int a=10;
        int b=20;
        Calculadora calculadora = new Calculadora();
        int resultado = calculadora.sumar(a,b);
        assertEquals(30,resultado);
    };

    @Test
    public void testResta(){
        int a=10;
        int b=20;

        Calculadora calculadora = new Calculadora();
        int resultado = calculadora.restar(a,b);
        assertEquals(-10,resultado);
    }
    @Test
    public void testMultiplicacion(){
        int a=10;
        int b=20;
        Calculadora calculadora = new Calculadora();
       int resultado = calculadora.multiplicar(a,b);
       assertEquals(200,resultado);
    }
    @Test
    public void testDivision(){
        double a = 10.0;
        double b = 20.0;
        Calculadora calculadora = new Calculadora();
        double resultado = calculadora.division(a,b);
        assertEquals(0.5,resultado,0.001);
    }
}
