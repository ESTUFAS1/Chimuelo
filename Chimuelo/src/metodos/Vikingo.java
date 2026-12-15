package metodos;

public abstract class Vikingo {
	private int empatia;
	private int peso;
	private int edad;

	
	public Vikingo(int empatia, int peso, int edad) {
		this.empatia = empatia;
		this.peso = peso;
		this.edad = edad;
	}
	
	
	public abstract int EmpatiaAlDragon();
	
	
	public abstract int nivelMontar();

	public boolean puedoMontar() {
		return (nivelMontar()>70);
	}
	
	
	
	
	
	public int getEmpatia() {
		return empatia;
	}


	public int getPeso() {
		return peso;
	}


	public int getEdad() {
		return edad;
	}


	public void setEmpatia(int empatia) {
		this.empatia = empatia;
	}


	public void setPeso(int peso) {
		this.peso = peso;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	
	
	

}
