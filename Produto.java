
public class Produto {

    String nome;
    double preco;
    int quantidade;

    // Metodo para exibir as informacoes do produto
    public void exibirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.println("Preco unitario: R$ " + 
            String.format("%.2f", preco));
        System.out.println("Quantidade atual: " + quantidade);
    }

    // Metodo para adicionar produtos ao estoque
    public void adicionarEstoque(int quantidadeAdicionar) {
        if (quantidadeAdicionar > 0) {
            quantidade += quantidadeAdicionar;
            System.out.println("Entrada realizada com sucesso!");
        } else {
            System.out.println("Erro: informe uma quantidade maior que zero.");
        }
    }

    // Metodo para retirar produtos do estoque
    public void retirarEstoque(int quantidadeRetirar) {
        if (quantidadeRetirar <= 0) {
            System.out.println("Erro: informe uma quantidade maior que zero.");
        } else if (quantidadeRetirar > quantidade) {
            System.out.println("Erro: estoque insuficiente!");
        } else {
            quantidade -= quantidadeRetirar;
            System.out.println("Saida realizada com sucesso!");
        }
    }

    // Metodo para calcular o valor total do estoque
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Metodo para simular um desconto
    public double simularDesconto(double percentual) {
        double novoPreco;

        novoPreco = preco - (preco * percentual / 100);

        return novoPreco;
    }
}

