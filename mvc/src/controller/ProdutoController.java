package controller;

import model.Produto;
import view.ProdutoView;
import java.util.ArrayList;
import java.util.List;


public class ProdutoController {
	//chamada de string e classe Produtoview
	private List<Produto> produtos;
	private ProdutoView view;
	
	public ProdutoController(ProdutoView view) {
		this.produtos = new ArrayList<>();
		this.view = view;
	}
	
	public void addProduct(Produto produto) {
		this.produtos.add(produto);
		view.showMessage("Tarefa adicionada com sucesso :)");
	}
	// pra listar os produtos
	public void listProduct() {
		if(produtos.isEmpty()) {
			view.showMessage("Nenhuma tarefa foi Cadastrada :(");
		}else {
			view.showList(produtos);
		}
		
	}
	//atualizar informaçao
	public void updateProduct(int id, String newName, double newPrice, int newAmount) {
		for(Produto p : produtos) {
			if(p.getId() == id) {
				p.setName(newName);
				p.setPrice(newPrice);
				p.setAmount(newAmount);
				view.showMessage("Tarefa atualizada com sucesso :)");
				return;
			}
		}
		view.showMessage("Tarefa nao encontrada :(");
	}
	// remover produtos
	public void removeProduct(int id) {
		for(Produto p : produtos) {
			if(p.getId() == id) {
				produtos.remove(p);
				view.showMessage("Produto removido com sucesso");
				return;
			}
			view.showMessage("Produto nao encontrado :(");
		}
	}
	

	// pra mostrar só um produto que foi escolhido pelo id
	public void showProduct(int id) {
		for( Produto p : produtos ) {
			if(p.getId() == id) {
				view.showProduct(p);
				return;
			}
		}
		view.showMessage("Tarefa nao encontrada :(");
	}
	
}
