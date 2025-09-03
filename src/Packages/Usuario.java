package Packages;
import java.util.Scanner;

public class Usuario {
    private double balance = 0, withdraw;
    private int option2;
    Scanner readOne = new Scanner(System.in);  

    public void Usu() {
        do {
            System.out.println("\nO que você deseja fazer?");
            System.out.println("1 - Ver Saldo");
            System.out.println("2 - Sacar");
            System.out.println("3 - Realizar um PIX");
            System.out.println("4 - Fazer depósito");
            System.out.println("5 - Sair");
            
            
            if (!readOne.hasNextInt()) {
                System.err.println("Erro: Digite um número válido!");
                readOne.nextLine();  
                continue;
            }

            option2 = readOne.nextInt();
            readOne.nextLine();  

            switch (option2) {
                case 1:
                    System.out.println("Seu saldo é de R$ " + balance);
                    break;

                case 2:
                    System.out.println("Digite o valor que deseja sacar: ");
                    
                    if (!readOne.hasNextDouble()) {
                        System.err.println("Erro: Digite um valor válido!");
                        readOne.next();
                        continue;
                    }

                    withdraw = readOne.nextDouble();
                    readOne.nextLine(); // Limpa o buffer

                    if (withdraw > balance) {
                        System.out.println("Você não tem saldo suficiente para sacar.");
                    } else {
                        System.out.println("Confirma o saque de R$ " + withdraw + "? (1 - Sim / 2 - Não)");
                        if (readOne.hasNextInt()) {
                            int confirm = readOne.nextInt();
                            readOne.nextLine();
                            if (confirm == 1) {
                                balance -= withdraw;
                                System.out.println("Saque realizado com sucesso!");
                            } else {
                                System.err.println("Saque cancelado!");
                            }
                        } else {
                            System.err.println("Erro: Entrada inválida!");
                            readOne.next();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Digite o valor que deseja transferir: ");
                    
                    if (!readOne.hasNextDouble()) {
                        readOne.next();
                        continue;
                    }

                    double transfer = readOne.nextDouble();
                    readOne.nextLine();

                    System.out.println("Digite a chave PIX do destinatário: ");
                    String pixKey = readOne.nextLine();
                    
                    System.out.println("Confirma a transferência de R$ " + transfer + " para " + pixKey + "? (1 - Sim / 2 - Não)");
                    
                    if (readOne.hasNextInt()) {
                        int confirm2 = readOne.nextInt();
                        readOne.nextLine();
                        if (confirm2 == 1) {
                            balance -= transfer;
                            System.out.println("Transferência realizada com sucesso!");
                        } if (confirm2 != 1) {
                            System.err.println("Transferência cancelada!");
                        } if (transfer < balance){
                            System.err.println("ERRO: Você não tem saldo suficiente!");
                        }

                    } else {
                        System.err.println("Erro: Tipo de Entrada inválida!");
                        
                    }
                    break;

                case 4:
                    System.out.println("Digite o valor que deseja depositar: ");
                    
                    if (!readOne.hasNextDouble()) {
                        System.err.println("Erro: Digite um valor válido!");
                        readOne.next();
                        continue;
                    }

                    double deposit = readOne.nextDouble();
                    readOne.nextLine(); 

                    if (deposit <= 0) {
                        System.err.println("Erro: O valor do depósito deve ser maior que zero!");
                    } else {
                        balance += deposit;
                        System.out.println("Depósito realizado com sucesso! Novo saldo: R$ " + balance);
                    }
                    break;

                case 5:
                    System.out.println("Obrigado por usar o banco Nebulan! Até logo!");
                    break;

                default:
                    System.err.println("Erro: Opção inválida! Escolha um número entre 1 e 5.");
                    break;
            }

        } while (option2 != 5);
    }

    public static void main(String[] args) {
        Usuario usuario = new Usuario();
        usuario.Usu();
        usuario.readOne.close(); 
    }
}
