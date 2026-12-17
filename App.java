import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite o nome da pessoa: ");
        String nome = sc.nextLine();
        System.out.println("digite o cpf da pessoa: ");
        String CPF = sc.nextLine();
        pessoa novaPessoa = new pessoa(nome, CPF);
        novaPessoa.ExibirMensagem();
        System.out.println("digite o seu apelido: ");
        String apelido = sc.nextLine();
        novaPessoa.ExibirNomeApelido(apelido);
        novaPessoa.ExibirNomeApelido(apelido);
        System.out.println(novaPessoa.ValidarCPF(CPF));
        sc.close();


    }
}
