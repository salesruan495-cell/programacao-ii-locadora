/* RepositorioVeiculos: guarda e consulta os veículos da locadora.
Recusa placa repetida, mesmo entre carro e moto. A placa é comparada já
normalizada (sem espaços nas pontas e em maiúsculas).
buscarPorPlaca() devolve null se não achar; listar() devolve uma cópia da lista. */

import java.util.ArrayList;
import java.util.List;

public class RepositorioVeiculos {
    private final List<Veiculo> veiculos = new ArrayList<>();

    public Carro cadastrarCarro(String placa, String marca, String modelo,
            double valorDiaria, int portas) throws RegraNegocioException {

        Carro carro = new Carro(placa, marca, modelo, valorDiaria, portas);
        adicionar(carro);
        return carro;
    }

    public Moto cadastrarMoto(String placa, String marca, String modelo,
            double valorDiaria, int cilindradas) throws RegraNegocioException {

        Moto moto = new Moto(placa, marca, modelo, valorDiaria, cilindradas);
        adicionar(moto);
        return moto;
    }

    private void adicionar(Veiculo veiculo) throws RegraNegocioException {
        if (buscarPorPlaca(veiculo.getPlaca()) != null) {
            throw new RegraNegocioException(
                    "Já existe um veículo cadastrado com a placa " + veiculo.getPlaca() + ".");
        }
        veiculos.add(veiculo);
    }

    public Veiculo buscarPorPlaca(String placa) {
        if (placa == null) {
            return null;
        }
        String procurada = placa.trim().toUpperCase();

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equals(procurada)) {
                return v;
            }
        }
        return null;
    }

    public List<Veiculo> listar() {
        return new ArrayList<>(veiculos);
    }
}