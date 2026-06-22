package trab_ed;

public class ArvoreLivros {
	No raiz;
	
	public ArvoreLivros() {
		raiz = null;
	}
	
	// Método de inserção
	public No inserir(No atual, Livro livro) {
		if (atual == null) {
			return new No(livro);
		}
		
		if (livro.compareTo(atual.livro) < 0) {
			atual.esquerda = inserir(atual.esquerda, livro);
		} else {
			atual.direita = inserir(atual.direita, livro);
		}
		
		return atual;
	}
	
	// Método em ordem (exibir em ordem alfabética)
	public void emOrdem(No atual) {
		if(atual != null) {
			emOrdem(atual.esquerda);
			
			System.out.println(atual.livro);
			
			emOrdem(atual.direita);
		}
	}
	
	// Pré ordem
	public void preOrdem(No atual) {
		if (atual != null) {
			System.out.println(atual.livro);
			
			preOrdem(atual.esquerda);
			
			preOrdem(atual.direita);
		}
	}
	
	// Pós ordem
	public void posOrdem(No atual) {
		if (atual != null) {
			posOrdem(atual.esquerda);
			posOrdem(atual.direita);
			
			System.out.println(atual.livro);
		}
	}
	
	// Método para buscar um livro
	public Livro buscar(No atual, String titulo) {
		if (atual == null) {
			return null;
		}
		
		int comparacao = titulo.compareToIgnoreCase(atual.livro.getTitulo());
	
		if (comparacao == 0) {
			return atual.livro;
		}
		
		if (comparacao < 0) {
			return buscar(atual.esquerda, titulo);
		}
		
		return buscar(atual.direita, titulo);
	}
	
	// Encontrar o menor valor da subárvore direita
	public No menorValor(No atual) {
		while (atual.esquerda != null) {
			atual = atual.esquerda;
		}
		
		return atual;
	}
	
	// Método para remover livro pelo titulo
	public No remover(No atual, String titulo) {
		if (atual == null) {
			return null;
		}
		
		int comparacao = titulo.compareToIgnoreCase(atual.livro.getTitulo());
		
		if (comparacao < 0) {
			atual.esquerda = remover(atual.esquerda, titulo);
		} else if (comparacao > 0) {
			atual.direita = remover(atual.direita, titulo);
		} else {
			// Tratamento se for nó folha
			if(atual.esquerda == null && atual.direita == null) {
				return null;
			}
			
			// Tratamento se possuir apenas filho direito
			if (atual.esquerda == null) {
				return atual.direita;
			}
			
			// Tratamento se possuir apenas filho esquerdo
			if (atual.direita == null) {
				return atual.esquerda;
			}
			
			// Tratamento caso possua 2 filhos
			No sucessor = menorValor(atual.direita);
			
			atual.livro = sucessor.livro;
			
			atual.direita = remover(atual.direita, sucessor.livro.getTitulo());
		}
		
		return atual;
	}
}
