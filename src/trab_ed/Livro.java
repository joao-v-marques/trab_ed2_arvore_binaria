package trab_ed;

public class Livro implements Comparable<Livro> {
	private String titulo;
	private String autor;
	private int ano;

	public Livro(String titulo, String autor, int ano) {
		this.titulo = titulo;
		this.autor = autor;
		this.ano = ano;
	}
	
	@Override
	public String toString() {
		return "Titulo: " + titulo + ", Autor: " + autor + ", Ano: " + ano;
	}
	
	@Override
	public int compareTo(Livro outro) {
		return this.titulo.compareToIgnoreCase(outro.titulo);
	}

	// Getters e Setters
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}
}
