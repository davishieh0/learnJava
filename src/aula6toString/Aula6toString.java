package aula6toString;

public class Aula6toString {

	public static void main(String[] args) {
		
		
		try
		{
			// Data d: ponteiro, new Data(19, 1, 1966): espaço atribuido ao ponteiro
			Data d = new Data(9, 1, 1966);
			System.out.println(d);
 		}
		
		catch(Exception erro)
		{
			System.err.println(erro.getMessage());
		}
	}

}
