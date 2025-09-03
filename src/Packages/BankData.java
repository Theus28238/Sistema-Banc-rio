package Packages;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

class User {
    private String name, cpf, password;

    public User(String name, String cpf, String password) {
        this.name = name;
        this.cpf = cpf;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getCPF() {
        return cpf;
    }

    public String getPassword() {
        return password;
    }
}

public class BankData {
    private List<User> users = new ArrayList<>();
    private Scanner readOne = new Scanner(System.in);

    public void Data() {
        System.out.println("Digite 1 para Entrar ou 2 para Criar conta:");

        if (!readOne.hasNextInt()) {
            System.err.println("Erro: Entrada inválida!");
            readOne.next();
            return;
        }

        int option = readOne.nextInt();
        readOne.nextLine(); // limpa o buffer

        if (option == 1) {
            login();
        } else if (option == 2) {
            register();
        } else {
            System.err.println("Erro: Opção inválida!");
        }
    }

    private void login() {
        System.out.println("Digite seu nome de usuário ou CPF:");
        String nameOrCPF = readOne.nextLine();
        System.out.println("Digite sua senha:");
        String password = readOne.nextLine();

        boolean found = users.stream().anyMatch(user ->
            (user.getName().equals(nameOrCPF) || user.getCPF().equals(nameOrCPF)) &&
            user.getPassword().equals(password)
        );

        if (found) {
            System.out.println("Login bem-sucedido!");
        } else {
            System.err.println("Usuário ou senha incorretos!");
        }
    }

    private void register() {
        System.out.println("Digite seu Nome completo:");
        String name = readOne.nextLine();
        System.out.println("Digite seu CPF:");
        String cpf = readOne.nextLine();
        System.out.println("Crie uma senha:");
        String password = readOne.nextLine();

        
        users.add(new User(name, cpf, password));
        System.out.println(name + ", sua conta foi criada com sucesso!");
    }
}
