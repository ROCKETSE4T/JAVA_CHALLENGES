package br.com.system.library;

import java.time.LocalDate;
import java.util.UUID;

public class Emprestimo {
    private UUID id;
    private Cliente cliente;
    private LocalDate expirationDate;
    private Livro livro;

    public Emprestimo(Cliente cliente, LocalDate expirationDate, Livro livro) {
        this.id = UUID.randomUUID();
        this.cliente = cliente;
        this.expirationDate = expirationDate;
        this.livro = livro;
    }

    public UUID getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    @Override
    public String toString() {
        return "Emprestimo{" +
                "id=" + id +
                ", cliente=" + cliente +
                ", expirationDate=" + expirationDate +
                ", livro=" + livro +
                '}';
    }
}
