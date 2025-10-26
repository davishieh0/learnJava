package aula6toString;

public class Data
{ 
	// Passo 1: Estou falando quantos bytes ele terá que reservar quando um objeto for instanciado
	// Calcula: sizeof(int) + sizeof(int) + sizeof(int) = 12 bytes -> Aloca esse espaço na Heap
	private int dia;
	private int mes;
	private int ano;

	// Passo 2, quando instânciado atribuo esses valores vindos da instânciação ao espaço de memória já reservado
	public Data(int dia, int mes, int ano) throws Exception
	{
		if(!valida(dia, mes, ano))
		{
			throw new Exception ("Data Inválida");
		}
		this.dia = dia;
		this.mes = mes;
		this.ano = ano;
	}

	private boolean bissexto (int ano)
	{
	    if (ano%400==0)
	        return true;

	    if (ano%4==0 && ano%100!=0)
	        return true;

	    return false;
	}

	// Passo 3: validar se dados recebidos do construtor e modificados são validos
	private boolean valida (int dia, int mes, int ano)
	{
	    if (dia<1 || dia>31)
	        return false;

	    if (mes<1 || mes>12)
	        return false;

	    if ((mes==4 || mes==6 || mes==9 || mes==11) && dia>30)
	        return false;

	    if (dia>29 && mes==2)
	        return false;

	    if (dia>28 && mes==2 && !bissexto(ano))
	        return false;
	    
	    return true;
	}

	//Passo 4, Getters e Setters, para permitir modificação controlada
	
	public int getDia()
	{
		return this.dia;
	}

	public int getMes()
	{
		return this.mes;
	}
	
	public int getAno()
	{
		return this.ano;
	}


	public void setDia(int dia) throws Exception
	{
		if(!valida(dia, this.mes, this.ano))
		{
			throw new Exception ("Dia Inválido");
		}
		this.dia = dia;
	}


	public void setMes(int mes) throws Exception
	{
		if(!valida(this.dia, mes, this.ano))
		{
			throw new Exception ("Mês Inválido");
		}
		this.mes = mes;
	}
	
	public void setAno(int ano) throws Exception
	{
		if(!valida(this.dia, this.mes, ano))
		{
			throw new Exception ("Ano Inválido");
		}
		this.ano = ano;
	}


	// Anotation: sobrescreve um método herdado
	@Override
	// Passo 5: Método padrão toString, definindo valor a ser exibido quando printo o objeto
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

	// Passo 6: Método padrão equals, verificando se os valores dos objetos são iguais
	public boolean equals(Data dat)
	{
		// não ha necessidade de checar um por um se end. de memoria são iguais
		if (this == dat) return true;
		
		// checando se não existe
		if (dat == null) return false;
		
		if (dat.dia != this.dia) return false;
		
		if (dat.mes != this.mes) return false;
		
		if (dat.ano != this.ano) return false;
		
		return true;
	}
}
