package br.com.system.library;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Biblioteca {

    private static List<Autor> autores = new ArrayList<>();
    private static List<Livro> livros = new ArrayList<>();
    private static List<Emprestimo> emprestimos = new ArrayList<>();
    private static List<Cliente> clientes = new ArrayList<>();



    public static Autor createAuthor(Scanner sc){
        System.out.print("Digite o nome do autor:");
        String name = sc.next();


        System.out.print("Digite a data de nascimento do autor (dd/mm/yyyy):");
        String birthDateStr = sc.next();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate birthDate = LocalDate.parse(birthDateStr, formatter);
        Autor autor = new Autor(name, birthDate);
        autores.add(autor);
        return  autor;
    } ;
    public static void listAuthors(){

        if (!autores.isEmpty()){
            autores.forEach(a -> {
                System.out.println(a);
            });
        }else{
            System.err.println("Náo há autores cadastrados na biblioteca!");
        }


    }
    public static Autor serchAuthor(String name){
        if (!autores.isEmpty()){
            for (Autor autor : autores) {
                if (autor.getName().equalsIgnoreCase(name)) {
                    return autor;
                }
            }
        }

        return null;
    };


    public static Cliente createClient(Scanner sc){
        System.out.print("Digite o nome:");
        String name = sc.next();

        System.out.print("Digite o email:");
        String email = sc.next();

        System.out.print("Digite a data de nascimento (dd/MM/yyyy):");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dateStr = sc.next();
        LocalDate birthDate = LocalDate.parse(dateStr, formatter);

        Cliente client = new Cliente(name, birthDate, email);
        clientes.add(client);
        return client;

    }
    public static void listClients(){

        if (!clientes.isEmpty()){
            clientes.forEach(a -> {
                System.out.println(a);
            });
        }else{
            System.err.println("Náo há clientes cadastrados na biblioteca!");
        }


    }
    public static Cliente serchClient(String name){
        if (!clientes.isEmpty()){
            for (Cliente cliente : clientes) {
                if (cliente.getName().equalsIgnoreCase(name)) {
                    return cliente;
                }
            }
        }

        return null;
    };


    public static Livro createBook(Scanner sc){


        LocalDateTime updateDate = LocalDateTime.now();
        LocalDateTime createDate = LocalDateTime.now();


        System.out.print("Digite o nome do livro:");
        String title = sc.next();

        System.out.print("Digite o nome do Autor:");
        String autorName = sc.next();
        Autor autor = serchAuthor(autorName);

        if (autor == null){

            System.err.println("Autor não encontrado, deseja cadastra-lo?");
            System.err.print(String.format("1- %-20s 2- %s", "Sim", "Não"));

            while(!sc.hasNextInt()){
                System.err.println("Por favor, digite somente números!");
                sc.next();
            }

            int option = sc.nextInt();

            switch (option){
                case 1:
                    autor = Biblioteca.createAuthor(sc);
                    System.out.println("Autor criado com sucesso!");
                    break;
                case 2:
                    System.out.println("Opção cancelada!");
                    return  null;
            }

        }

        Livro book = new Livro(updateDate,createDate, Status.AVAIABLE, autor, title);
        livros.add(book);
        System.out.println("Livro criado com sucesso!");
        return  book;

    } ;
    public static void listBooks(){

        if (!livros.isEmpty()){
            livros.forEach(a -> {
                if(!a.getStatus().equals(Status.BOOKED)){
                    System.out.println(a);
                }

            });
        }else{
            System.err.println("Náo há livros cadastrados na biblioteca!");
        }


    }
    public static Livro searchBook(String name){
        if (!livros.isEmpty()){
            for (Livro livro : livros) {
                if (livro.getName().equalsIgnoreCase(name)) {
                    return livro;
                }
            }
        }

        return null;
    };


    public static Emprestimo createEmprestimo(Scanner sc){
        System.out.println("Digite o nome do livro:");
        String bookName = sc.next();
        Livro book = searchBook(bookName);

        if (book == null){
            System.out.println("Livro não encontrado");
            return  null;
        }

        System.out.println("Digite seu nome:");
        String clientName = sc.next();
        Cliente client = serchClient(clientName);

        if (client == null){
            System.err.println("Cadastro não encontrado! Deseja se cadastrar?");
            System.err.print(String.format("1- %-20s 2- %s", "Sim", "Não"));

            while(!sc.hasNextInt()){
                System.err.println("Por favor, digite somente números!");
                sc.next();
            }

            int option = sc.nextInt();

            switch (option){
                case 1:
                    client = Biblioteca.createClient(sc);
                    System.out.println("Cadastro realizado com sucesso!");
                    break;
                case 2:
                    System.out.println("É necessário possuir um cadastro para fazer um empréstimo!");
                    return  null;
            }


        }

        LocalDate expirationDate = LocalDate.now().plusDays(15);

        Emprestimo emprestimo = new Emprestimo(client, expirationDate, book);
        book.setStatus(Status.BOOKED);
        emprestimos.add(emprestimo);
        return  emprestimo;


        };
    public static void listEmprestimos(){

        if (!emprestimos.isEmpty()){
            emprestimos.forEach(a -> {
                System.out.println(a);
            });
        }else{
            System.err.println("Náo há emprestimo feitos na biblioteca!");
        }


    }

}
