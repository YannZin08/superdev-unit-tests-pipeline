package br.com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQuantidadeTres() {
        // Arrange: preparar o cenário de teste
        CalculadoraPedidos calculadora = new CalculadoraPedidos();

        // Act: executar o cenário de teste
        double subtotal = calculadora.calcularSubtotal(10.00, 3);

        // Assert: verificar o resultado
        assertEquals(30.00, subtotal, 0.001);
    }
    @Test
    void deveCalcularSubtotalQuandoPrecoDezenoveENoventaQuantidadeDois(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double subtotal = calculadora.calcularSubtotal(19.90,2);
        assertEquals(39.80, subtotal, 0.001);
    }
    @Test
    void deveCalcularSubtotalQuandoPrecoDozeCinquentaQuantidadeTres(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double subtotal = calculadora.calcularSubtotal(12.50, 3);
        assertEquals(37.50, subtotal, 0.001);
    }
}