package Polimorfismo;

public class Principal {

	public static void main(String[] args) {
		Horista horista = new Horista("Alisson", 5358, "JD Alvorada, 257", 7, "(15)99284-3678");
		System.out.println(horista.calcularSalario(6000, 300));

		Jornada jornada = new Jornada("Alisson", 5358, "JD Alvorada, 257", 7, "(15)99284-3678");
		System.out.println(jornada.calcularSalario(5000, 300));

		ConsultorPJ consultorPJ = new ConsultorPJ("Alisson", 5358, "JD Alvorada, 257", 7, "(15)99284-3678");
		System.out.println(consultorPJ.calcularSalario(4000, 300));

	}

}
