Markdown
# Campanha de Vendas — Pista e Loja de Posto de Combustíveis

## (a) Lista de Classes, Atributos e Métodos

### Pacote `campanha.model`
* **`Pontuavel` (Interface)**
  * Métodos: `int calcularPontos()`
* **`ItemVenda` (Classe abstrata)**
  * Atributos: `String codigo`, `String descricao`, `double precoUnitario`, `int quantidade`
  * Métodos: `getCodigo()`, `getDescricao()`, `getPrecoUnitario()`, `getQuantidade()`, `getSubtotal()`, `abstract int calcularPontos()`
* **`Lubrificante` (Classe concreta — estende `ItemVenda`)**
  * Atributos: `String viscosidade` (ex.: `5W30`), `boolean sintetico`
  * Métodos: `getViscosidade()`, `isSintetico()`, `@Override int calcularPontos()` *(retorna `quantidade * 2`)*
* **`ItemAcessorio` (Classe concreta — estende `ItemVenda`)**
  * Atributos: `CategoriaItem categoria` (`ADITIVO`, `PALHETA`, `CERA`, `FILTRO`, `AROMATIZANTE`, `OUTROS`)
  * Métodos: `getCategoria()`, `@Override int calcularPontos()` *(retorna `quantidade * 1`)*
* **`CategoriaItem` (Enum)**
  * Valores: `ADITIVO`, `PALHETA`, `CERA`, `FILTRO`, `AROMATIZANTE`, `OUTROS`
* **`Venda` (Classe)**
  * Atributos: `String idVenda`, `LocalDateTime dataHora`, `List<ItemVenda> itens` *(composição: uma venda possui itens)*
  * Métodos: `adicionarItem(ItemVenda item)`, `getItens()`, `getTotalPontos()`, `getValorTotal()`
* **`Funcionario` (Classe)**
  * Atributos: `String matricula`, `String nome`, `List<Venda> vendas`
  * Métodos: `registrarVenda(Venda venda)`, `getTotalPontos()`, `getMatricula()`, `getNome()`
* **`PremiacaoTop3` (Record)**
  * Componentes: `String matricula`, `String nomeFrentista`, `int pontos`, `double premioReais` *(1º: R$ 300,00 | 2º: R$ 200,00 | 3º: R$ 100,00)*

### Pacote `campanha.service`
* **`CampanhaService` (Classe)**
  * Atributos: `Map<String, Funcionario> funcionariosPorMatricula`, `List<Double> tabelaPremios` (`300.0`, `200.0`, `100.0`)
  * Métodos: `cadastrarFuncionario(Funcionario f)`, `registrarVenda(String matricula, Venda venda)`, `calcularRanking()`, `apurarPremiacaoTop3()`

### Pacote `campanha.app`
* **`Main` (Classe)**
  * Métodos: `main(String[] args)` *(menu de cadastro de frentistas, lançamento de vendas e exibição do pódio/premiação)*

---

## (b) Diagrama Mermaid

```mermaid
classDiagram
    class Pontuavel {
        <<interface>>
        +calcularPontos() int
    }

    class ItemVenda {
        <<abstract>>
        #String codigo
        #String descricao
        #double precoUnitario
        #int quantidade
        +getSubtotal() double
        +calcularPontos()* int
    }

    class Lubrificante {
        -String viscosidade
        -boolean sintetico
        +calcularPontos() int
    }

    class ItemAcessorio {
        -CategoriaItem categoria
        +calcularPontos() int
    }

    class CategoriaItem {
        <<enumeration>>
        ADITIVO
        PALHETA
        CERA
        FILTRO
        AROMATIZANTE
        OUTROS
    }

    class Venda {
        -String idVenda
        -List~ItemVenda~ itens
        +adicionarItem(ItemVenda item) void
        +getTotalPontos() int
    }

    class Funcionario {
        -String matricula
        -String nome
        -List~Venda~ vendas
        +registrarVenda(Venda venda) void
        +getTotalPontos() int
    }

    class CampanhaService {
        -Map~String, Funcionario~ funcionariosPorMatricula
        +cadastrarFuncionario(Funcionario f) void
        +registrarVenda(String matricula, Venda venda) void
        +apurarPremiacaoTop3() List~PremiacaoTop3~
    }

    class PremiacaoTop3 {
        <<record>>
        +String matricula
        +String nomeFrentista
        +int pontos
        +double premioReais
    }

    Pontuavel <|.. ItemVenda : implementa
    ItemVenda <|-- Lubrificante : herda
    ItemVenda <|-- ItemAcessorio : herda
    ItemAcessorio --> CategoriaItem
    Venda *-- "1..*" ItemVenda : composição
    Funcionario o-- "0..*" Venda : registra
    CampanhaService --> Funcionario
    CampanhaService ..> PremiacaoTop3 : gera


(c) Javadoc dos Três Métodos Principais


Java
/**
 * Calcula a pontuação total obtida neste item de venda de acordo com a regra
 * da campanha do posto de combustíveis.
 *
 * @return quantidade de pontos gerados pelo item (2 pontos por unidade para
 *         lubrificantes e 1 ponto por unidade para os demais itens elegíveis)
 */
public int calcularPontos();

/**
 * Registra uma venda concluída para o funcionário identificado pela matrícula,
 * somando os pontos dos itens vendidos ao histórico do participante.
 *
 * @param matricula identificador único do funcionário na campanha
 * @param venda     venda contendo os itens comercializados no atendimento
 * @throws IllegalArgumentException se a matrícula não estiver cadastrada ou a venda for nula/vazia
 */
public void registrarVenda(String matricula, Venda venda);

/**
 * Ordena os funcionários participantes por pontuação decrescente e gera a lista
 * de premiação para os três primeiros colocados (R$ 300,00 para o 1º lugar,
 * R$ 200,00 para o 2º lugar e R$ 100,00 para o 3º lugar).
 *
 * @return lista com até três registros {@link PremiacaoTop3} referentes aos vencedores
 */
public List<PremiacaoTop3> apurarPremiacaoTop3();