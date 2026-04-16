import java.util.Scanner;
public class exerc9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senhaCorreta = "1234";
        String tentativa = "";
        while (!tentativa.equals(senhaCorreta)) {
            System.out.print("Digite a senha: ");
            tentativa = sc.nextLine();
        }
        System.out.println("Acesso permitido");
        sc.close();
    }
}
