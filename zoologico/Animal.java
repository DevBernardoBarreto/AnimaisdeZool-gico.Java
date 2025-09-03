package zoologico;

abstract class Animal {
	
	
	
	private String nome;
	private int idade;
	private double peso;
	private String habitat;
	
	public abstract void emitirSom();{
		
	}
	
	
	public abstract void alimentar();
	
	

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public String getHabitat() {
		return habitat;
	}

	public void setHabitat(String habitat) {
		this.habitat = habitat;
	}
	
}
