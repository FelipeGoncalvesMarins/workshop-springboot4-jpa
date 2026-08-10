package entities;

public class Aluno {

	public String nome;
	public double notaTrimestre1;
	public double notaTrimestre2;
	public double notaTrimestre3;

	public double somaNotas() {
		return notaTrimestre1 + notaTrimestre2 + notaTrimestre3;
	}

	public double mediaNecessaria() {
		return (30 + 35 + 35) / 10 * 6; 
	}
	
	public String toString() {

		return (somaNotas() > mediaNecessaria())
				? String.format("Resultado Final = %.2f\nAprovado",
						somaNotas())
				: String.format("Resultado Final = %.2f\nNão Aprovado\nFaltou %.2f",
						somaNotas(), somaNotas() - mediaNecessaria());

	}
}
