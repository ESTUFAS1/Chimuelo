package metodos;

public class Dragon {
	private Aldea aldea;

	
	public Dragon(Aldea aldea) {
		this.aldea = aldea;
	}


	public boolean destruir(Aldea x) {
		return (x.EmpatiaTotal() == 0);
	}


	public Aldea getAldea() {
		return aldea;
	}


	public void setAldea(Aldea aldea) {
		this.aldea = aldea;
	}
	
	
	
	
	
	
}
