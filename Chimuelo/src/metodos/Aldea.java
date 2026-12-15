package metodos;

import java.util.ArrayList;

public class Aldea {
	
	ArrayList<Vikingo> Vikingos = new ArrayList<>();
	
	private int empatiaMaxima = 100;
	
	public void MeterVikingos(Vikingo x) {
		Vikingos.add(x);
	}
	
	public int EmpatiaTotal() {
		int empaTotal = 0;
		for(int i = 0; i<Vikingos.size(); i++) {
			Vikingo vikin = Vikingos.get(i);
			empaTotal += vikin.getEmpatia();
		}
		return empaTotal;
	}
	
	public int CantidadDeMontadores() {
		int cantidad = 0;
		for(int i = 0; i<Vikingos.size(); i++) {
			Vikingo vikin = Vikingos.get(i);
			if(vikin.puedoMontar()) {
				cantidad++;
			}
		}
		return cantidad;
	}
	
	public boolean menorProbabilidadIncendio() {
		return (EmpatiaTotal()< empatiaMaxima * 0.5);
		}
		
		
		
}

