package br.com.alura.screenmatch.desafio01;

import java.util.ArrayList;

public class PessoaPrincipal {

    public static void main(String[] args) {

        ArrayList<Pessoa> listaDePessoas = new ArrayList<>();
        var pessoa1 = new Pessoa("Carlos", 42);
        var pessoa2 = new Pessoa("Miguel", 16);
        var pessoa3 = new Pessoa("Matheus", 11);

        listaDePessoas.add(pessoa1);
        listaDePessoas.add(pessoa2);
        listaDePessoas.add(pessoa3);
        System.out.println("Tamanho da lista: " + listaDePessoas.size());
        System.out.println("Primeira pessoa: " + listaDePessoas.get(0));
        System.out.println("Lista de Pessoas: ");
        for (Pessoa pessoa : listaDePessoas) {
            System.out.println(pessoa);
        }
    }
}
