package br.com.superdev;

public class CalculadoraPedidos {

    public double calcularSubtotal(double precoUnitario, int quantidade) {
        double subtotal = precoUnitario * quantidade;
        // Arredonda para 2 casas decimais (centavos)
        return Math.round(subtotal * 100) / 100.0;

    }
    /*
     * git checkout main
     * git pull origin main
     * git checkout -b feature/calculadora-pedidos
     * */

    public double calcularDesconto(double valor, double percentual) {
        double desconto = valor * percentual / 100;
        return Math.round(desconto * 100) / 100.0;
    }

    public double calcularValorFinal(double precoUnitario, int quantidade, double percentualDesconto) {
        double percentualAplicado = percentualDesconto;
        if (quantidade >= 10) {
            percentualAplicado = percentualAplicado + 5;
        }
        if (percentualAplicado > 50) {
            percentualAplicado = 50;
        }

        double subtotal = calcularSubtotal(precoUnitario, quantidade);
        double desconto = calcularDesconto(subtotal, percentualAplicado);
        double valorFinal = subtotal - desconto;
        return Math.round(valorFinal * 100) / 100.0;
    }
}
