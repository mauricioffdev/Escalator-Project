### Documentação Técnica do Projeto Escalator

Este documento detalha as principais tecnologias, conceitos de programação e estruturas de dados utilizados no desenvolvimento do **Escalator**, um sistema para treino de escalas e harmonia musical em Java.

#### 1. Conceitos de Orientação a Objetos (POO)

O projeto foi construído com base em princípios de POO para garantir modularidade e organização.

* **Classes**: O código é organizado em classes com responsabilidades bem definidas:
    * `App`: A classe principal, responsável pela interação com o usuário, menus e orquestração das operações.
    * `Escala`: Uma classe de "modelo" que define as propriedades de uma escala (nome e intervalos) e a lógica para calcular as notas.
    * `GeradorDePadroes`: Uma classe de "serviço" que encapsula a lógica de negócio para gerar padrões de treino (sequências e tríades).
    * `Nota` (Enum): Uma classe especial que representa um conjunto fixo de constantes (as 12 notas musicais), garantindo a integridade dos dados.

* **Encapsulamento**: As classes ocultam seus dados internos e expõem apenas a funcionalidade necessária. Por exemplo, a classe `Escala` tem um `array` de `intervalos` privado, e o acesso a ele é feito por meio do método público `calcularNotas()`. Isso impede que o estado interno do objeto seja modificado acidentalmente.

* **Métodos e Atributos Estáticos**: Foram usados para funcionalidades que não precisam de uma instância de objeto:
    * **Atributos Estáticos (`static`)**: Variáveis como `CICLO_SUSTENIDOS_EXIBICAO` e `TONICAS_MAIORES_DE_BEMOL` são estáticas porque são constantes e compartilhadas por todas as partes do programa, sem a necessidade de criar um objeto `App`.
    * **Métodos Estáticos (`static`)**: Métodos como `coletarTonica()` e `isTonicaDeBemol()` são estáticos porque realizam uma tarefa que não depende do estado de um objeto específico, podendo ser chamados diretamente da classe `App`.

#### 2. Estruturas de Dados e Coleções

O projeto faz uso de coleções de dados para armazenar e manipular informações de forma eficiente.

* **Arrays (`[]`)**: Usados para armazenar sequências de valores de um tipo específico. Por exemplo, o `int[] intervalos` da classe `Escala` define os intervalos de semitons de uma escala, e os `String[]` são usados para armazenar os nomes dos tons nos ciclos.

* **Listas (`List`)**: A `java.util.List` foi amplamente utilizada para coleções dinâmicas de objetos, como a lista de `Nota`s da escala calculada.
    * `ArrayList`: A implementação de lista mais comum, usada para armazenar as notas de uma escala (`List<Nota>`) e as sequências de padrões (`List<String>`), pois permite adicionar e acessar elementos facilmente.
    * `stream`: O uso de `stream()` para mapear e coletar dados (`.map().collect(Collectors.toList())`) é uma forma moderna e funcional de processar coleções em Java.

* **Mapas (`Map`)**: A `java.util.Map` foi fundamental para armazenar pares de chave-valor e mapear notações musicais.
    * `Map.of()`: Usado para criar mapas imutáveis de forma concisa, como `BEMOL_TO_SHARP`, garantindo que os dados não sejam alterados após a inicialização.
    * `getOrDefault()`: Um método seguro para buscar valores, retornando um valor padrão se a chave não for encontrada, evitando erros de `NullPointerException`.

#### 3. Sintaxe e Recursos da Linguagem

* **Enums**: A classe `Nota` foi implementada como um `enum`, a estrutura ideal para um conjunto de constantes fixo. O `enum` facilita o uso e a validação das notas, além de ser facilmente convertível para um valor numérico modular (0-11) para cálculos.
* **Controle de Fluxo**:
    * **Laços de Repetição (`do-while`, `for`)**: O `do-while` principal mantém o programa rodando até que o usuário decida sair, enquanto os laços `for` são usados para iterar sobre as notas de uma escala e gerar os padrões.
    * **Estruturas Condicionais (`if`, `else if`, `switch`)**: Usadas para direcionar a lógica do programa, como na escolha do modo (Maior ou Menor) e na seleção da opção de padrão de treino.
* **Manipulação de Strings**: Métodos como `toUpperCase()`, `replace()`, `contains()` e `String.format()` foram usados para processar e formatar a entrada do usuário e a saída do console, tornando a interação mais intuitiva e as saídas mais legíveis.
* **Tratamento de Exceções (`try-catch`)**: O bloco `try-catch` é usado para lidar com o erro de `IllegalArgumentException` quando o usuário digita uma nota inválida, garantindo que o programa não pare de forma abrupta.

#### 4. Licks fixos e base de conhecimento (`tabs-kb`)

A base local de tablaturas e contratos fica em `src/main/resources/tabs-kb/`:

* `pdf/`: material de referência (PDF, TXT e imagem) usado para derivar os licks. Os arquivos de referência não entram neste commit; o que é versionado são os dados derivados em `json/`.
* `json/licks-penta-am-m7-fonte.json`: dados posicionais extraídos da fonte original (glifos, palavras e linhas da tablatura), usados como evidência nas auditorias musicais.
* `json/licks-penta-am-m7.json`: espelho legível dos licks das escalas, gerado a partir dos DTOs públicos. Contém `id`, `padraoOpcao`, `modo`, `titulo`, `tonica`, `alphaTex`, `tablatura`, `referencia` e os compassos com `unidades`, `tuplet`, `ponto`, `parens`, `bendPontos` e os sinalizadores `bendFull`, `vibrato`, `pullOff`, `hammerOn`, `slide`, `tie` e `tieDestino`.
* `json/licks-zakk-wylde.json`: espelho separado do grupo Zakk Wylde, com a mesma estrutura.
* `json/licks-blues-hot-licks.json`: espelho separado dos dez licks de Blues Hot Licks, com a mesma estrutura e tônica fixa `Em/G`.
* `json/licks-heavy-80s.json`: espelho separado dos seis licks de Heavy 80s, com a mesma estrutura e tônica fixa `Em/G`.
* `json/licks-arpejos-em.json`: espelho separado dos cinco licks com arpejos em Em, com a mesma estrutura e tônica fixa `Em/G`.
* `json/convencoes-licks.json`: contrato aplicado a todo lick novo (título, grupo por escala, velocidade, referência e notas cromáticas documentadas).

`GeradorDeLicks` centraliza vinte e oito licks prontos, selecionáveis pelo próprio dropdown **Padrão**:

| Valor | ID legado | Escala | Título | Conteúdo |
| --- | --- | --- | --- | --- |
| `42` | `frigio-dominante` | Menor harmônica (modo 5) | Lick 1 | E Frígio Dominante; 16 semicolcheias + 4 semicolcheias, 12 sextinas (6:4) e nota final com vibrato |
| `43` | `penta-m7-bluesy` | Pentatônica m7 (modo 3) | Lick 1 | quatro grupos de tercina `G7` (bend full) -> `B5` -> `e5`; final `B8` com bend full |
| `44` | `penta-m7-zw` | Pentatônica m7 (modo 3) | Lick 2 | dois compassos de tercinas e `D7` (Lá na 4ª corda) sustentado |
| `45` | `penta-m7-03` | Pentatônica m7 (modo 3) | Lick 3 | bend full na primeira nota `G7`, pull-offs `B8->B5` e `G8->G7->G5`, passagem cromática `G8` documentada, acorde `B5+G5` e final `D7` |
| `46` | `zakk-wylde-1` | Zakk Wylde (modo 14) | Lick 1 | três sistemas/compassos: bends em `B15` e `G14`, cadeia `e12h15h12` em tercina de semicolcheias, segundo sistema em 12 colcheias de tercina e final `G14->G12` em `quarter/eighth/eighth/half` |
| `47` | `zakk-wylde-2` | Zakk Wylde (modo 14) | Lick 2 | 16 semicolcheias + sequência descendente com slide final `e7->e9` |
| `48` | `zakk-wylde-3` | Zakk Wylde (modo 14) | Lick 3 | `e17` com bend release `{ b (0 4 4 0) }`, ligado e em quarto pontuado (6), pull para `e15`, `B17` na segunda corda com vibrato; segundo compasso com 9 tercinas, slide `G14->G12` e `D14` final ligada com vibrato |
| `49` | `blues-hot-lick-1` | Blues Hot Licks (modo 15) | Lick 1 | dois compassos em semicolcheias com bend de meio tom em `E15`, hammer `E15-E16` e bends full; fecha em `D14` inteira |
| `50` | `blues-hot-lick-2` | Blues Hot Licks (modo 15) | Lick 2 | doze colcheias de tercina descendo até `G9` ligado, sustentado no compasso final |
| `51` | `blues-hot-lick-3` | Blues Hot Licks (modo 15) | Lick 3 | quatro compassos com bends, hammer/pull e acorde `B12+G12`; fecha em `E12` inteira |
| `52` | `blues-hot-lick-4` | Blues Hot Licks (modo 15) | Lick 4 | slides em tercinas de colcheias e bend full em `E17`; fecha em `E15` |
| `53` | `blues-hot-lick-5` | Blues Hot Licks (modo 15) | Lick 5 | dois compassos abertos em Em com bend de meio tom em `G2`, hammer/pull 3-0 e pull 2-0; fecha em `D2` |
| `54` | `blues-hot-lick-6` | Blues Hot Licks (modo 15) | Lick 6 | alterna G, B e E com bend em `E14` e bend full em `E17` com vibrato |
| `55` | `blues-hot-lick-7` | Blues Hot Licks (modo 15) | Lick 7 | sequência de semicolcheias, acordes `B+G` descendentes e `D14` final |
| `56` | `blues-hot-lick-8` | Blues Hot Licks (modo 15) | Lick 8 | alterna B e E até `B17` ligado e sustentado com vibrato |
| `57` | `blues-hot-lick-9` | Blues Hot Licks (modo 15) | Lick 9 | hammer `B12-B14`, descida até `G9` e bend full em `G11` |
| `58` | `blues-hot-lick-10` | Blues Hot Licks (modo 15) | Lick 10 | alterna bends em `G11`, slides e hammer/pull `B15-B17-B15` até `E15` com vibrato |
| `59` | `heavy-80s-lick-1` | Licks Heavy 80s (modo 16) | Lick 1 | dois compassos: semicolcheias com pull-offs em `E15/17-12` e `B15-12` passando por `G15`; fecha em `B15` mínima com bend full e vibrato |
| `60` | `heavy-80s-lick-2` | Licks Heavy 80s (modo 16) | Lick 2 | três compassos: descida em semicolcheias com pull-offs até `A14` em colcheia, `G12` mínima com vibrato e `D14` inteira com vibrato |
| `61` | `heavy-80s-lick-3` | Licks Heavy 80s (modo 16) | Lick 3 | dois compassos: descida em `E17/15/14-12` e subida cromática em B/G fechando em `E17` semínima com bend full e vibrato |
| `62` | `heavy-80s-lick-4` | Licks Heavy 80s (modo 16) | Lick 4 | quatro compassos: quatro blocos de bend full em colcheia + tercina de semicolcheias, descida/subida com hammer/pull e `B15` inteira com bend full e vibrato |
| `63` | `heavy-80s-lick-5` | Licks Heavy 80s (modo 16) | Lick 5 | quatro compassos: padrão repetitivo nas casas 10 e 12, pull-offs duplos `17-15-12` e `G15-14-12`; fecha em `D14` inteira com vibrato |
| `64` | `heavy-80s-lick-6` | Licks Heavy 80s (modo 16) | Lick 6 | cinco compassos: pausa de mínima pontuada com anacruse `B17-E15`, descida em semicolcheias, `B10` sustentada com bend full, bend-release de meio tom, tercina final e `A7` inteira com vibrato |
| `65` | `arpejos-em-lick-1` | Licks com Arpejos (Em) (modo 17) | Lick 1 | dois compassos: subida em semicolcheias, quatro tercinas com pull-off `e12-e7` e `A7` ligado para semibreve com vibrato |
| `66` | `arpejos-em-lick-2` | Licks com Arpejos (Em) (modo 17) | Lick 2 | um compasso: três sextinas de semicolcheias (arpejo diminuto em D# e Em) fechando em `B17` semínima com vibrato |
| `67` | `arpejos-em-lick-3` | Licks com Arpejos (Em) (modo 17) | Lick 3 | dois compassos: doze colcheias de tercina descendo com slide `G16-G12`, sextina cromática, semicolcheias e `G9` com vibrato |
| `68` | `arpejos-em-lick-4` | Licks com Arpejos (Em) (modo 17) | Lick 4 | dois compassos: semicolcheias com pull-offs `B10-8` e `B11-8`, tercina cromática `D9-8-7`, semicolcheias até `E6` e `E7` mínima com vibrato |
| `69` | `arpejos-em-lick-5` | Licks com Arpejos (Em) (modo 17) | Lick 5 | quatro compassos: mordente de fusas `B12h13p12`, descida cromática em semicolcheias, arpejo de Em em três oitavas e `E12` inteira com vibrato |

Os IDs legados continuam aceitos pelo parâmetro `lick` de URLs antigas; o valor de `padrao` tem prioridade. No template, cada escala mostra somente o seu grupo: os licks da pentatônica ficam abaixo dos shapes da pentatônica, o lick da menor harmônica abaixo dos shapes da menor harmônica, os três licks de Zakk Wylde em um optgroup exclusivo do modo 14, os dez licks de Blues Hot Licks no modo 15, os seis licks de Heavy 80s no modo 16 e os cinco licks com arpejos em Em no modo 17. As passagens cromáticas do grupo Zakk Wylde estão registradas em `convencoes-licks.json`. Ao selecionar qualquer lick, o dropdown de tônica exibe o tom real do lick e continua desabilitado, pois licks não transpõem.

#### 5. Sintaxe musical e regras permanentes dos licks

* Durações em semicolcheias: `16`, `8`, `4`, `2`, `1` e `0.5` unidades viram `:1`, `:2`, `:4`, `:8`, `:16` e `:32` no AlphaTex; 6 unidades são um quarto pontuado (`:4 { d }`) e 12 unidades são uma mínima pontuada (`:2 { d }`). Cada compasso é validado com soma exata de 16 unidades em 4/4, sem pausas implícitas.
* Efeitos: `{ b (0 4) }` é bend full (dois semitons) e `{ b (0 4 4 0) }` é bend com release (sobe, sustenta e volta); `{ h }` é hammer-on/pull-off — o AlphaTab decide pela casa da nota seguinte na mesma corda —, `{ sl }` é slide e `{ v }` é vibrato. A origem da ligadura é `L` no ASCII; no alphaTex o **destino** é marcado com `{ t }` (a origem é inferida pela nota anterior na mesma corda). O prefixo `-` é proibido porque vira casa negativa. Todas as propriedades da mesma nota vão num único bloco (`{ t h }`, `{ t v }`); blocos seguidos como `{t}{h}` falham com AT205 no AlphaTab 1.8.4. Tercinas usam `:8 { tu 3 }` (colcheias) ou `:16 { tu 3 }` (semicolcheias), locais ou globais; sextinas usam `:16 { tu 6 }`.
* Grupo Zakk Wylde: modo `14`, padrões `46`–`48`, três licks com numeração própria. O espelho `licks-zakk-wylde.json` é separado. A tônica musical do grupo é E; as passagens fora da pentatônica de Am estão documentadas em `convencoes-licks.json`.
* Grupo Blues Hot Licks: modo `15`, padrões `49`–`58`, dez licks com títulos `Lick 1` a `Lick 10`. O espelho `licks-blues-hot-licks.json` é separado. A tônica fixa é `Em/G` e os licks não transpõem.
* Grupo Licks Heavy 80s: modo `16`, padrões `59`–`64`, seis licks com títulos `Lick 1` a `Lick 6`. O espelho `licks-heavy-80s.json` é separado. A tônica fixa é `Em/G` e os licks não transpõem.
* Grupo Licks com Arpejos (Em): modo `17`, padrões `65`–`69`, cinco licks com títulos `Lick 1` a `Lick 5`. O espelho `licks-arpejos-em.json` é separado. A tônica fixa é `Em/G` e os licks não transpõem.
* Título na tablatura ASCII e no `\title` do AlphaTex é sempre `Lick N`, sequencial dentro do grupo (escala, Zakk Wylde, Blues Hot Licks, Heavy 80s ou Arpejos Em); escala e estilo são identificados pelo dropdown.
* Velocidade: nenhuma marcação de BPM/tempo nas tabs ou na referência (`{tempo N}` e `♩ = N` são proibidos). A velocidade é controlada somente pelo player (`#playerTempo`): dropdown de 40 a 200 BPM, padrão 100 BPM, aplicado via `api.playbackSpeed = bpm / 120` (120 BPM é o tempo base do AlphaTab quando o alphaTex não declara `\tempo`).
* Referência textual: só é preenchida quando há dica de estilo ou execução (ex.: `frase bluesy estilo Zakk`, `lick estilo Dime`). Nunca registra proveniência (fonte, arquivo, faixa, compassos, página ou PDF); sem dica, fica vazia e o rótulo some na tela.

#### 6. Validação automatizada

`LicksAuditoriaTest` confere compassos fechando 4/4, notas pertencentes à escala (com as exceções cromáticas documentadas), efeitos (incluindo bend release e ligaduras), durações reais do AlphaTex, bloco único de propriedades por nota e ausência de BPM/proveniência. `LicksJsonTest` garante que os cinco JSONs são espelho fiel do catálogo e do contrato. `EscalatorControllerTest` cobre seleção por `padrao`/`lick`, modo efetivo, rótulo da tônica e referências. O fluxo termina com `mvn -q test`, `git -c core.whitespace=cr-at-eol diff --check`, auditoria musical e revisão de código.
