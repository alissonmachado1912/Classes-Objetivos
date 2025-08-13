package Classes_Objetos;

public class Carros {

	int ano;
	String nome;
	String cor;
	String marca;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;

	}

	public String MoverFrente() {
		return "Movendo pra frente.";
	}

	public String MoverTras() {
		return "Movendo pra trás.";
	}

	public String MoverEsquerda() {
		return "Movendo pra esquerda.";
	}

	public String MoverDireita() {
		return "Movendo pra direita.";
	}
}