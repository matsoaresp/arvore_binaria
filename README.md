# 🌳 Visualizador de Árvore Binária de Busca

Este projeto é uma implementação em Java de uma Árvore Binária de Busca, acompanhada de uma interface gráfica interativa construída com JavaFX. A aplicação permite a visualização em tempo real da estrutura da árvore à medida que os nós são inseridos, além de oferecer diversas funcionalidades para análise da árvore.

Este trabalho foi desenvolvido como parte dos requisitos da disciplina de Estrutura de Dados.

## ✨ Funcionalidades

* **Visualização Gráfica:** Desenho interativo da árvore em tempo real.
* **Inserção e Busca:** Adição de novos nós e busca por nós existentes com destaque visual.
* **Análise de Nós:**
    * Cálculo da **altura** de um nó específico.
    * Cálculo do **nível (profundidade)** de um nó.
    * Cálculo do **grau** de um nó.
* **Análise da Árvore:**
    * Cálculo do **grau máximo** da árvore.
    * Verificação se a árvore é **estritamente binária**.
    * Recuperação e visualização de **subárvores** a partir de um nó.
* **Controle Total:** Funcionalidade para limpar e reiniciar a árvore.

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java (Compilado com JDK 24)
* **Interface Gráfica:** JavaFX
* **IDE:** IntelliJ IDEA

## 🚀 Como Executar o Projeto

1.  **Pré-requisitos:**
    * Ter um JDK 22 ou superior instalado.
    * Ter o SDK do JavaFX (versão 22 ou superior) baixado.

2.  **Configuração no IntelliJ:**
    * Abra o projeto no IntelliJ IDEA.
    * Vá em `File > Project Structure > Libraries` e adicione a pasta `lib` do seu SDK do JavaFX.
    * Vá em `Run > Edit Configurations...`.
    * Crie uma nova configuração do tipo "Application".
    * Selecione `VisualizadorArvoreApp` como a `Main class`.
    * Adicione as seguintes "VM options", **ajustando o caminho para o seu SDK do JavaFX**:
      ```
      --module-path "C:\caminho\para\seu\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml
      ```

3.  **Execução:**
    * Execute a classe `VisualizadorArvoreApp.java` clicando no botão de play (▶️).

## 👨‍💻 Autor

* **Mateus Prado**