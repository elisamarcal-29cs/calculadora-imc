public abstract class PessoaBase {

    protected String nome;
    protected int idade;

    public PessoaBase(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
// Metodo abstrato - toda subclasse DEVE implementar

    public abstract String exibirPerfil();

// Métodos concretos - compartilhado por todas as subclasses

    public String getNome() {return nome; }
    public int getIdade() {return idade; }
}
