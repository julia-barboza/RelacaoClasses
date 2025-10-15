package relacaoClasse.composicao;

public class Livro {

	private String titulo;
	private Autor autor;

	public Livro(String titulo, String nomeAutor) {
		this.titulo = titulo;
		this.autor = new Autor(nomeAutor);
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Autor getAutor() {
		return autor;
	}
}
