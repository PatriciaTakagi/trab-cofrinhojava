package empresa;

public abstract class Moeda { //Classe mãe abstrata
    double valor;

    public Moeda(double valor) { 
	    super();
	    this.valor = valor;
    }

    @Override
    public int hashCode() {
	    final int prime = 31;
	    int result = 1;
	    long temp;
	    temp = Double.doubleToLongBits(valor);
	    result = prime * result + (int) (temp ^ (temp >>> 32));
	    return result;
    }

    @Override
    public boolean equals(Object obj) { //método que realiza a comparação de atributos entre as moedas,para verificar se são iguais 
	    if (this == obj)
		    return true;
	    if (obj == null)
		    return false;
	    if (getClass() != obj.getClass())
		    return false;
	    Moeda other = (Moeda) obj;
	    if (Double.doubleToLongBits(valor) != Double.doubleToLongBits(other.valor))
		    return false;
	    return true;
    }

    // Métodos abstratos que serão implementados nas Classes filhas
    public abstract void info();

    public abstract double converter();

}
