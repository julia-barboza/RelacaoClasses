package relacaoClasse.composicao;

public class MainLivro {

	public static void main(String[] args) {
		Livro livro = new Livro("Java Essencial", "Maria Silva");

		System.out.println("Livro: " + livro.getTitulo());
		System.out.println("Autor: " + livro.getAutor().getNome());
	}
}
