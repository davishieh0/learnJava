package aula7equals;

import aula6toString.Data;

public class Aula7equals {
	public static void main(String[] args)
	{
        try
        {
            Data d1 = new Data (19,1,1966);
            Data d2 = d1;
            Data d3 = new Data (19,1,1966);
            Data d4 = new Data (29,6,1992);
            
            // LIXO, Comparo endereços de memória e não valores
            if (d1==d2)
                System.out.println ("d1 eh == d2"); // esperado e concretizado
            else
                System.out.println ("d1 NAO eh == d2");
            
            if (d1==d3)
                System.out.println ("d1 eh == d3"); // esperado?
            else
                System.out.println ("d1 NAO eh == d3"); // concretizado
            
            if (d1==d4)
                System.out.println ("d1 eh == d4");
            else
                System.out.println ("d1 NAO eh == d4"); // esperado e concretizado
            
            
            // BOM, comparo os valores nos objetos
            if (d1.equals(d2))
                System.out.println ("d1 eh == d2"); // esperado e concretizado
            else
                System.out.println ("d1 NAO eh == d2");
            
            if (d1.equals(d3))
                System.out.println ("d1 eh == d3"); // esperado?
            else
                System.out.println ("d1 NAO eh == d3"); // concretizado
            
            if (d1.equals(d4))
                System.out.println ("d1 eh == d4");
            else
                System.out.println ("d1 NAO eh == d4"); // esperado e concretizado
        }
        catch (Exception erro)
        {
            System.err.println (erro.getMessage());
        }
	}
}
