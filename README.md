# Gerenciador de Tarefas (Java ToDo — Projeto POO)

Aplicação desktop em Java Swing para gerenciamento de múltiplas listas de tarefas com persistência automática em JSON e suporte dinâmico a temas visuais. Desenvolvido como projeto prático da disciplina de **Programção 2** do curso de Bacharelado em Engenharia de Software da **Universidade de Pernambuco (UPE) – Campus Garanhuns**, a partir da evolução do repositório base `javatodo`.

---

## Funcionalidades

- **Múltiplas Listas de Tarefas:** Criação, seleção e exclusão de listas independentes através de uma barra lateral dedicada (cada lista é armazenada em seu próprio arquivo `.json`).
- **Persistência Automática em JSON:** Qualquer adição, conclusão ou exclusão de tarefa é salva automaticamente em disco sem necessidade de botão "Salvar".
- **Gerenciamento Completo de Tarefas:**
  - Adição rápida por botão ou tecla `Enter` (com bloqueio de entradas vazias).
  - Marcação de conclusão com registro automático da data de finalização (`LocalDate`).
  - Filtro dinâmico para exibir ou ocultar tarefas já concluídas.
  - Exclusão de tarefas selecionadas na tabela.
- **Temas Dinâmicos (FlatLaf):** Alternância em tempo real entre os modos **Claro**, **Escuro** e **Alto Contraste** pela barra de menu superior.

---

## Tecnologias e Bibliotecas Utilizadas

- **Java 11** (`java.time.LocalDate`, `java.nio.file`, `javax.swing`)
- **Apache Maven** (gerenciamento de dependências e build)
- **Google Gson `2.11.0`** (serialização e desserialização JSON com `TypeAdapter` customizado para `LocalDate`)
- **FlatLaf `3.6.1` & `flatlaf-intellij-themes`** (Look and Feel moderno e troca de temas em runtime)

---

## Arquitetura do Projeto

O sistema segue o padrão arquitetural **MVC (Model-View-Controller)** aliado ao padrão **DAO (Data Access Object)**:

```text
src/main/java/br/upe/
├── Main.java                        # Ponto de entrada, configuração do Look & Feel e JFrame principal
├── DAO/
│   └── TarefaDAO.java               # Leitura e escrita de listas de tarefas em arquivos .json (Gson)
├── controller/
│   └── TarefaControlador.java       # Regras de negócio, validações e auto-save via TableModelListener
├── model/
│   ├── Tarefa.java                  # Entidade de domínio representando uma tarefa
│   └── TarefaTableModel.java        # Modelo reativo da JTable com filtragem de concluídas
└── ui/
    ├── MenuTemas.java               # Barra de menu para troca dinâmica de temas (Claro/Escuro/Contraste)
    ├── TelaDeListas.java            # Gerenciador lateral de múltiplas listas (.json)
    └── TelaPrincipal.java           # Painel de exibição, criação, filtro e exclusão de tarefas
