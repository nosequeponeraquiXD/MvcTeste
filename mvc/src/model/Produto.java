package model;


	public class Produto{
		
		public int id;
		public String name;
		public double price;
		public int amount;
		
		public Produto(int id, String name, double price, int amount) {
			this.id = id;
			this.name = name;
			this.price = price;
			this.amount = amount;
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
		}

		public int getAmount() {
			return amount;
		}

		public void setAmount(int amount) {
			this.amount = amount;
		}
		
		
		// criaçao do produto com seus atributos, getters e setters
	}
	
	
