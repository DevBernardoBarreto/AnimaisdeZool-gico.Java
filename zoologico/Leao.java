package zoologico;

public class Leao extends Animal{
	
	private double tamanhoDaJuba;
	
	public void emitirSom(){
		System.out.println("Rugido");
	}
	
	public void alimentar(){
		System.out.println("carne");
		
	
	}
	public double getTamanhoDaJuba() {
		return tamanhoDaJuba;
	}
	public void setTamanhoDaJuba(double tamanhoDaJuba) {
		this.tamanhoDaJuba = tamanhoDaJuba;
	}
}
