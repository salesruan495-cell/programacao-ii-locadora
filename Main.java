import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        SistemaLocacao sistema = new SistemaLocacao();
        int opcao;

        do {
            exibirMenu();
            opcao = lerInt("Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarCarro(sistema);
                    case 2 -> cadastrarMoto(sistema);
                    case 3 -> cadastrarCliente(sistema);
                    case 4 -> consultarPorPlaca(sistema);
                    case 5 -> listarVeiculos(sistema);
                    case 6 -> registrarLocacao(sistema);
                    case 7 -> devolverVeiculo(sistema);
                    case 8 -> listarLocacoes(sistema);
                    case 0 -> System.out.println("Encerrando o sistema. Até logo!");
                    default -> System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (RegraNegocioException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);

        entrada.close();
    }

    // ---------- Menu ----------

    private static void exibirMenu() {
        System.out.println();
        System.out.println("===== SISTEMA DE LOCAÇÃO DE VEÍCULOS =====");
        System.out.println("1 - Cadastrar carro");
        System.out.println("2 - Cadastrar moto");
        System.out.println("3 - Cadastrar cliente");
        System.out.println("4 - Consultar veículo por placa");
        System.out.println("5 - Listar veículos");
        System.out.println("6 - Registrar locação");
        System.out.println("7 - Devolver veículo");
        System.out.println("8 - Listar locações");
        System.out.println("0 - Sair");
    }

    // ---------- Operações ----------

    private static void cadastrarCarro(SistemaLocacao sistema) {
        String placa = lerTexto("Placa: ");
        String modelo = lerTexto("Modelo: ");
        double diaria = lerDouble("Valor da diária: ");
        int portas = lerInt("Número de portas: ");
        sistema.cadastrarCarro(placa, modelo, diaria, portas);
        System.out.println("Carro cadastrado com sucesso.");
    }

    private static void cadastrarMoto(SistemaLocacao sistema) {
        String placa = lerTexto("Placa: ");
        String modelo = lerTexto("Modelo: ");
        double diaria = lerDouble("Valor da diária: ");
        int cilindradas = lerInt("Cilindradas: ");
        sistema.cadastrarMoto(placa, modelo, diaria, cilindradas);
        System.out.println("Moto cadastrada com sucesso.");
    }

    private static void cadastrarCliente(SistemaLocacao sistema) {
        String cpf = lerTexto("CPF: ");
        String nome = lerTexto("Nome: ");
        sistema.cadastrarCliente(cpf, nome);
        System.out.println("Cliente cadastrado com sucesso.");
    }

    private static void consultarPorPlaca(SistemaLocacao sistema) {
        String placa = lerTexto("Placa: ");
        Veiculo veiculo = sistema.buscarVeiculoPorPlaca(placa);
        System.out.println(veiculo);
    }

    private static void listarVeiculos(SistemaLocacao sistema) {
        List<Veiculo> veiculos = sistema.listarVeiculos();
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }
        veiculos.forEach(System.out::println);
    }

    private static void registrarLocacao(SistemaLocacao sistema) {
        String cpf = lerTexto("CPF do cliente: ");
        String placa = lerTexto("Placa do veículo: ");
        int dias = lerInt("Quantidade de dias: ");
        Locacao locacao = sistema.registrarLocacao(cpf, placa, dias);
        System.out.println("Locação registrada:");
        System.out.println(locacao);
    }

    private static void devolverVeiculo(SistemaLocacao sistema) {
        String placa = lerTexto("Placa do veículo a devolver: ");
        Locacao locacao = sistema.devolver(placa);
        System.out.println("Devolução registrada:");
        System.out.println(locacao);
    }

    private static void listarLocacoes(SistemaLocacao sistema) {
        List<Locacao> locacoes = sistema.listarLocacoes();
        if (locacoes.isEmpty()) {
            System.out.println("Nenhuma locação registrada.");
            return;
        }
        locacoes.forEach(System.out::println);
    }

    // ---------- Leitura segura de entradas ----------

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    private static int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Double.parseDouble(entrada.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número (ex.: 120.50).");
            }
        }
    }
} {
    
}
