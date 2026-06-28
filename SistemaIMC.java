//Sistema IMC TEM-UM Historico - composição

public class SistemaIMC {

    private Historico historico = new Historico();

    public void processar (Pessoa pessoa) {
        double imc = pessoa.calcularIMC(pessoa.getPeso(), pessoa.getAltura());
        String classe = pessoa.classificarIMC(imc); // polimorfismo aqui!

        String linha = pessoa.getNome() + " -> IMC: " + String.format("%.2f", imc) + " (" + classe + ")";

        historico.adicionar(linha);
        System.out.println(linha);

    }

    public void exibirHistorico() { historico.exibir();}
}
