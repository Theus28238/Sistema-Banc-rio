import Packages.BankData;
import Packages.Usuario;

public class Bank {
    public static void main(String[] args) {
        System.out.println("\n|===========================|\n");
        System.out.println("| Bem vindo ao banco Nebulon  |");
        System.out.println("| *************************** |\n");
        System.out.println("Olá, se identifique por favor");
        BankData bankkData = new BankData();
        bankkData.Data();
        Usuario user = new Usuario();
        user.Usu();
        }
}
