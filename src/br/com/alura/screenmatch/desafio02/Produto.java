package br.com.alura.screenmatch.desafio02;

import java.util.ArrayList;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto() {}

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + ", Preço: " + preco + ", Quantidade: " + quantidade;
    }

    public static void main(String[] args) {
        ArrayList<Produto> listaDeProdutos = new ArrayList<>();

        Produto prod1 = new Produto("Produto 1", 100, 10);
        Produto prod2 = new Produto("Produto 2", 200, 20);

        listaDeProdutos.add(prod1);
        listaDeProdutos.add(prod2);

        System.out.println("Tamanho da lista: " + listaDeProdutos.size());
        System.out.println("Primeiro produto: " + listaDeProdutos.get(0).getNome());

        for (Produto produto : listaDeProdutos) {
            System.out.println(produto);
        }

        Produto produtoNovo = new Produto("Novo Produto", 300, 30);
        System.out.println(produtoNovo);

        ProdutoPerecivel prodPerecivel = new ProdutoPerecivel("Produto 7", 700, 70, "2026");
        System.out.println(prodPerecivel);
    }
}
