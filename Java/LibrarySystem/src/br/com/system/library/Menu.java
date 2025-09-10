package br.com.system.library;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    public static void start(){

        showMainMenu();

        while (true){
            selectOption();
        }

    }

    private static void showMainMenu(){
        StringBuilder menu =  new StringBuilder();
        menu.append("========================= System Library =========================").append("\n\n");
        menu.append(String.format("1- %-42s", "Fazer Emprestímo")).append(String.format("2- %-40s", "Listar Emprestimos")).append("\n");
        menu.append(String.format("3- %-42s", "Cadastrar Livro")).append(String.format("4- %-40s", "Listar Livros")).append("\n");
        menu.append(String.format("5- %-42s", "Cadastrar Cliente")).append(String.format("6- %-40s", "Listar Clientes")).append("\n");
        menu.append(String.format("7- %-42s", "Cadastrar Autor")).append(String.format("8- %-40s", "Listar Autores")).append("\n");

        menu.append("0- Sair").append("\n");
        menu.append("==================================================================").append("\n\n");
        System.out.print(menu.toString());
    }

    private static void selectOption(){
            StringBuilder select = new StringBuilder();
            select.append("Selecione uma das opções apresentadas acima: ");
            System.out.println(select.toString());

            Scanner input = new Scanner(System.in);

            if(input.hasNextInt()){
                int option = input.nextInt();

                switch (option){
                    case 1:
                        Biblioteca.createEmprestimo(input);
                        break;
                    case 2:
                        Biblioteca.listEmprestimos();
                        break;
                    case 3:
                        Biblioteca.createBook(input);
                        break;
                    case 4:
                        Biblioteca.listBooks();
                        break;
                    case 5:
                        Biblioteca.createClient(input);
                        break;
                    case 6:
                        Biblioteca.listClients();
                        break;
                    case 7:
                       Biblioteca.createAuthor(input);
                       break;
                    case 8:
                        Biblioteca.listAuthors();
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        System.exit(0);
                        break;
                    default:
                        System.err.println("Opção inválida!");
                        break;
                }

            }else{
                System.err.println("Opção inválida, digite apenas números");
                input.next();
            }

        }
}

