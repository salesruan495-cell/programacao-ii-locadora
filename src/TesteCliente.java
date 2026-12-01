/*TesteCliente: teste manual.
 Cadastra um cliente válido e depois tenta repetir o CPF para verificar se a exceção é lançada e tratada no
 try/catch, sem derrubar o programa. Pode ser apagado depois, pois o
 
 Main final é da Pessoa 5
*/
/**
 * TesteCliente: teste manual do cadastro de clientes (RF02).
 * Cadastra clientes válidos e tenta casos inválidos (CPF repetido,
 * nome vazio, CPF curto, CPF com letra, id inexistente) para verificar
 * se a RegraNegocioException é lançada e tratada no try/catch sem
 * derrubar o programa. Pode ser apagado depois, pois o Main final
 * é da Pessoa 5.
 */
public class TesteCliente {
    public static void main(String[] args) {
        RepositorioClientes repo = new RepositorioClientes();

        // 1. Caso válido
        tentar(repo, "Ana", "12345678901");

        // 2. Casos inválidos
        tentar(repo, "Bia", "12345678901");  // CPF repetido
        tentar(repo, "   ", "98765432100");  // nome vazio
        tentar(repo, "Caio", "12345");       // CPF curto
        tentar(repo, "Dani", "1234567890a"); // CPF com letra

        // 3. Outro cliente válido (o id deve ser 2)
        tentar(repo, "Eva", "11122233344");

        // 4. Buscas
        try {
            System.out.println("Busca id 1: " + repo.buscarPorId(1));
            repo.buscarPorId(99); // não existe
        } catch (RegraNegocioException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // 5. Listagem
        System.out.println("Todos os clientes:");
        for (Cliente c : repo.listar()) {
            System.out.println("  " + c);
        }
    }

    // Tenta cadastrar e mostra o resultado ou o motivo da recusa
    private static void tentar(RepositorioClientes repo,
                               String nome, String cpf) {
        try {
            System.out.println("OK: " + repo.cadastrar(nome, cpf));
        } catch (RegraNegocioException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}