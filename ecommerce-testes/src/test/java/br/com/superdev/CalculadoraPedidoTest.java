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

    // ===== calcularDesconto =====

    // R$ 100,00 com 10% -> desconto R$ 10,00
    @Test
    void deveCalcularDescontoQuandoValorCemEPercentualDez(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double desconto = calculadora.calcularDesconto(100.00, 10);
        assertEquals(10.00, desconto, 0.001);
    }
    // R$ 33,33 com 10% -> 3,333 arredonda para R$ 3,33
    @Test
    void deveArredondarDescontoParaDuasCasasDecimais(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double desconto = calculadora.calcularDesconto(33.33, 10);
        assertEquals(3.33, desconto, 0.001);
    }
    // R$ 50,00 com 0% -> desconto R$ 0,00
    @Test
    void deveRetornarDescontoZeroQuandoPercentualZero(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double desconto = calculadora.calcularDesconto(50.00, 0);
        assertEquals(0.00, desconto, 0.001);
    }

    // ===== calcularValorFinal =====

    // --- Cálculo básico (menos de 10 unidades e desconto até 50%) ---

    // Cenário 1: R$ 10,00 x 3 com 10% -> R$ 27,00
    @Test
    void deveCalcularValorFinalQuandoPrecoDezQuantidadeTresEDescontoDez(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(10.00, 3, 10);
        assertEquals(27.00, valorFinal, 0.001);
    }
    // Cenário 2: R$ 25,00 x 4 com 25% -> R$ 75,00
    @Test
    void deveCalcularValorFinalQuandoPrecoVinteECincoQuantidadeQuatroEDescontoVinteECinco(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(25.00, 4, 25);
        assertEquals(75.00, valorFinal, 0.001);
    }
    // Cenário 3: R$ 12,50 x 8 com 15% -> R$ 85,00 (8 unidades ainda sem bônus)
    @Test
    void deveCalcularValorFinalQuandoQuantidadeOitoSemDescontoPorVolume(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(12.50, 8, 15);
        assertEquals(85.00, valorFinal, 0.001);
    }

    // --- Fronteira do desconto por volume (9 x 10 unidades) ---

    // Cenário 4: R$ 10,00 x 9 com 10% -> R$ 81,00 (9 unidades NÃO ganham o bônus)
    @Test
    void naoDeveAplicarDescontoPorVolumeQuandoQuantidadeNove(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(10.00, 9, 10);
        assertEquals(81.00, valorFinal, 0.001);
    }
    // Cenário 5: R$ 10,00 x 10 com 10% -> 15% -> R$ 85,00 (10 unidades ganham o bônus)
    @Test
    void deveAplicarDescontoPorVolumeQuandoQuantidadeDez(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(10.00, 10, 10);
        assertEquals(85.00, valorFinal, 0.001);
    }

    // --- Fronteira do teto de desconto (50% x acima de 50%) ---

    // Cenário 6: R$ 20,00 x 5 com 50% -> R$ 50,00 (exatamente no teto)
    @Test
    void deveManterDescontoQuandoPercentualExatamenteCinquenta(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(20.00, 5, 50);
        assertEquals(50.00, valorFinal, 0.001);
    }
    // Cenário 7: R$ 20,00 x 5 com 60% -> 50% -> R$ 50,00 (acima do teto)
    @Test
    void deveLimitarDescontoEmCinquentaQuandoPercentualSessenta(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(20.00, 5, 60);
        assertEquals(50.00, valorFinal, 0.001);
    }

    // --- Combinação das duas regras ---

    // Cenário 8: R$ 10,00 x 10 com 48% -> 53% -> teto 50% -> R$ 50,00
    @Test
    void deveAplicarTetoDepoisDoDescontoPorVolume(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(10.00, 10, 48);
        assertEquals(50.00, valorFinal, 0.001);
    }

    // --- Cenários extras ---

    // Cenário 9: R$ 15,00 x 2 com 0% -> R$ 30,00
    @Test
    void deveCalcularValorFinalSemDescontoQuandoPercentualZero(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(15.00, 2, 0);
        assertEquals(30.00, valorFinal, 0.001);
    }
    // Cenário 10: R$ 50,00 x 1 com 20% -> R$ 40,00
    @Test
    void deveCalcularValorFinalQuandoQuantidadeUm(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(50.00, 1, 20);
        assertEquals(40.00, valorFinal, 0.001);
    }
    // Cenário 11: R$ 10,00 x 10 com 0% -> 5% -> R$ 95,00
    @Test
    void deveAplicarDescontoPorVolumeMesmoComPercentualZero(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(10.00, 10, 0);
        assertEquals(95.00, valorFinal, 0.001);
    }
    // Cenário 12: R$ 5,00 x 20 com 10% -> 15% (e não 20%) -> R$ 85,00
    @Test
    void naoDeveSomarBonusACadaDezUnidades(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(5.00, 20, 10);
        assertEquals(85.00, valorFinal, 0.001);
    }
    // Cenário 13: R$ 10,00 x 10 com 45% -> 50% -> R$ 50,00 (bônus chega exatamente no teto)
    @Test
    void deveManterCinquentaQuandoBonusChegaExatamenteNoTeto(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(10.00, 10, 45);
        assertEquals(50.00, valorFinal, 0.001);
    }
    // Cenário 14: R$ 20,00 x 5 com 100% -> 50% -> R$ 50,00 (nunca sai de graça)
    @Test
    void deveLimitarDescontoEmCinquentaQuandoPercentualCem(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(20.00, 5, 100);
        assertEquals(50.00, valorFinal, 0.001);
    }
    // Cenário 15: R$ 19,90 x 2 com 10% -> R$ 35,82 (centavos)
    @Test
    void deveCalcularValorFinalComCentavos(){
        CalculadoraPedidos calculadora = new CalculadoraPedidos();
        double valorFinal = calculadora.calcularValorFinal(19.90, 2, 10);
        assertEquals(35.82, valorFinal, 0.001);
    }
}
