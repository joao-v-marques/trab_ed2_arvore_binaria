package trab_ed;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		ArvoreLivros arvore = new ArvoreLivros();
		
		// Populando automaticamente com 8 livros
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("Código Limpo", "Robert C. Martin", 2008));
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("Entendendo Algoritmos", "Aditya Bhargava", 2017));
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("O Programador Pragmatico", "Andrew Hunt", 1999));
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("Java: Como Programar", "Paul Deitel", 2016));
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("Use a Cabeça Java", "Kathy Sierra", 2005));
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("Padrões de Projeto", "Erich Gamma", 1994));
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("Arquitetura Limpa", "Robert C. Martin", 2017));
		arvore.raiz = arvore.inserir(arvore.raiz, new Livro("Refatoração", "Martin Fowler", 1999));
		
		int opcao;
		
		do {
			System.out.println("\n===== CATÁLOGO DE LIVROS =====");
            System.out.println("1 - Inserir livro");
            System.out.println("2 - Buscar por titulo");
            System.out.println("3 - Remover livro");
            System.out.println("4 - Exibir em ordem");
            System.out.println("5 - Exibir pré-ordem");
            System.out.println("6 - Exibir pós-ordem");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
            	case 1:
            		System.out.print("Digite o título que deseja inserir: ");
            		String titulo = scanner.nextLine();
            		
            		System.out.print("Digite o autor do livro: ");
            		String autor = scanner.nextLine();
            		
            		System.out.print("Digite o ano do livro: ");
            		int ano = scanner.nextInt();
            		scanner.nextLine();
            		
            		Livro novoLivro = new Livro(titulo, autor, ano);
            		
            		arvore.raiz = arvore.inserir(arvore.raiz, novoLivro);
            		
            		System.out.println("Livro inserido com sucesso!");
            		
            		break;
            		
            	case 2:
            		System.out.print("Digite o título do livro: ");
            		titulo = scanner.nextLine();
            		
            		Livro encontrado = arvore.buscar(arvore.raiz, titulo);
            		
            		if (encontrado != null) {
            			System.out.println("\nLivro Encontrado:");
            			System.out.println(encontrado);
            		} else {
            			System.out.println("Livro não encontrado.");
            		}
            		
            		break;
            		
            	case 3:
            		System.out.print("Titulo do livro a remover: ");
            		titulo = scanner.nextLine();
            		
            		arvore.raiz = arvore.remover(arvore.raiz, titulo);
            		
            		System.out.println("Remoção concluída.");
            		
            		break;
            		
            	case 4:
            		System.out.println("\nLivros em ordem alfabética:");
            		arvore.emOrdem(arvore.raiz);
            		
            		break;
            		
            	case 5:
            		System.out.println("\nPré-ordem");
            		arvore.preOrdem(arvore.raiz);
            		
            		break;
            		
            	case 6:
            		System.out.println("\nPós-ordem:");
            		arvore.posOrdem(arvore.raiz);
            		
            		break;
            		
            	case 7:
            		System.out.println("Programa encerrado.");
            		break;
            		
            	default:
            		System.out.println("Opção inválida");
            }
		} while (opcao != 0);
		
		scanner.close();
	}
}
