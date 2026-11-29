/**
     * Registra uma nova locação no sistema (RF04).
     **/
    public Locacao registrarLocacao(String cpfCliente, String placaVeiculo, int dias) {
        // Regra de negócio: impede locações com duração nula ou negativa
        if (dias <= 0) {
            throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero.");
        }

        // Busca o cliente na base cadastrada
        Cliente clienteEncontrado = null;
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpfCliente)) {
                clienteEncontrado = c;
                break;
            }
        }
        if (clienteEncontrado == null) {
            throw new IllegalArgumentException("Cliente não encontrado com o CPF: " + cpfCliente);
        }

        // Busca o veículo pela placa (ignorando maiúsculas/minúsculas)
        Veiculo veiculoEncontrado = null;
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placaVeiculo)) {
                veiculoEncontrado = v;
                break;
            }
        }
        if (veiculoEncontrado == null) {
            throw new IllegalArgumentException("Veículo não encontrado com a placa: " + placaVeiculo);
        }

        // Regra de negócio: garante que um veículo alugado não seja locado novamente
        if (!veiculoEncontrado.isDisponivel()) {
            throw new IllegalStateException("O veículo de placa " + placaVeiculo + " não está disponível.");
        }

        // Instancia a locação (o construtor aplica o cálculo do RF05 e bloqueia o veículo)
        Locacao novaLocacao = new Locacao(clienteEncontrado, veiculoEncontrado, dias);
        locacoes.add(novaLocacao);
        return novaLocacao;
    }