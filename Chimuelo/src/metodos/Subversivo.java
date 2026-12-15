package metodos;

public class Subversivo extends Vikingo{

	
	

	public Subversivo(int empatia, int peso, int edad) {
		super(empatia, peso, edad);
	}

	public int EmpatiaAlDragon() {
		setEmpatia(100);
		return getEmpatia();
	}
	
	
	public int nivelMontar() {
		int nivelMontura = 0;
		nivelMontura = getPeso() * getEdad();
		if(nivelMontura > 100) {
			nivelMontura = 100;
		}
		return nivelMontura;
	}
	

}
