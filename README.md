# Projeto Aula 04 - Verificador de Pontuação

Este repositório contém um exemplo prático de implementação de lógica condicional em Java, desenvolvido para a disciplina de Programação Orientada a Objetos.

## 🎯 Objetivo
O objetivo deste código é capturar uma entrada numérica do usuário e classificar o resultado em três categorias distintas, utilizando a classe `Scanner` para a leitura de dados.

## 🛠️ Funcionamento do Código
O programa segue a seguinte lógica:
* **Sucesso**: Se a pontuação for maior que **700**, exibe "Passou!!!!!!!".
* **Intermediário**: Se a pontuação estiver entre **600 e 700**, exibe "Continue tentando!!!!!".
* **Insucesso**: Para qualquer valor abaixo de **600**, exibe uma mensagem de encorajamento para a próxima tentativa.

## 📂 Estrutura e Conceitos
* **Package**: O código está organizado no pacote `CI.Aula04`.
* **Código-fonte**: O arquivo `.java` contém as instruções escritas pelo desenvolvedor.
* **Compilação**: Para ser executado, o código deve ser compilado (transformado em bytecode) gerando um arquivo `.class`.
* **Execução**: O resultado compilado é processado pela Máquina Virtual Java (JVM).

## 🚀 Como Rodar
1.  Certifique-se de ter o JDK instalado no seu sistema.
2.  Abra o terminal na pasta raiz do projeto.
3.  Compile o arquivo:
    ```bash
    javac src/CI/Aula04/Aula04.java
    ```
4.  Execute o programa:
    ```bash
    java CI.Aula04.Aula04
    ```

---
> **Nota técnica**: No Java padrão, o método `main` deve ser declarado como `public static void main(String[] args)` para que o sistema consiga iniciar a execução corretamente.
