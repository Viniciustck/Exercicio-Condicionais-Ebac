
# Comparador de Números Inteiros (Atividade EBAC)

Este é um projeto simples em Java, desenvolvido como um exercício prático do curso da **EBAC (Escola Britânica de Artes Criativas e Tecnologia)**.

O objetivo deste exercício é praticar o uso de estruturas condicionais (`if`, `else if`, `else`) e a captura de entrada de dados do usuário através da classe `Scanner`.

##  Descrição do Projeto

O programa solicita ao usuário que insira dois números inteiros. Em seguida, ele compara esses dois números para determinar:

1.  Se o primeiro número é maior.
2.  Se o segundo número é maior.
3.  Se os dois números são iguais.

O resultado da comparação é impresso no console.

##  Funcionalidades

* Solicita ao usuário a entrada de dois números inteiros.
* Utiliza a estrutura `if-else if-else` para comparar os valores.
* Exibe no console qual é o maior número.
* Exibe uma mensagem específica ("Os números são iguais\!") caso os valores sejam idênticos.

##  Tecnologias Utilizadas

* **Java**: Linguagem de programação principal.
* **`java.util.Scanner`**: Classe do Java utilizada para ler a entrada de dados do usuário (teclado).

##  Como Executar

Você precisará ter o **JDK (Java Development Kit)** instalado em sua máquina.

1.  Salve o código em um arquivo chamado `ComparadorNumeros.java`.

2.  Abra seu terminal ou prompt de comando.

3.  Navegue até o diretório onde você salvou o arquivo.

4.  Compile o arquivo `.java`:

    ```bash
    javac ComparadorNumeros.java
    ```

5.  Execute o programa compilado:

    ```bash
    java ComparadorNumeros
    ```

6.  Siga as instruções exibidas no console para inserir os números.

### Exemplo de Uso

**Caso 1: Números diferentes**

```
Digite o primeiro número inteiro: 25
Digite o segundo número inteiro: 10
O maior número é: 25.
```

**Caso 2: Números iguais**

```
Digite o primeiro número inteiro: 42
Digite o segundo número inteiro: 42
Os números são iguais!
```