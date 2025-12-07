
package ConversorDeMoedas;

import java.util.Scanner;

public class ConversorMoedas {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        boolean opcaoValida = true;
        boolean passou = true;
        int opcao1 = 0;
        int opcao2 = 0;
        String origem = "";
        String destino = "";
        double valor;
        
        
       System.out.println("=== CONVERSAO DE MOEDAS ===");
        do{
                
                System.out.println("Moeda de Origem 1 - REAL | 2 - Dolar | 3 - Euro");
                
                do{
                    passou = true;
                    System.out.println("Escolha uma opcao: ");
                        try{
                             opcao1 = scan.nextInt();

                                switch(opcao1){
                                   case 1: 
                                       
                                       Moeda real = Moeda.REAL;
                                       origem = real.name();
                                       break;
                                       
                                   case 2: 
                                       Moeda dolar = Moeda.DOLAR; 
                                       origem = dolar.name();
                                       break;
                                       
                                   case 3:
                                       Moeda euro = Moeda.EURO;
                                       origem = euro.name();
                                       break;
                                       
                                   default: System.out.println("OPCAO INVALIDA!");  
                                   passou = false;
                        }
                        }catch(Exception e){
                            System.out.println("Entre com um numero Inteiro:");
                           passou = false;
                           scan.nextLine();
                        }
                       
                }while(!passou);
                
                 System.out.println("Moeda de Destino 1 - REAL | 2 - Dolar | 3 - Euro");
                 
                do{
                    passou = true;
                    System.out.println("Escolha uma opcao: ");
                        try{
                             opcao2 = scan.nextInt();

                                switch(opcao2){
                                   case 1: 
                                       Moeda real = Moeda.REAL; 
                                       destino = real.name();
                                       break;
                                       
                                   case 2: 
                                       Moeda dolar = Moeda.DOLAR; 
                                       destino  = dolar.name();
                                       break;
                                       
                                   case 3:
                                       Moeda euro = Moeda.EURO; 
                                       destino = euro.name();
                                       break;
                                       
                                   default: System.out.println("OPCAO INVALIDA!");  
                                   passou = false;
                        }
                        }catch(Exception e){
                            System.out.println("Entre com um numero Inteiro:");
                            passou = false;
                            scan.nextLine();
                        }
                       
                }while(!passou);
               
                 System.out.println("Origem: " + origem);
                 System.out.println("Destino: " + destino);
                 
                 do{
                     passou = true;
                     
                     System.out.println("Qual valor deseja converter: ");
                 
                        try{
                           valor = scan.nextDouble(); 

                           if(origem.equals(Moeda.REAL.name())&& destino.equals(Moeda.DOLAR.name())){
                            System.out.println("Valor: $"+ Moeda.REAL.converterRealDolar(valor)+ " Dolares");

                           }else if(origem.equals(Moeda.REAL.name())&& destino.equals(Moeda.EURO.name())){
                               System.out.println("Valor: "+ Moeda.REAL.converterRealEuro(valor)+ " Euros");
                           }else if(origem.equals(Moeda.DOLAR.name()) && destino.equals(Moeda.REAL.name())){
                               System.out.println("Valor: "+ Moeda.DOLAR.converterDolarReal(valor)+ " Reais");

                           }else if(origem.equals(Moeda.DOLAR.name()) && destino.equals(Moeda.EURO.name())){
                               System.out.println("Valor: "+ Moeda.DOLAR.converterDolarEuro(valor)+ " euros");

                           }else if(origem.equals(Moeda.EURO.name()) && destino.equals(Moeda.REAL.name())){
                               System.out.println("Valor: "+ Moeda.EURO.converterEuroReal(valor)+ " Reais");

                           }else if(origem.equals(Moeda.EURO.name()) && destino.equals(Moeda.DOLAR.name())){
                               System.out.println("Valor: "+ Moeda.EURO.converterEuroDolar(valor)+ " dolares");

                           }else{
                               System.out.println("Nao posso Converter!");
                           }
                        }catch(Exception e){
                            System.out.println("Digite apenas Numeros.");
                            passou = false;
                            scan.nextLine();
                        }
                 }while(!passou);
                 
           }while(!opcaoValida);
        
    }
    }
    

