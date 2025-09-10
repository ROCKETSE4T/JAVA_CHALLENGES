package br.com.system.library;

import java.time.LocalDate;
import java.util.UUID;

public class Cliente {
    private final UUID id;
    private String name;
    private String email;
    private LocalDate birthDate;

    public Cliente( String name, LocalDate birthDate, String email) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.birthDate = birthDate;
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}
