/**
 * Realiza a devolução de um veículo e encerra a locação correspondente (RF06).
 *
 * @throws RegraNegocioException se a locação já foi finalizada ou se o ID não foi encontrado.
 */
//
public Locacao devolverVeiculo(int idLocacao) throws RegraNegocioException {
    for (Locacao locacao : locacoes) {
        if (locacao.getId() == idLocacao) {
            if (!locacao.isAtiva()) {
                throw new RegraNegocioException("A locação #" + idLocacao + " já foi finalizada.");
            }

            locacao.finalizarLocacao();
            return locacao;
        }
    }

    throw new RegraNegocioException("Locação não encontrada com o ID #" + idLocacao);
}
