package zoologico;

public class cachorro extends Animal{
	
	private String raça;

	
	public void emitirSom(){
		System.out.println("Latido");
	}
	
	public void alimentar(){
		System.out.println("Ração");
	
	}
	public String getRaça() {
		return raça;
	}
	public void setRaça(String raça) {
		this.raça = raça;
	}
}
	


