package relacaoClasse.associacao;

public class Estudante {

	private String nome;

	public Estudante(String nome, Universidade universidade) {
		this.nome = nome;

	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

}
