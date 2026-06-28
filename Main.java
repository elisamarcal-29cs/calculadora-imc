import java.util.Scanner;

/* Main.java - Ponto de entrada do sistema + Menu CLI interativo.

Conceitos abordados por esta sistematização:
    - tipos de dados;
    - variáveis;
    - operadores de entrada/saída (Scanner);
    - estruturas de controle de fluxo (if/else, while, switch);
    - funções;
    - recursão,
    - herança;
    - encapsulamento;
    - polimorfismo;
    - como compor e tratar exceções personalizadas.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final SistemaIMC sistema = new SistemaIMC();

    // objetivo: guardar a última pessoa cadastrada
    // Polimorfismo de referência tanto Pessoa quanto Atleta podem ser armazenados aqui).

    private static Pessoa ultimaPessoaCadastrada = null;

    // Variável booleana de controle - tipo lógico

    private static boolean existePessoaCadastrada = false;

    public static void main(String[] args) {
        int opcao = -1;

        System.out.println("=========================================");
        System.out.println("   CALCULADORA DE IMC - POO");
        System.out.println("=========================================");

        // Loop de repetição: mantém o menu ativo até o usuário escolher encerrar com 0

        while (opcao != 0) {
            exibirMenu();
            try {
                opcao = lerInt("Escolha uma opção");

                switch (opcao) {
                    case 1:
                        cadastrarPessoaComum();
                        break;
                    case 2:
                        cadastrarAtleta();
                        break;
                    case 3:
                        calcularIMCUltimaPessoa();
                        break;
                    case 4:
                        sistema.exibirHistorico();
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema. Até logo!");
                        break;
                    default:
                        // Opção fora do intervalo esperado -> exceção personalizada
                        throw new EntradaInvalidaException("Opção inválida! Escolha um valor entre 0 e 4.");
                }

            } catch (EntradaInvalidaException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // Montando a interface do menu.

    private static void exibirMenu() {
        CalculadoraRecursiva.exibirSeparador();
        System.out.println("[1] Cadastrar Pessoa comum");
        System.out.println("[2] Cadastrar Atleta");
        System.out.println("[3] Calcular e exibir IMC da última pessoa cadastrada");
        System.out.println("[4] Exibir histórico de cálculos");
        System.out.println("[0] Encerrar o sistema");
        CalculadoraRecursiva.exibirSeparador();
    }

    private static void cadastrarPessoaComum() {
        try {
            System.out.println("--- Cadastro de Pessoa ---");
            String nome = lerString("Nome");
            int idade = lerInt("Idade");
            double peso = lerDouble("Peso (kg)");
            double altura = lerDouble("Altura (m)");

            Pessoa pessoa = new Pessoa(nome, idade, peso, altura);
            ultimaPessoaCadastrada = pessoa;
            existePessoaCadastrada = true;

            System.out.println("Pessoa cadastrada com sucesso!");
            System.out.println(pessoa.exibirPerfil());

        } catch (EntradaInvalidaException e) {
            System.out.println("Erro ao cadastrar pessoa: " + e.getMessage());
        }
    }

    private static void cadastrarAtleta() {
        try {
            System.out.println("--- Cadastro de Atleta ---");
            String nome = lerString("Nome");
            int idade = lerInt("Idade");
            double peso = lerDouble("Peso (kg)");
            double altura = lerDouble("Altura (m)");
            String modalidade = lerString("Modalidade esportiva");

            // Atleta é armazenado em uma referência do tipo Pessoa -> polimorfismo de referência
            Pessoa atleta = new Atleta(nome, idade, peso, altura, modalidade);
            ultimaPessoaCadastrada = atleta;
            existePessoaCadastrada = true;

            System.out.println("Atleta cadastrado com sucesso!");
            System.out.println(atleta.exibirPerfil());

        } catch (EntradaInvalidaException e) {
            System.out.println("Erro ao cadastrar atleta: " + e.getMessage());
        }
    }

    private static void calcularIMCUltimaPessoa() {
        if (!existePessoaCadastrada) {
            System.out.println("Nenhuma pessoa cadastrada ainda. Cadastre uma pessoa ou atleta primeiro.");
            return;
        }

        // sistema.processar() já chama calcularIMC() e classificarIMC() (polimorfismo)
        sistema.processar(ultimaPessoaCadastrada);
    }

    // Garantindo a eficácia contra exceções

    private static String lerString(String campo) {
        System.out.print(campo + ": ");
        String valor = scanner.nextLine().trim();
        if (valor.isEmpty()) {
            throw new EntradaInvalidaException(campo + " não pode ser vazio!");
        }
        return valor;
    }

    private static int lerInt(String campo) {
        System.out.print(campo + ": ");
        try {
            int valor = Integer.parseInt(scanner.nextLine().trim());
            return valor;
        } catch (NumberFormatException e) {
            throw new EntradaInvalidaException("Digite apenas números inteiros para " + campo + "!");
        }
    }

    private static double lerDouble(String campo) {
        System.out.print(campo + ": ");
        try {
            double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            if (valor <= 0) {
                throw new EntradaInvalidaException(campo + " deve ser positivo!");
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new EntradaInvalidaException("Digite apenas números válidos para " + campo + "!");
        }
    }
}
