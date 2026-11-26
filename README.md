# <div align="center">Gerenciador de Tarefas</div>

<div align="center">

Aplicação desktop desenvolvida em Java Swing para gerenciamento de múltiplas listas de tarefas, com persistência automática em JSON e personalização de temas visuais.

</div>

---

## Sobre o Projeto

O **Gerenciador de Tarefas** é uma aplicação desktop desenvolvida em Java Swing que permite organizar tarefas em diferentes listas, acompanhar atividades concluídas e personalizar a interface de acordo com a preferência do usuário.

O projeto foi desenvolvido como atividade prática da disciplina de **Programação 2**, do curso de Bacharelado em Engenharia de Software da **Universidade de Pernambuco (UPE) — Campus Garanhuns**, a partir da evolução do repositório base [`javatodo`](https://github.com/emanoelbarreiros/javatodo).

Durante o desenvolvimento, foram aplicados conceitos de programação orientada a objetos, organização em camadas, persistência de dados e desenvolvimento de interfaces gráficas.

## Funcionalidades

### Gerenciamento de listas
- Criação de múltiplas listas de tarefas independentes.
- Navegação e seleção de listas por meio de uma barra lateral.
- Exclusão de listas.
- Armazenamento individual de cada lista em arquivos JSON.

### Gerenciamento de tarefas
- Adição de tarefas por botão ou pela tecla `Enter`.
- Validação para impedir a inclusão de tarefas vazias.
- Marcação de tarefas como concluídas.
- Registro automático da data de conclusão utilizando `LocalDate`.
- Filtro para exibir ou ocultar tarefas finalizadas.
- Exclusão de tarefas selecionadas.

### Persistência de dados
- Salvamento automático das alterações.
- Armazenamento local em arquivos JSON.
- Recuperação das listas e tarefas ao iniciar a aplicação.

### Personalização visual
- Alternância dinâmica entre os temas Claro e Escuro.
- Tema de Alto Contraste.
- Atualização da aparência da interface sem reiniciar a aplicação.

## Tecnologias e Bibliotecas

| Tecnologia | Aplicação |
|---|---|
| **Java 11** | Linguagem principal |
| **Java Swing** | Desenvolvimento da interface gráfica |
| **Apache Maven** | Gerenciamento de dependências e build |
| **Google Gson 2.11.0** | Serialização e desserialização de dados JSON |
| **FlatLaf 3.6.1** | Personalização da interface gráfica |
| **flatlaf-intellij-themes** | Disponibilização de temas visuais |

## Arquitetura e Organização

O projeto utiliza conceitos do padrão arquitetural **MVC (Model-View-Controller)**, em conjunto com o padrão **DAO (Data Access Object)** para separar as responsabilidades de acesso aos dados.

Essa organização busca facilitar a manutenção, a leitura e a evolução do código.

### Estrutura de diretórios

```text
src/main/java/br/upe/
├── Main.java
├── DAO/
│   └── TarefaDAO.java
├── controller/
│   └── TarefaControlador.java
├── model/
│   ├── Tarefa.java
│   └── TarefaTableModel.java
└── ui/
    ├── MenuTemas.java
    ├── TelaDeListas.java
    └── TelaPrincipal.java
```

### Responsabilidades das principais classes

- **Main:** inicialização da aplicação e configuração da janela principal.
- **TarefaDAO:** leitura e gravação dos dados das listas em arquivos JSON.
- **TarefaControlador:** gerenciamento das regras de negócio, validações e persistência automática.
- **Tarefa:** representação de uma tarefa e seus atributos.
- **TarefaTableModel:** gerenciamento dos dados apresentados na tabela de tarefas.
- **MenuTemas:** gerenciamento da alternância entre os temas visuais.
- **TelaDeListas:** interface para gerenciamento das listas.
- **TelaPrincipal:** interface principal para gerenciamento das tarefas.




## Aprendizados

O desenvolvimento deste projeto proporcionou a aplicação prática de conceitos importantes da programação orientada a objetos, incluindo:

- Organização de código e separação de responsabilidades.
- Implementação de interfaces gráficas com Java Swing.
- Manipulação de coleções e modelos de tabelas.
- Persistência de dados utilizando arquivos JSON.
- Integração de bibliotecas externas com Maven.
- Aplicação de padrões de projeto e arquitetura de software.

---

<div align="center">

**Desenvolvido como projeto acadêmico na Universidade de Pernambuco (UPE).**

</div>
