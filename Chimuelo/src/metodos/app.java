package metodos;

public class app {

	public static void main(String[] args) {

		Conservadore donArturo = new Conservadore(15, 88, 67);
		Reformista licenciadaValeria = new Reformista(65, 62, 34, 80);
		Subversivo mateo = new Subversivo(90, 70, 22);
		Reformista profesorGomez = new Reformista(75, 76, 55, 50);
		Conservadore ignacio = new Conservadore(10, 82, 29);

		Conservadore donRamon = new Conservadore(10, 90, 70);
		Conservadore doñaMarta = new Conservadore(15, 65, 62);

		Aldea aldea = new Aldea();
		Aldea aldeaTranquila = new Aldea();

		Aldeas aldeas = new Aldeas();

		aldea.MeterVikingos(donArturo);
		aldea.MeterVikingos(licenciadaValeria);
		aldea.MeterVikingos(mateo);
		aldea.MeterVikingos(profesorGomez);
		aldea.MeterVikingos(ignacio);

		aldeaTranquila.MeterVikingos(donRamon);
		aldeaTranquila.MeterVikingos(doñaMarta);

		System.out.println(aldea.CantidadDeMontadores());
		System.out.println(aldea.EmpatiaTotal());

		aldeas.MeterAldea(aldea);
		aldeas.MeterAldea(aldeaTranquila);

		System.out.println(aldeas.aldeasLibres());
	}

}
