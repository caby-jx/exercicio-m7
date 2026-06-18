import java.util.Scanner;

public class ifelse {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int n1 = scan.nextInt();
        System.out.println("Digite outro numero: ");
        int n2 = scan.nextInt();

        if (n1 > n2){
            System.out.println("o maior numero é: " + n1);
        } else if (n1 < n2){
            System.out.println("o maior numero é: " + n2);
        } else{
            System.out.println("os numeros sao iguais");
        }

    }
}
