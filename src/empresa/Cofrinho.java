package empresa;

import java.util.ArrayList;

public class Cofrinho {
	
	private ArrayList<Moeda>listaMoedas=new ArrayList<Moeda>();//cria uma lista única de objetos do tipo Moeda para armazenar todas as moedas
	
	public void adicionar(Moeda m) {//método para adicionar na lista as moedas recebidas por parâmetro
		listaMoedas.add(m);
	}
	
	public void remover(Moeda m) {//método para remover da lista as moedas recebidas por parâmetro
		listaMoedas.remove(m);
	}
	
	public void listagemMoedas() {//método para listar as moedas da lista de moedas
		for(Moeda m:listaMoedas) {//para cada moeda da listaMoedas, exibe o método info()da respectiva classe(Real, Dolar, Euro)
			m.info();
		}
	}
	
	public double totalConvertido() {//método para retornar o valor total das moedas da lista convertido em Real
		double total=0;
		for(Moeda m:listaMoedas) {
			total+=m.converter();//utiliza o método converter() das classes(Real,Dolar,Euro)para a conversão em Real e soma os valores na variável 'total'
		}
		return total;
   	}	
			
}
	


