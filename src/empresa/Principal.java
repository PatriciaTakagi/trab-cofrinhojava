package empresa;

import java.util.InputMismatchException;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        
    	Scanner teclado=new Scanner(System.in);
        int opcao=0;
        
        Cofrinho cofrinho = new Cofrinho();// cria uma nova instância da classe 'Cofrinho', atribuída à variável 'cofrinho'
        
        int tipoMoeda;//variável para escolha do tipo de moeda (Real, Dolar, Euro)
        double valor;//variável para informar o valor da moeda
        Moeda moeda;//cria variável 'moeda' do tipo 'Moeda' para receber as moedas informadas pelo usuário
        
        
        do {       
            System.out.println("----COFRINHO----");//menu para escolha da opção que deseja realizar
            System.out.println();
            System.out.println("      MENU"      );
            System.out.println("1-Adicionar Moeda");
            System.out.println("2-Remover Moeda");
            System.out.println("3-Listar Moedas");
            System.out.println("4-Calcular total convertido para Real");
            System.out.println("0-Encerrar o programa");
            System.out.println("Digite a opção desejada:");
        
                
            try {
                opcao = teclado.nextInt(); 

                switch(opcao) {  
                    case 1: //Adicionar moeda 
            	        tipoMoeda=0;
            	        while(tipoMoeda>3 || tipoMoeda<=0) { 
                            System.out.println("Escolha a moeda:");//menu de escolha do tipo de moeda para adicionar
                            System.out.println("1-Real");
                            System.out.println("2-Dolar");
                            System.out.println("3-Euro");
                            tipoMoeda=teclado.nextInt();
            	        }
            	        System.out.println("Digite o valor:");  
            	        valor=teclado.nextDouble();//informar o valor da moeda
            	        //código que adiciona a moeda no cofrinho, de acordo com o tipo escolhido, recebendo por parâmetro o 'valor'informado
                    	moeda=null;
                    	 if(tipoMoeda==1) { 
            		        moeda=new Real(valor);
            	        }
            	        if(tipoMoeda==2) {
            		        moeda=new Dolar(valor);
            	        }
            	        if(tipoMoeda==3) {
            		        moeda=new Euro(valor);
            	        }       	
            	        cofrinho.adicionar(moeda);//adiciona moeda utilizando o método da classe 'Cofrinho'       	          	
                        break;        
                        
                    case 2://Remover moeda
            	        tipoMoeda=0;
            	        while(tipoMoeda>3 || tipoMoeda<=0) { 
                            System.out.println("Escolha a moeda:");//menu de escolha do tipo de moeda para remover
                            System.out.println("1-Real: ");
                            System.out.println("2-Dolar: ");
                            System.out.println("3-Euro: ");
                            tipoMoeda=teclado.nextInt();
            	        }
            	        System.out.println("Digite o valor"); //informar o valor da moeda
            	        valor=teclado.nextDouble();
            	        //código que remove a moeda do cofrinho, de acordo com o tipo escolhido e o valor da moeda
            	        moeda=null;
            	        if(tipoMoeda==1) {
            		        moeda=new Real(valor);
            	        }
            	        if(tipoMoeda==2) {
            		        moeda=new Dolar(valor);
            	        }
            	        if(tipoMoeda==3) {
            		        moeda=new Euro(valor);
            	        }           	
            	        cofrinho.remover(moeda); //remove moeda utilizando o método da classe 'Cofrinho' 
                        break;
                        
                    case 3://Listar moedas que estão no cofrinho, utilizando o método da classe 'Cofrinho'
                        cofrinho.listagemMoedas(); 
                        break;
                        
                    case 4://Exibe o valor total das moedas que estão no cofrinho, convertidas para Real,utilizando método da classe 'Cofrinho'
            	        System.out.println("O total convertido para Real é: " + cofrinho.totalConvertido() );           	
            	        break;
            	        
                    case 0://Encerra o programa
            	        System.out.println("Programa encerrado.");
            	        break;
            	        
                    default://Exibe mensagem caso nenhuma das opções(0 a 4) seja escolhida
                        System.out.println("Opção inválida! Tente novamente.");	
                        System.out.println();

                }
                
            } catch(InputMismatchException e) {
        	    System.out.println("Entrada Inválida. Digite um número inteiro");
        	    teclado.nextLine();	        	
            }         
            System.out.println();
            
        }while (opcao!=0);
        
        teclado.close();      
    }

}