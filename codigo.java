package maquinarefrigerante;

import java.util.Scanner; 

public class Codigo {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in) ;
		
		Refri refri = new Refri() ;
		
			
			String produto ;
			Float preco = null;
			Float pagamento;
			Float quantidade;
			
			
			System.out.println("informe o refri que deseja:");
			produto = scan.nextLine();
			
			System.out.println("informe a quantidade:");
			quantidade = scan.nextFloat() ;
			
			String fanta = null;
			if ( (produto.equalsIgnoreCase("fanta") )) {
				preco = (float) 5.50;
				}
			
	        String coca = null;
	        if ( (produto.equalsIgnoreCase("coca") )) {
	        	preco = (float) 8.50;
	        	}

	        String sprite = null;
	        if ( (produto.equalsIgnoreCase("sprite") )) {
	        	preco = (float) 7.50;
	        	}
			
	        String guarana = null;
	        if ( (produto.equalsIgnoreCase("guarana") )) {
	        	preco = (float) 6.50;
	        	}
	        
	        Float total1 = (preco * quantidade);
	        
	        System.out.printf("o total e %s , quanto voce ira pagar?:",total1);
	        pagamento = scan.nextFloat();
	        
	        Float troco1 = (pagamento - total1);
	        System.out.printf("o seu troco e %s obrigado por comprar:",troco1);
	}

}
