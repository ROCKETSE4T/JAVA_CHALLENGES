package br.com.system.library;

public enum Status {

    BOOKED("Livro emprestado"),
    AVAIABLE("Livro disponível");

    private String description;

    Status(String description) {
        this.description = description;
    }
}
