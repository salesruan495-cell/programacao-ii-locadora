/*Carro: Baseado em Veículo.
Guarda o número de portas e define a regra de preço do carro:
valor total = diária × dias + taxa fixa de R$ 40.*/

public class Carro extends Veiculo {
    private static final double TAXA_FIXA = 40.00;

    private int portas;

    public Carro(String placa, String marca, String modelo, double valorDiaria, int portas)
            throws RegraNegocioException {
        super(placa, marca, modelo, valorDiaria);

        if (portas <= 0) {
            throw new RegraNegocioException("O número de portas precisa ser maior que zero.");
        }
        this.portas = portas;
    }

    public int getPortas() {
        return portas;
    }

    @Override
    public double calcularValorLocacao(int dias) throws RegraNegocioException {
        validarDias(dias);
        return getValorDiaria() * dias + TAXA_FIXA;
    }

    @Override
    public String toString() {
        return String.format("Carro | Placa: %s | %s %s | Portas: %d | Diária: R$ %.2f | %s",
                getPlaca(), getMarca(), getModelo(), portas, getValorDiaria(),
                isDisponivel() ? "Disponível" : "Locado");
    }
}