package aula3Static;

public class aula3 {
	//-----------------------------------------------------
	//qualificador STATIC
	// Permite com que eu utilize métodos tendo uma classe, e não um objeto como chamante. 
	// 
	public static void main(String[] args){
		
		Integer j = new Integer (7);
		
		System.out.println(j.toString());
		
		// Automaticamente chama o toString
		System.out.println(j);
		
		// podia ser: String s = new String ("-123");
		String s = "-123";
		
		// !!! parseInt é static, classe é chamante
		// static int parseInt(String s)
		int i = Integer.parseInt(s);
		System.out.println(i);
	}
	
}
