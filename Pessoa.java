public class Pessoa extends PessoaBase implements CalculadoraIMC {
    private double peso;// atributos privados - encapsulados
    private double altura;
    private boolean ativo;

    public Pessoa(String nome, int idade, double peso, double altura) {
            super(nome, idade);
            this.peso = peso;
            this.altura = altura;
            this.ativo = true;
        }
        //Getters -acesso controlado de leitura

        public double getPeso() {
            return peso;
        }

        public double getAltura() {
            return altura;
        }

        public boolean isAtivo() {
            return ativo;

        }

        //Setter com validação - garantindo que os dados inseridos são válidos.
        // Protege contra dados inválidos.

        public void setPeso(double peso) {
            if (peso <= 0) throw new IllegalArgumentException("Peso deve ser positivo");
            this.peso = peso;
        }

        @Override
        public double calcularIMC(double peso, double altura) {

            return peso / CalculadoraRecursiva.potencia(altura, 2);

            //Utilização de recursão
        }

        @Override

        //Override: garante a segurança do programa e a fácil manutenção do mesmo em caso de falhas.


        public String classificarIMC(double imc) {
            if (imc < 18.5) return "Abaixo do peso";
            else if (imc < 25) return ("Peso normal");
            else if (imc < 30.0) return ("Sobrepeso");
            else if (imc < 35.0) return ("Obesidade grau I");
            else if (imc < 40.0) return ("Obesidade grau II");
            else return "Obesidade grau III";
        }

        @Override

        public String exibirPerfil() {
            return "Pessoa: " + nome + "| Idade: " + idade +
                    "| Peso: " + peso + "kg | Altura: " + altura + "m.";

        }
    }
