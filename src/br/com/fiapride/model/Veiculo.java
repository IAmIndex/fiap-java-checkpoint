package br.com.fiapride.model;

public class Veiculo {
	public String proprietario; // Proprietário pode ser transferido, por isso deixar público
	private String placa;
	private double qtdCombustivel;
	private double capacidadeTanque;
	
	public Veiculo(String proprietario, String placa, double litros) {
		this.proprietario = proprietario;
		this.placa = placa;
		this.capacidadeTanque = litros;
		this.qtdCombustivel = .0d;
	}
	
	public String getPlaca() {
		return this.placa;
	}
	
	public void setPlaca(String novaPlaca) {
		// Aqui vai uma lógica que, para fins didáticos, não será implementada,
		// onde a troca só deve ser feita caso a placa tenha sido legalmente trocada
		// pelo Detran, seja por troca de estados ou para adoção da nova placa
		// do padrão Mercosul (para casos nacionais. Casos internacionais devem ser tratados separadamente)
		
		// Uma outra alternativa a ser explorada é simplesmente recadastrar o veículo
		// e não permitir a troca das placas pelo sistema
		
		this.placa = novaPlaca;
	}
	
	public void abastecerCombustivel(double litros) {
		if (litros < 0) {
			System.out.println("Valor informado inválido!");
			return;
		}
		
		if (this.qtdCombustivel + litros > this.capacidadeTanque) {
			System.out.println("O tanque já está cheio!");
			return;
		}
		
		this.qtdCombustivel += litros;
	}
	
	public void consumirCombustivel(double litros) {
		if (litros < 0) {
			System.out.println("Valor informado inválido!");
			return;
		}
		
		if (this.qtdCombustivel < litros) {			
			System.out.println("Combustível no tanque insuficiente!");
			return;
		}
		
		this.qtdCombustivel -= litros;
	}
	
	public double getQtdCombustivel() {
		return this.qtdCombustivel;
	}

	public double getCapacidadeTanque() {
		return this.capacidadeTanque;
	}
}
