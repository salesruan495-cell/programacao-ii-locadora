/*Moto: Também baseado em Veiculo.
Guarda as cilindradas e define a regra de preço da moto:
valor total = diária × dias, com 10% de descontp a partir de 7 dias.*/

public class Moto extends Veiculo {
    private static final int DIAS_PARA_DESCONTO = 7;
    private static final double FATOR_DESCONTO = 0.90;

    private int cilindradas;

    public Moto(String placa, String marca, String modelo, double valorDiaria, int cilindradas)
            throws RegraNegocioException {
        super(placa, marca, modelo, valorDiaria);

        if (cilindradas <= 0) {
            throw new RegraNegocioException("As cilindradas precisam ser maiores que zero.");
        }
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    @Override
    public double calcularValorLocacao(int dias) throws RegraNegocioException {
        validarDias(dias);
        double total = getValorDiaria() * dias;
        if (dias >= DIAS_PARA_DESCONTO) {
            total = total * FATOR_DESCONTO;
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Moto | Placa: %s | %s %s | %dcc | Diária: R$ %.2f | %s",
                getPlaca(), getMarca(), getModelo(), cilindradas, getValorDiaria(),
                isDisponivel() ? "Disponível" : "Locado");
    }
}