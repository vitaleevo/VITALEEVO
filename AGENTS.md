# Instruções do projecto ATENDE

## Balanço obrigatório no fim de cada tarefa

Inclua automaticamente um bloco **Balanço do ATENDE** na resposta final de cada tarefa neste repositório, mesmo quando a tarefa estiver parcial ou bloqueada. Use português de Angola e indique:

- **Progresso** — percentagem global estimada e percentagem da fase actual.
- **Fase** — código, nome e estado da fase segundo o roadmap.
- **Estado final** — posição face à conclusão do projecto e estado da homologação quando aplicável.
- **Pendências** — critérios e dependências que faltam, em ordem de prioridade.
- **Próximo passo** — a próxima acção concreta, indicando qualquer dependência externa.

Consulte `doc/11-ROADMAP.md`, `docs/rastreabilidade.md` e as evidências disponíveis antes de calcular o avanço. Na ausência de pesos aprovados, dê peso igual a cada fase do roadmap e estime a percentagem de cada fase pela proporção dos seus marcos verificados. Indique que a percentagem global é uma estimativa por marcos. Separe o avanço da implementação da homologação formal. Use evidências de execução para relatar testes.

## Convenções de código

- Escreva em português de Angola os nomes novos de ficheiros, tipos, funções, variáveis e constantes sob controlo do projecto. Use identificadores descritivos e preserve a grafia obrigatória de bibliotecas, ferramentas e contratos existentes.
- Use comentários em português, junto à declaração da função, para explicar o propósito, uma regra de negócio ou uma decisão pouco óbvia. O código deve explicar as operações correntes por meio dos nomes e da estrutura.
- Aplique Clean Code, KISS e DRY. Dê uma responsabilidade clara a cada função e ficheiro, prefira a solução mais simples e reutilize lógica comum quando a abstracção reduzir a duplicação sem perder clareza.
- Limite cada ficheiro de código escrito à mão a 250 linhas físicas, incluindo comentários e linhas em branco. Divida ficheiros por responsabilidade antes de ultrapassar o limite. Artefactos gerados por ferramentas seguem o formato de origem. Execute `node scripts/verificar-tamanho-codigo.mjs` antes de concluir.
- Use atribuições compostas quando a intenção for actualizar a própria variável e o comportamento for equivalente. Por exemplo, escreva `saldo += valor` para acumular em `saldo`.
