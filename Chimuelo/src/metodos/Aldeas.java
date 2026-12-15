package metodos;

import java.util.ArrayList;

public class Aldeas {
	
	ArrayList<Aldea> aldeas = new ArrayList<>();
	
	
	public void MeterAldea(Aldea x) {
		aldeas.add(x);
	}
	
	
	public ArrayList<Aldea> aldeasLibres(){
		ArrayList<Aldea> noIncendiarias = new ArrayList<>();
		for(int i = 0; i< aldeas.size();i++) {
			Aldea al = aldeas.get(i);
			if(al.menorProbabilidadIncendio()) {
				noIncendiarias.add(al);
			}
		}
		return noIncendiarias;
	}
	

}
