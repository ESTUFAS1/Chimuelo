package metodos;

public class Reformista extends Vikingo{
	
	private int tibieza;

	
	public Reformista(int empatia, int peso, int edad, int tibieza) {
		super(empatia, peso, edad);
		this.tibieza=tibieza;
	}
	
	
	public int EmpatiaAlDragon() {
		setEmpatia((tibieza/2));
		return getEmpatia();
		
	}
	
	public int nivelMontar() {
		return 100 - getEdad() - getPeso();
	}
	

}
