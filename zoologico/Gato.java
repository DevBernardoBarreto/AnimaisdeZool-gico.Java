package zoologico;

public class Gato extends Animal{
	private String Cor;
	
	public void emitirSom(){
		System.out.println("Miau");
	
	}	
	public void alimentar(){
		System.out.println("raçao de gato");
		
	}
		
	
	public String getCor() {
		return Cor;
	}
	public void setCor(String cor) {
		Cor = cor;
	}
}
