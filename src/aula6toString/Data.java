package aula6toString;

class Data
{ 
	// Passo 1: Estou falando quantos bytes ele terá que reservar quando um objeto for instanciado
	// Calcula: sizeof(int) + sizeof(int) + sizeof(int) = 12 bytes -> Aloca esse espaço na Heap
	private int dia;
	private int mes;
	private int ano;
	
	// Passo 2, quando instânciado atribuo esses valores vindos da instânciação ao espaço de memória já reservado
	public Data(int dia, int mes, int ano)
	{
		this.dia = dia;
		this.mes = mes;
		this.ano = ano;
	}
	
	// Anotation: sobrescreve um método herdado
	@Override
	// Método padrão toString, definindo valor a ser exibido quando printo o objeto
	public String toString()
	{
		return(
			(this.dia < 10 ? "0" + this.dia : this.dia) + 
			"/" +
			(this.mes < 10 ? "0" + this.mes : this.mes) + 
			"/" +
			this.ano
		);
	}
}

