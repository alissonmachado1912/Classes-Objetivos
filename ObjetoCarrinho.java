package Classes_Objetos;

public class ObjetoCarrinho {

	public static void main(String[] args) {

		Carrinho carrinho1 = new Carrinho();

		carrinho1.setLargura("120 CM");
		carrinho1.setPeso("40 KG");
		carrinho1.setCor("Cinza");
		carrinho1.setAltura("127 CM");
		carrinho1.setComprimento("50 cm");

		System.out.println("DADOS DO CARRINHO");
		System.out.println("----------------");
		System.out.println(carrinho1.getLargura());
		System.out.println(carrinho1.getPeso());
		System.out.println(carrinho1.getAltura());
		System.out.println(carrinho1.getCor());
		System.out.println(carrinho1.getComprimento());
		System.out.println("----------------");
		System.out.println("AÇÕES(METÓDOS)");
		System.out.println(carrinho1.AbrirPorta());
		System.out.println(carrinho1.CarregarNotebooks());
		System.out.println(carrinho1.FecharPorta());
		System.out.println(carrinho1.MoverFrente());
		
	}

}
