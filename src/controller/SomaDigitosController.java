/*
 * Exercicio de Recursividade, somatória dos números que formam o valor digitado
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */


package controller;

public class SomaDigitosController {

	public SomaDigitosController() {
		super();
	}

	public int somarDigitos(int n) {
		// Condição de parada: quando o número for fatiado até chegar a zero, 
		// não há mais nada para somar. Retornamos 0.
		if (n == 0) {
			return 0;
		} 
		// Passo recursivo: pegamos o último dígito (n % 10) e SOMAMOS com 
		// o resultado da função passando o resto do número (n / 10).
		else {
			return (n % 10) + somarDigitos(n / 10);
		}
	}
}