# 🪙 Meu Conversor de Moedas - Challenge Java

Olá! Este é um conversor de moedas que fiz em Java.

Ele funciona direto no terminal e se conecta com uma API na internet (a ExchangeRate-API) para pegar as taxas de câmbio em tempo real. Assim, a conversão é sempre certinha!

Este projeto foi um desafio do programa ONE (Oracle Next Education) + Alura.

---

## O que ele faz?

* **Menu Amigável:** Você pode escolher o que quer converter em um menu simples.
* **Conversa com a Internet (API):** Ele usa o `HttpClient` do Java para "ligar" para a API e perguntar: "Ei, quanto está o dólar agora?".
* **Lê JSON:** Quando a API responde (em um formato chamado JSON), este programa usa a biblioteca **Gson** para entender essa resposta e achar o valor da taxa.
* **6 Opções de Conversão:**
    1.  Dólar (USD) -> Real (BRL)
    2.  Real (BRL) -> Dólar (USD)
    3.  Dólar (USD) -> Peso Argentino (ARS)
    4.  Peso Argentino (ARS) -> Dólar (USD)
    5.  Dólar (USD) -> Peso Colombiano (COP)
    6.  Peso Colombiano (COP) -> Dólar (USD)

---

## Como o Código está Organizado?

Para ficar mais profissional (e seguir as boas práticas de POO!), o trabalho foi dividido em "abas" (classes), onde cada uma tem sua própria missão:

* **`Main.java` :**
    * Bem simples! Ele só tem a função de "ligar" o programa, dando a partida no `Conversor`.

* **`Conversor.java` :**
    * É quem cuida de tudo! Ele mostra o menu, usa o `Scanner` para "ouvir" o que você digitou, e organiza a bagunça.
    * É ele quem pede ao "Especialista" (a `ConsultaApi`) para buscar a taxa.

* **`ConsultaApi.java` :**
    * Esse cara só faz uma coisa, mas faz bem: falar com a internet.
    * Todo o código de `HttpClient`, `HttpRequest` e `Gson` mora aqui. Ele busca a taxa e entrega "prontinha" para o Gerente usar.

---

## Peças que Usei (Tecnologias)

* **Java 25**
* **Maven** (para gerenciar as "peças" do projeto, tipo o Gson)
* **Gson** (para "traduzir" a resposta da API)
* **HttpClient** (o "telefone" para ligar para a API)

---

## Como Executar

Aqui está o passo a passo para qualquer pessoa usar seu projeto:

1.  **Clone o projeto:**
    ```bash
    git clone [https://github.com/karinakahara/conversor-moedas-java-.git](https://github.com/karinakahara/conversor-moedas-java-.git)
    ```
2.  **Abra na sua IDE (como o IntelliJ):**
    * Ela vai ler o arquivo `pom.xml` e baixar o Gson sozinha.

3.  **Coloque sua Chave Secreta:**
    * Abra o arquivo `src/main/java/org/example/Conversor.java`.
    * Ache a linha: `private final String apiKey = "SUA_CHAVE_AQUI".trim();`
    * Troque `"SUA_CHAVE_AQUI"` pela sua chave da [ExchangeRate-API](https://www.exchangerate-api.com/).

4.  **Aperte o "Play" (Executar):**
    * Vá até o arquivo `Main.java` e rode o programa (clique direito > `Run 'Main.main()'`).

Pronto! O menu vai aparecer no seu terminal.