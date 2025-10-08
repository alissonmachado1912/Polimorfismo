package Polimorfismo;

public class Funcionario {
	private int id;
	private String telefone;
	private int matricula;
	private String endereco;
	private String nome;

	public Funcionario(String nome, int matricula, String endereco, int id, String telefone) {
		this.nome = nome;
		this.telefone = telefone;
		this.matricula = matricula;
		this.endereco = endereco;
		this.id = id;
	}

	public double calcularSalario(double valorHora, double desconto) {
		double horaTrabalhada = 120;
		double salarioBruto = horaTrabalhada * valorHora;
		return salarioBruto - desconto;
	}

}
