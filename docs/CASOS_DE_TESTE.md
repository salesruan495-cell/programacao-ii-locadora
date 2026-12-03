# Casos de verificação funcional

Registrar dados fictícios, procedimento, resultado esperado, resultado observado e situação. Abaixo estão **cenários sugeridos**, não resultados já comprovados.

| ID | Cenário | Resultado esperado | Resultado observado | Situação |
|---|---|---|---|---|
| CT01 | Cadastrar veículo com placa inédita | Cadastro aceito | ["Carro cadastrado com sucesso." e o veículo aparece na listagem como Disponível] | [Passou ] |
| CT02 | Cadastrar dois veículos com mesma placa | Segunda tentativa recusada | ["Erro: Já existe um veículo cadastrado com a placa ABC1D23."] | [Passou] |
| CT03 | Locar carro por 2 dias com diária de R$ 100 | Total de R$ 240 | ["Locação #1 ... Dias: 2 | Total: R$ 240.00 | Status: Ativa" (100 × 2 + 40)] | [Passou] |
| CT04 | Locar motocicleta por 7 dias com diária de R$ 100 | Total de R$ 630 | [p"Locação  Dias: 7 | Total: R$ 630.00 | Status: Ativa" (700 com 10% de desconto)] | [Passou] |
| CT05 | Locar veículo já indisponível | Operação recusada e estado preservado | ["Erro: O veículo de placa ABC1D23 não está disponível." Nenhuma locação nova foi criada e o veículo continuou locado] | [Passou] |
| CT06 | Informar 0 dias para locação | Operação recusada com mensagem clara | ["Erro: A quantidade de dias deve ser maior que zero."] | [Passou] |
| CT07 | Devolver veículo de locação ativa | Locação encerrada e veículo disponível | ["Devolução registrada." A locação #1 passou a "Finalizada em" com a data; o teste automatizado confirmou o veículo disponível de novo] | [Passou] |
| CT08 | Devolver veículo sem locação ativa | Operação recusada | [Locação já devolvida: "Erro: A locação #1 já foi finalizada." ID inexistente: "Erro: Locação não encontrada com o ID 99"] | [Passou] |
| CT09 | Reiniciar aplicativo após cadastrar dados (somente bônus JDBC) | Dados persistidos recuperados | [Não aplicável: o grupo não implementou o banco de dados ] | [não aplicável] |

**Observação:** os valores indicados em CT03 e CT04 são dados fictícios de teste que aplicam as fórmulas do enunciado.
