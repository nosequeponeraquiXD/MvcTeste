package view;


import model.Produto;
import java.util.List;

public class ProdutoView {

	public void showMessage(String msg) {
		System.out.println(msg);
	}
	
	public void showProduct(Produto produto) {
		System.out.println("------------Detalhes do produto------------");
		System.out.println("Id"+ produto.getId() );
		System.out.println("Nome"+ produto.getName() );
		System.out.println("Preço"+ produto.getPrice());
		System.out.println("Quantidade"+ produto.getAmount());
		System.out.println("-------------------------------------------");
		
	}
	
	public void showList(List<Produto> produtos) {
		System.out.println("------------Produtos Cadastrados------------");
		for( Produto p : produtos) {
			System.out.println("ID " +p.getId() + " - Nome " + p.getName() + " - Preço " + p.getPrice() + " - Quantidade " + p.getAmount());
		}
		System.out.println("----------------------------------------");
	}
	
}


// aqui chama os setter e getters do produto para exibir os as informaçoes de forma ordenada, tambem tem uma variavel para imprimir um mensagen 
//tambem lista tudos os produtos cadastrados