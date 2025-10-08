package Polimorfismo;

public class Jornada extends Funcionario {
	public Jornada(String nome, int matricula, String endereco, int id, String telefone) {
		super(nome, matricula, endereco, id, telefone);

	}

	@Override
	public double calcularSalario(double valorHora, double desconto) {
		double horaTrabalhada = 120;
		double salarioBruto = horaTrabalhada * valorHora;
		return salarioBruto - desconto;
	}
}
