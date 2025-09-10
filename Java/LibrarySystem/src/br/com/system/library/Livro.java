package br.com.system.library;
import java.time.LocalDateTime;
import java.util.UUID;

public class Livro {

    private UUID id;
    private String name;
    private Autor autor;
    private  Status status;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;


    public Livro(LocalDateTime updateDate, LocalDateTime createDate, Status status, Autor autor, String name) {
        this.updateDate = updateDate;
        this.createDate = createDate;
        this.status = status;
        this.autor = autor;
        this.name = name;
        this.id = UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Autor getAutor() {
        return autor;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }


    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", autor=" + autor +
                ", status=" + status +
                ", createDate=" + createDate +
                ", updateDate=" + updateDate +
                '}';
    }
}
