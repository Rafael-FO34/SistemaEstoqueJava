
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Criacao dos dois objetos
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        // Cadastro dos produtos
        System.out.println("===== CADASTRO DE PRODUTOS =====");

        System.out.println("\nProduto 1");
        System.out.print("Nome: ");
        produto1.nome = entrada.nextLine();

        System.out.print("Preco: ");
        produto1.preco = entrada.nextDouble();

        System.out.print("Quantidade: ");
        produto1.quantidade = entrada.nextInt();

        entrada.nextLine();

        System.out.println("\nProduto 2");
        System.out.print("Nome: ");
        produto2.nome = entrada.nextLine();

        System.out.print("Preco: ");
        produto2.preco = entrada.nextDouble();

        System.out.print("Quantidade: ");
        produto2.quantidade = entrada.nextInt();

        // Entrada e saida de mercadorias
        System.out.println("\n===== MOVIMENTACAO DO ESTOQUE =====");

        System.out.print("Quantidade para adicionar ao "
                + produto1.nome + ": ");
        int adicionar = entrada.nextInt();

        produto1.adicionarEstoque(adicionar);

        System.out.print("Quantidade para retirar da "
                + produto2.nome + ": ");
        int retirar = entrada.nextInt();

        produto2.retirarEstoque(retirar);

        // Simulacao de desconto
        System.out.println("\n===== SIMULACAO DE DESCONTO =====");

        System.out.print("Percentual de desconto para "
                + produto1.nome + ": ");
        double desconto = entrada.nextDouble();

        double precoComDesconto =
                produto1.simularDesconto(desconto);

        System.out.printf("Preco com desconto: R$ %.2f%n",
                precoComDesconto);

        // Resultado final
        System.out.println("\n===== RESULTADO FINAL =====");

        System.out.println("\n--- PRODUTO 1 ---");
        produto1.exibirInformacoes();

        double valorEstoque1 =
                produto1.calcularValorEstoque();

        System.out.printf("Valor total em estoque: R$ %.2f%n",
                valorEstoque1);

        System.out.printf("Preco com desconto: R$ %.2f%n",
                precoComDesconto);

        System.out.println("\n--- PRODUTO 2 ---");
        produto2.exibirInformacoes();

        double valorEstoque2 =
                produto2.calcularValorEstoque();

        System.out.printf("Valor total em estoque: R$ %.2f%n",
                valorEstoque2);

        entrada.close();
    }
}

