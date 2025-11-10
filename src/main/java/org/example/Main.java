package org.example;

// Esta é a classe principal.
// A única responsabilidade dela é criar o Conversor e iniciá-lo.
public class Main {
    public static void main(String[] args) {

        // 1. Cria uma nova "instância" do nosso Gerente
        Conversor meuConversor = new Conversor();

        // 2. Manda o Gerente começar a trabalhar
        meuConversor.iniciar();
    }
}