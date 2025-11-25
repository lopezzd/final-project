# Projeto Final — RPG de Texto (POO/Java)

## 1. Objetivo

Desenvolver um **RPG de texto em Java** que integre, de forma coerente, os principais conceitos de Programação Orientada a Objetos (POO): **abstração, encapsulamento, herança, polimorfismo, composição,** sobrescrita, interfaces, comparabilidade, igualdade, **cópia/clone** e **boas práticas de código**.

## 2. Escopo do jogo

O jogo deve permitir que o(a) jogador(a):

- **Enfrente inimigos** em combates baseados em **rolagem de dados**;

- **Use itens** de um **inventário com múltiplas unidades por item**;

- **Navegue** por uma história simples com **decisões** (explorar, escolher caminhos, tentar fugir, abrir porta, etc.).

**Observação**: Evite complexidade gráfica. O foco é **POO e lógica**.

## 3) Requisitos funcionais e de POO (obrigatórios)
   
### 3.1 Hierarquia de Personagens

- **Classe abstrata Personagem** com atributos (privados):

  - String nome

  - int pontosVida (HP)

  - int ataque (poder base)

  - int defesa

  - int nivel

  - Inventario inventario

- **Subclasses concretas**: Guerreiro, Mago, Arqueiro (pelo menos 3). Cada uma pode ter **características específicas** (ex.: bônus de dano, custo de mana, chance crítica, etc.).

- **Classe Inimigo** também **derivada de Personagem**.

### 3.2 Classe Item (com quantidades)

- Atributos:

  - String nome

  - String descricao

  - Efeito efeito (ver enum abaixo)

  - int quantidade (>= 0)

- **equals e hashCode**: considerar **identidade lógica** do item (ex.: por nome e efeito).

- **Comparable<Item>** / **compareTo**: ordenar **por nome** (desempate por efeito, se desejar).

- **Enum Efeito** (sugestão): CURA, BUFF_ATAQUE, BUFF_DEFESA, DANO, OUTRO.

### 3.3 Classe Inventario

Precisa **armazenar múltiplas unidades** do mesmo item.

**Operações mínimas**:

- `void adicionar(Item item)` → se já existir, **incrementa quantidade**;

- `boolean remover(String nome, int quantidade)` → valida quantidade e **decrementa**. remove da coleção se chegar a 0;

- `List<Item> listarOrdenado()` → retorna **cópia ordenada** via compareTo;

O inventário poderá ser **clonado** para simular o saque de inimigos (quando o jogador derrota um inimigo, parte dos itens dele pode ser copiada para o inventário do jogador).

### 3.4 Construtores

- **Todas as classes concretas de personagem** devem ter **construtor padrão** e **construtor de cópia**.

  - **Uso didático**: permitir um **save point** (cópia do estado atual) sem compartilhar referências (evitar aliasing).

### 3.5 Sistema de combate (rolagem de dados)

- Método sugerido em Personagem (ou Jogo): void batalhar(Inimigo inimigo).

- **Turnos**: em cada turno, ambos **rolam um dado** (ex.: 1–6).

- **Cálculo** (exemplo Base):

  - **Ataque Efetivo** = ataque + rolagem

  - Se **Ataque Efetivo** > **defesa** do oponente → **causa dano** (ex.: Ataque Efetivo - defesa).

- **Encerramento**: combate termina quando pontosVida <= 0 de um dos lados.

- **Fuga**: ação opcional com **chance** baseada em rolagem.

- **Polimorfismo**: subclasses podem **sobrescrever** parte da lógica (ex.: Mago usa mana/feitiço, Guerreiro tem crítica, Arqueiro bônus à distância).

**Dica**: centralize a rolagem em uma utilitária Dado (ex.: static int rolar(int faces)) para facilitar testes.

### 3.6 História e navegação

- Classe Jogo com **loop principal** (menu de ações):

  - **Explorar** (chance de encontrar inimigo, armadilha, item);

  - **Usar item** (abre inventário, escolhe item, decrementa quantidade);

  - **Fugir** (chance de sucesso por dado);

  - **Tomar decisões** (ex.: escolher caminho, abrir porta, pegar bolsa).

## 4) Contratos e boas práticas de POO
   
- **Encapsulamento**: atributos privados + getters/setters com **validações**.

- **equals/hashCode** em Item: cumprir **contrato** (se dois itens são iguais, hashCode deve ser igual). Documente o critério.

- **Comparable/compareTo**: ordenação consistente com equals ou documente diferenças.

- **Cópia profunda**: construtores de cópia devem **duplicar coleções e objetos mutáveis**.

- **Exceções**: valide estados (ex.: quantidade negativa, inventário vazio) e **lance exceções** claras (IllegalArgumentException, etc.).

- **Polimorfismo**: use **tipos de referência** da superclasse `(Personagem p = new Guerreiro(...))` e **métodos virtuais**.

- **Interfaces** (opcional/indicada): Atacavel, Usavel, ou estratégia de dano (EstrategiaDano).

- **Imutabilidade** onde fizer sentido (ex.: Item sem alterar nome/efeito após criação).



## 5) Entradas/Saídas e Testabilidade

- **Entrada**: BufferedReader no console com **validação** (rejeitar opções inválidas; repetir pergunta).

- **Saída**: mensagens claras em **português**, mostrando rolagens, dano causado, HP restante, itens usados, etc.

- **Determinismo para testes**: opcionalmente, permitir seed para o gerador aleatório (facilita correção/demonstração).



