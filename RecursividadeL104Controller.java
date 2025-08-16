package controller;

public class RecursividadeL104Controller {

	public int QteNegativos(int[] vetor, int indice, int qte) {
		if (indice == -1) { // Foi definida assim pois todo vetor, independentemente do tamanho, sempre
			                // chegará ao índica 0 se tiver seu índice sendo subtraído a cada 1 unidade e,
                            // para que o algoritmo também análise o índice 0, foi escolhido o valor de -1
                            // e assim todos os elementos teriam sido análisados e seria possível indicar 
                            // a quantidade de elementos negativos.
			return qte;
		}
		else {
			if (vetor[indice] < 0) {
				qte++;
			}
			return QteNegativos(vetor,indice - 1, qte);
			               // A função retorna o vetor, com os valores a serem analisados, o índice, que
			               // indica a posição que está sendo analisada e que é subtraído uma unidade
			               // a cada recursão, e a variável qte, que é incrementada a cada valor 
			               // negativo encontrado.
		}
		
	}
}
