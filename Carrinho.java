package Classes_Objetos;

public class Carrinho {

	String largura;
	String altura;
	String cor;
	String peso;
	String comprimento;

	public String getPeso() {
		return peso;
	}

	public void setPeso(String peso) {
		this.peso = peso;
	}

	public String getAltura() {
		return altura;
	}

	public void setAltura(String altura) {
		this.altura = altura;
	}

	public String getLargura() {
		return largura;
	}

	public void setLargura(String largura) {
		this.largura = largura;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;

	}

	public String getComprimento() {
		return comprimento;
	}

	public void setComprimento(String comprimento) {
		this.comprimento = comprimento;

	}

	public String AbrirPorta() {
		return "Porta aberta.";
	}

	public String FecharPorta() {
		return "Porta fechada.";
	}

	public String CarregarNotebooks() {
		return "Notebooks carregando.";
	}
	public String MoverFrente() {
		return "Movendo pra frente.";
	}
}
