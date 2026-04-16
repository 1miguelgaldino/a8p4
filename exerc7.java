import java.util.Scanner;
public class exerc7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();
        StringBuilder invertida = new StringBuilder(palavra).reverse();
        System.out.println("Invertida: " + invertida);
        sc.close();
    }
}
