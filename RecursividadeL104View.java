//4. Crie uma função recursiva que exiba o total de elementos negativos de um vetor de inteiros, de N
//posições, passado como parâmetro:
//O código deve trazer como comentários:
//A condição de parada
//Como escrever a função para o termo n em função do termo anterior

package view;

import javax.swing.JOptionPane;
import controller.RecursividadeL104Controller;

public class RecursividadeL104View {

	public static void main(String[] args) {
		
		RecursividadeL104Controller m = new RecursividadeL104Controller();
		
		int tamanho = Integer.parseInt(JOptionPane.showInputDialog("Digite o tamanho do vetor: "));
		int vetor[] = new int[tamanho];
		for (int i= 0 ; i < tamanho; i++) {
			vetor[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do vetor na posição " +i+ ": "));			
		}
		int indice = tamanho-1;
		int qte = 0;
		JOptionPane.showMessageDialog(null, "Existem " +m.QteNegativos(vetor, indice, qte)+ " elementos negativos no vetor");
	}

}
