package main;

import model.Produto;
import view.ProdutoView;
import controller.ProdutoController;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    	// chamada de scanner e das classes
        Scanner scanner = new Scanner(System.in);
        ProdutoView view = new ProdutoView();
        ProdutoController controller = new ProdutoController(view);

        
        // crud basico onde tem o basico de crud (obviamente) nao tem muita explicaçao aqui
        
        int opcao = 0;
        while (opcao != 5) {
            System.out.println("\n===== MENU DE PRODUTOS =====");
            System.out.println("1. Adicionar produto");
            System.out.println("2. Listar produtos");
            System.out.println("3. Atualizar produto");
            System.out.println("4. Remover produto");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();

                    System.out.print("Quantidade: ");
                    int quantidade = scanner.nextInt();

                    controller.addProduct(new Produto(id, nome, preco, quantidade));
                    break;

                case 2:
                    controller.listProduct();
                    break;

                case 3:
                    System.out.print("Digite o ID do produto a atualizar: ");
                    int idAtt = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Novo nome: ");
                    String novoNome = scanner.nextLine();

                    System.out.print("Novo preço: ");
                    double novoPreco = scanner.nextDouble();

                    System.out.print("Nova quantidade: ");
                    int novaQtd = scanner.nextInt();

                    controller.updateProduct(idAtt, novoNome, novoPreco, novaQtd);
                    break;

                case 4:
                    System.out.print("Digite o ID do produto a remover: ");
                    int idRemover = scanner.nextInt();
                    controller.removeProduct(idRemover);
                    break;

                case 5:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opçao inválida!");
                    break;
            }
        }

        scanner.close();
    }
    
    /*Na real nao sei como comentar o codigo de forma certa ja que acho que se entende de forma simples e nao precisa de muita explicaçao
     * tente escrever da melhor forma todo, inicie todo em ingles pra ser um pouco mais facil e num momento todo virou uma mistura muita estranha
     * de linguas nas variaveis, mas o codigo serve e isso o que importa kkk
     * 
     * 
     * */
}