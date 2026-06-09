package empresa;

public class Real extends Moeda { //Classe filha da classe 'Moeda'
	
	public Real(double valor) {
		super(valor);	
	}
	
	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		return true;
	}

	@Override
	public void info() { //método para exibir tipo e valor da moeda
		System.out.println("Real- "+ valor);	
	}

	@Override
	public double converter() { //método para retornar valor convertido da moeda.Retorna o valor atual que já está em Real
		return this.valor;
	}
	
}
