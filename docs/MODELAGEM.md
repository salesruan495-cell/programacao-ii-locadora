# Modelagem do sistema

Preencha com o modelo **realmente implementado**. É aceito um diagrama de classes simplificado ou uma descrição estruturada.

## Classes e responsabilidades

| Classe/interface | Papel | Atributos e métodos principais | Relacionamentos |
|---|---|---|---|
| `Locavel` (interface) | Contrato do que pode ser alugado | `calcularValorLocacao(int dias)`, `isDisponivel()`, `marcarComoLocado()`, `marcarComoDisponivel()` | Implementada por `Veiculo` |
| `Veiculo` (abstrata) | Dados e comportamento comuns a todo veículo | `placa` (em maiúsculas), `marca`, `modelo`, `valorDiaria`, `disponivel`. Valida os dados no construtor, implementa `isDisponivel`, `marcarComoLocado` e `marcarComoDisponivel`; `validarDias` protegido. Não implementa `calcularValorLocacao` | Implementa `Locavel`; superclasse de `Carro` e `Moto` |
| `Carro` | Veículo de passeio | `portas` (maior que zero); `calcularValorLocacao` = diária × dias + taxa fixa de R$ 40,00 | Herda de `Veiculo` |
| `Moto` | Motocicleta | `cilindradas` (maior que zero); `calcularValorLocacao` = diária × dias, com 10% de desconto a partir de 7 dias | Herda de `Veiculo` |
| `Cliente` | Pessoa que loca veículos | `id`, `nome` (não vazio), `cpf` (11 dígitos numéricos) | Associado a `Locacao` |
| `Locacao` | Registro de uma locação | `id` (contador estático), `cliente`, `veículo`, `dias`, `dataInicio`, `dataDevolucao`, `valorTotal`, `ativa`. O construtor valida, calcula o valor e marca o veículo como locado; `finalizarLocacao()` encerra e libera o veículo | Associa um `Cliente` a um `Veiculo` |
| `RepositorioClientes` | Guarda os clientes e impede CPF duplicado | `cadastrar`, `buscarPorCpf`, `buscarPorId`, `listar` | Guarda objetos `Cliente` |
| `RepositorioVeiculos` | Guarda os veículos e impede placa duplicada (entre carros e motos) | `cadastrarCarro`, `cadastrarMoto`, `buscarPorPlaca`, `listar` | Guarda objetos `Veiculo` |
| `SistemaLocacao` | Fachada com as regras de negócio | `cadastrarCliente`, `cadastrarCarro`, `cadastrarMoto`, `buscarVeiculoPorPlaca`, `listarVeiculos`, `registrarLocacao`, `devolverVeiculo(int idLocacao)`, `listarLocacoes`, `listarClientes` | Possui os dois repositórios e a lista de `Locacao`; usa `ValidacoesLocacao` |
| `ValidacoesLocacao` | Validações reutilizáveis de entrada | `validarEntrada`, `validarDias`, `validarDiaria` (métodos estáticos) | Lança `RegraNegocioException` |
| `RegraNegocioException` | Exceção personalizada para violações de regra | Construtor com mensagem | Herda de `Exception` |
| `Main` | Menu de console | `main`, métodos de cadastro, consulta, locação, devolução e listagem, e leitura de dados. Trata `RegraNegocioException` com try/catch | Usa `SistemaLocacao` |
| `JanelaPrincipal`, `TelaClientes`, `TelaVeiculos`, `TelaLocacao`, `TelaDevolucao`, `EstiloTela`, `IconeCarro` | Interface gráfica (Java Swing) | Janela inicial com botões para as telas de clientes, veículos, locação e devolução; `EstiloTela` padroniza cores e botões | Usam o mesmo `SistemaLocacao` do menu |

## Decisões de projeto

- **Herança:** [Herança: Carro e Moto herdam de Veiculo, que concentra placa, marca, modelo, diária, disponibilidade e as validações dos dados comuns. Cada subclasse acrescenta só o que é próprio (portas ou cilindradas) e a regra de preço.]
- **Classe/método abstrato:** [Classe/método abstrato: Veiculo é abstrata e não implementa calcularValorLocacao, porque não existe um cálculo genérico válido: o preço depende do tipo de veículo. Cada subclasse concreta é obrigada a implementá-lo.]
- **Polimorfismo:** [o construtor de Locacao chama veiculo.calcularValorLocacao(dias) sobre a referência Veiculo. Em tempo de execução roda a versão de Carro (diária × dias + R$ 40,00) ou a de Moto (com 10% de desconto a partir de 7 dias), sem nenhum if que teste o tipo.]
- **Interface Java:** [Locavel define o que qualquer item alugável precisa fazer: calcular o valor, informar a disponibilidade e mudar de estado. Veiculo a implementa com implements.
Exceção personalizada: RegraNegocioException (verificada, herda de Exception) representa a violação de uma regra do sistema: campo vazio, dias ou diária inválidos, CPF inválido ou duplicado, placa duplicada, veículo ou cliente não encontrado, veículo indisponível e locação já finalizada. As classes de domínio a lançam com throw, e o Main e as telas a tratam com try/catch, mostrando a mensagem sem derrubar o programa.]
- **Exceção personalizada:** [Exceção personalizada: RegraNegocioException (verificada, herda de Exception) representa a violação de uma regra do sistema: campo vazio, dias ou diária inválidos, CPF inválido ou duplicado, placa duplicada, veículo ou cliente não encontrado, veículo indisponível e locação já finalizada. As classes de domínio a lançam com throw, e o Main e as telas a tratam com try/catch, mostrando a mensagem sem derrubar o programa.]

## Diagrama

[Locavel (interface)
   └── Veiculo (abstrata)
          ├── Carro
          └── Moto

Locacao ──> Cliente
Locacao ──> Veiculo
SistemaLocacao ── contém ──> RepositorioClientes, RepositorioVeiculos, lista de Locacao
Main e JanelaPrincipal ──> SistemaLocacao]
