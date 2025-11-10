package org.example;

import java.io.IOException;
import java.util.Scanner;

// Esta classe é responsável APENAS pela lógica do menu e da interação
public class Conversor {

    // A chave da API fica aqui, bem guardada
    private final String apiKey = "f061505f0ed23bb1115b1477".trim();

    // O conversor precisa "usar" o especialista, então ele cria um
    private final ConsultaApi consulta = new ConsultaApi();

    // Este é o método que vai rodar o menu
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);

        // Loop infinito para manter o programa rodando
        while (true) {
            // Exibindo o menu com as moedas do desafio
            System.out.println("\n*************************************************");
            System.out.println("Bem-vindo ao Conversor de Moedas!");
            System.out.println("Escolha uma opção de conversão:");
            System.out.println("1) Dólar Americano (USD) -> Real Brasileiro (BRL)");
            System.out.println("2) Real Brasileiro (BRL) -> Dólar Americano (USD)");
            System.out.println("3) Dólar Americano (USD) -> Peso Argentino (ARS)");
            System.out.println("4) Peso Argentino (ARS) -> Dólar Americano (USD)");
            System.out.println("5) Dólar Americano (USD) -> Peso Colombiano (COP)");
            System.out.println("6) Peso Colombiano (COP) -> Dólar Americano (USD)");
            System.out.println("7) Sair");
            System.out.println("*************************************************");
            System.out.print("Digite sua opção: ");

            try {
                String escolha = scanner.nextLine();

                if (escolha.equals("7")) {
                    System.out.println("Obrigado por usar o conversor. Até logo!");
                    break;
                }

                String baseCode;
                String targetCode;

                switch (escolha) {
                    case "1": baseCode = "USD"; targetCode = "BRL"; break;
                    case "2": baseCode = "BRL"; targetCode = "USD"; break;
                    case "3": baseCode = "USD"; targetCode = "ARS"; break;
                    case "4": baseCode = "ARS"; targetCode = "USD"; break;
                    case "5": baseCode = "USD"; targetCode = "COP"; break;
                    case "6": baseCode = "COP"; targetCode = "USD"; break;
                    default:
                        System.out.println("Opção inválida! Por favor, escolha um número de 1 a 7.");
                        continue;
                }

                System.out.print("Digite o valor que deseja converter: ");
                double valorParaConverter = Double.parseDouble(scanner.nextLine());

                // *A MÁGICA ACONTECE AQUI*
                // O Gerente (Conversor) pede ao Especialista (ConsultaApi)
                double taxa = consulta.buscarTaxaDeConversao(apiKey, baseCode, targetCode);

                double resultado = valorParaConverter * taxa;

                System.out.printf(
                        "%.2f (%s) equivalem a %.2f (%s)\n",
                        valorParaConverter, baseCode,
                        resultado, targetCode
                );

            } catch (NumberFormatException e) {
                System.out.println("Erro: Valor inválido. Digite apenas números.");
            } catch (IOException | InterruptedException e) {
                System.out.println("Erro ao conectar com a API de câmbio.");
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }
        }
        scanner.close();
    }
}