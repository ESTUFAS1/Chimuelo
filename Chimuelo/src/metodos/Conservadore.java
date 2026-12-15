package metodos;

public class Conservadore extends Vikingo{

	
	
	public Conservadore(int empatia, int peso, int edad) {
		super(empatia, peso, edad);
	}

	public int EmpatiaAlDragon() {
		setEmpatia(0);
		return getEmpatia();
	}
	
	public int nivelMontar() {
		return 100 - getPeso();
	}
	
	
	
	
	

}
