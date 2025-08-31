package maquinarefrigerante;

public class codigo{
	
	public static void main(String[] args) {
		
		String produto ;
		Float preco;
		Float pagamento;
		Float troco;
		Float total;
		int quantidade;
		
		
		System.out.println("informe o refri que deseja:");
		Object input;
		produto = input.next();
		
		System.out.println("informe a quantidade:");
		quantidade = input.next();
		
		String fanta;
		if ( (produto == fanta) ) {
			preco = (float) 5.50;
			}
		
        String coca;
        if ( (produto == coca) ) {
        	preco = (float) 8.50;
        	}

        String sprite;
        if (produto == sprite) {
        	preco = (float) 7.50;
        	}
		
        String guarana;
        if (produto == guarana) {
        	preco = (float) 6.50;
        	}
        
        Float total = (preco * quantidade);
        
        System.out.printf("o total e %s , quanto voce ira pagar?:",total);
        pagamento = input.next();
        
        Float troco = (total - pagamento);
        System.out.printf("o seu troco e %s obrigado por comprar:",troco);
	
	}

}
