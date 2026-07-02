package after;

public class Model {
	
	
	
	private String name;
	
	
	public Model(String name) {
		this.name = name;
	}
	
	public void  view() {
		System.out.printf("이름 : %s",this.name);
	}
	
	
	
}
