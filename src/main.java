
public class main{
	public static void main (String[] args) {
		System.out.println("Olá Mundo");
		
		int a = 1;
		
		Integer b = 2;
		
		Integer c = new Integer(3);
		
		// b e c são objetos
		System.out.println(a + b + c);
		
		// No fundo oque acontece é isso: Procura valores boxed
		System.out.println(a + b.intValue() + c.intValue());
		
		//--------------------------------------------
		// CLASSES: WRAPPER 8
		// Só posso instanciar do jeito preguiçoso com as 8 wrapper + String
		
		// Estou criando novas instâncias na memória
		Integer d = new Integer(7);
		Integer e = new Integer(7);
		Integer f = new Integer(7);
		
		// Obtenho false: estou comparando objetos (endereços diferentes)
		System.out.println(d == e);
		
		// Obtenho true, estou comparando valores
		System.out.println(d.intValue()==e.intValue());
		System.out.println(d.equals(f));
		
		// 7 equivale a new Integer(7)
		Integer g = 7;
		Integer h = 7;
		Integer i = 8;

		
		// True, porque o g vai para o h (java reaproveita os objetos/ endereços de memória)
		System.out.println(h == g);
		System.out.println(i == g);
		
	

	}
}
