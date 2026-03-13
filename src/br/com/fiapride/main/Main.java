package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Main {

	public static void main(String[] args) {
		Veiculo carro = new Veiculo("Carlos", "ABC-1234", 250);

		carro.abastecerCombustivel(250);
		carro.abastecerCombustivel(250);
		carro.consumirCombustivel(50.5);
		carro.consumirCombustivel(220);
		
		System.out.println("Proprietario: " + carro.proprietario + " | Placa: " + carro.getPlaca() + " | Combustivel: " + carro.getQtdCombustivel() + "L");
		
	}

}
