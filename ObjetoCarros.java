package Classes_Objetos;

public class ObjetoCarros {

	public static void main(String[] args) {
		Carros carro = new Carros();
		
		carro.setNome("Lancer");
		carro.setAno(2015);
		carro.setCor("Amarelo");
		carro.setMarca("Mitsubishi");
		
		System.out.println("DADOS DO CARRO");
		System.out.println("----------------");
		System.out.println(carro.getNome());
		System.out.println(carro.getAno());
		System.out.println(carro.getCor());
		System.out.println(carro.getMarca());
		System.out.println("----------------");
		System.out.println("Ações(Metódos)");
		System.out.println(carro.MoverDireita());
		System.out.println(carro.MoverEsquerda());
		System.out.println(carro.MoverTras());
		System.out.println(carro.MoverFrente());
	}

}
