/*
 * Exercicio de Recursividade, somatória dos números que formam o valor digitado
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package view;
import controller.SomaDigitosController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		SomaDigitosController ctrl = new SomaDigitosController();
		
		// Recebendo o número do usuário
		int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro para somar seus dígitos: "));
		
		// Guardamos o número original com o sinal (se houver) para mostrar na mensagem final
		int numeroOriginal = numero;
		
		// Convertendo para positivo para a matemática do % 10 funcionar perfeitamente
		numero = Math.abs(numero);

		// Chamando o método recursivo
		int resultado = ctrl.somarDigitos(numero);
		
		// Exibindo o resultado final
		JOptionPane.showMessageDialog(null, "A soma dos dígitos de " + numeroOriginal + " é: " + resultado);
	}
}