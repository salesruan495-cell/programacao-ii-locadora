import java.util.ArrayList;
import java.util.List;

public class SistemaLocacao {

    private RepositorioClientes repoClientes = new RepositorioClientes();
    private RepositorioVeiculos repoVeiculos = new RepositorioVeiculos();
    private List<Locacao> locacoes = new ArrayList<>();

    public Cliente cadastrarCliente(String cpf, String nome)
            throws RegraNegocioException {

        ValidacoesLocacao.validarEntrada(cpf, "CPF");
        ValidacoesLocacao.validarEntrada(nome, "nome");

        return repoClientes.cadastrar(nome, cpf.trim());
    }

    public List<Cliente> listarClientes() {
        return repoClientes.listar();
    }

    public Carro cadastrarCarro(String placa, String marca, String modelo,
            double diaria, int portas) throws RegraNegocioException {

        validarDadosVeiculo(placa, marca, modelo, diaria);
        return repoVeiculos.cadastrarCarro(placa, marca, modelo, diaria, portas);
    }

    public Moto cadastrarMoto(String placa, String marca, String modelo,
            double diaria, int cilindradas) throws RegraNegocioException {

        validarDadosVeiculo(placa, marca, modelo, diaria);
        return repoVeiculos.cadastrarMoto(placa, marca, modelo, diaria, cilindradas);
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) throws RegraNegocioException {
        ValidacoesLocacao.validarEntrada(placa, "placa");

        Veiculo veiculo = repoVeiculos.buscarPorPlaca(placa);
        if (veiculo == null) {
            throw new RegraNegocioException(
                    "Veículo não encontrado com a placa: " + placa.trim());
        }
        return veiculo;
    }

    public List<Veiculo> listarVeiculos() {
        return repoVeiculos.listar();
    }

    public Locacao registrarLocacao(String cpfCliente, String placaVeiculo, int dias)
            throws RegraNegocioException {

        ValidacoesLocacao.validarEntrada(cpfCliente, "CPF");
        ValidacoesLocacao.validarEntrada(placaVeiculo, "placa");
        ValidacoesLocacao.validarDias(dias);

        Cliente cliente = repoClientes.buscarPorCpf(cpfCliente.trim());
        if (cliente == null) {
            throw new RegraNegocioException(
                    "Cliente não encontrado com o CPF: " + cpfCliente.trim());
        }

        Veiculo veiculo = buscarVeiculoPorPlaca(placaVeiculo);

        if (!veiculo.isDisponivel()) {
            throw new RegraNegocioException(
                    "O veículo de placa " + veiculo.getPlaca() + " não está disponível.");
        }

        Locacao locacao = new Locacao(cliente, veiculo, dias);
        locacoes.add(locacao);
        return locacao;
    }

    public Locacao devolverVeiculo(int idLocacao) throws RegraNegocioException {
        for (Locacao locacao : locacoes) {
            if (locacao.getId() == idLocacao) {
                if (!locacao.isAtiva()) {
                    throw new RegraNegocioException(
                            "A locação #" + idLocacao + " já foi finalizada.");
                }
                locacao.finalizarLocacao();
                return locacao;
            }
        }
        throw new RegraNegocioException(
                "Locação não encontrada com o ID #" + idLocacao);
    }

    public List<Locacao> listarLocacoes() {
        return new ArrayList<>(locacoes);
    }

    private void validarDadosVeiculo(String placa, String marca, String modelo,
            double diaria) throws RegraNegocioException {

        ValidacoesLocacao.validarEntrada(placa, "placa");
        ValidacoesLocacao.validarEntrada(marca, "marca");
        ValidacoesLocacao.validarEntrada(modelo, "modelo");
        ValidacoesLocacao.validarDiaria(diaria);
    }
}
