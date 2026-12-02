/**
 * Registra uma nova locação no sistema (RF04).        
 */
public Locacao registrarLocacao(String cpfCliente, String placaVeiculo, int dias)
        throws RegraNegocioException { // Alteração 1: permite que o erro chegue ao Main.

    if (dias <= 0) {
        throw new RegraNegocioException("A quantidade de dias deve ser maior que zero.");
    }

    Cliente clienteEncontrado = null;
    for (Cliente c : clientes) {
        if (c.getCpf().equals(cpfCliente)) {
            clienteEncontrado = c;
            break;
        }
    }

    if (clienteEncontrado == null) {
        throw new RegraNegocioException("Cliente não encontrado com o CPF: " + cpfCliente);
    }
    Veiculo veiculoEncontrado = null;
    for (Veiculo v : veiculos) {
        if (v.getPlaca().equalsIgnoreCase(placaVeiculo)) {
            veiculoEncontrado = v;
            break;
        }
    }

    if (veiculoEncontrado == null) {
        throw new RegraNegocioException("Veículo não encontrado com a placa: " + placaVeiculo);
    }

    if (!veiculoEncontrado.isDisponivel()) {
        throw new RegraNegocioException(
                "O veículo de placa " + placaVeiculo + " não está disponível.");
    }

    Locacao novaLocacao = new Locacao(clienteEncontrado, veiculoEncontrado, dias);
    locacoes.add(novaLocacao);
    return novaLocacao;
}
