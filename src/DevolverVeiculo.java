/**
     * Realiza a devolução de um veículo e encerra a locação correspondente (RF06).
*/
    public Locacao devolverVeiculo(int idLocacao) {
        for (Locacao locacao : locacoes) {
            if (locacao.getId() == idLocacao) {
                // Regra de negócio: impede reprocessar uma devolução já concluída
                if (!locacao.isAtiva()) {
                    throw new IllegalStateException("A locação #" + idLocacao + " já foi finalizada.");
                }
                
                // Encerra a locação, salva a data atual e libera o veículo (disponivel = true)
                locacao.finalizarLocacao();
                return locacao;
            }
        }
        throw new IllegalArgumentException("Locação não encontrada com o ID #" + idLocacao);
    }