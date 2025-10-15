package relacaoClasse.composicao;

public class Main {
	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa("Thiago", 80);

		System.out.println(pessoa.getNome() + " tem a média de " + pessoa.getCoracao() + " batimentos");
	}
}
