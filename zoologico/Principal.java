package zoologico;

public class Principal {
	public static void main(String[]args) {
		
		cachorro Cachorro = new cachorro();
		Cachorro.setNome("Bob");
		Cachorro.setIdade(6);
		Cachorro.setPeso(4);
		Cachorro.setHabitat("Quintal");
		Cachorro.setRaça("Labrador");
		
		Gato gato = new Gato();
		gato.setNome("Nina");
		gato.setIdade(5);
		gato.setCor("Amarelo");
		gato.setHabitat("Casa");
		gato.setPeso(3);
		
		Leao leao = new Leao();
		leao.setNome("Thor");
		leao.setPeso(70);
		leao.setIdade(10);
		leao.setTamanhoDaJuba(50);
		leao.setHabitat("Savana");
		
		
		
		
	}

}
