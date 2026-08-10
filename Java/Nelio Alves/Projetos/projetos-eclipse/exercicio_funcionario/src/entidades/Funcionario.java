package entidades;

public class Funcionario {
	
	public String nome;
	public double grossSalary;
	public double taxa;
	
	public double netSalary() {
		return grossSalary - taxa;
	}

	public void aumentarSalario(double porcentagem) {
		grossSalary += (grossSalary * porcentagem / 100);
	}
	
	public String toString() {
		return nome
				+", $ "
				+ String.format("%.2f", netSalary());
	}
	
}
