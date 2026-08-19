import java.util.Scanner;

public class Uni2Exe14 {

    public static void main(String[] args) {
        
        int qtd, notas100, notas50, notas20, notas10, notas5, notas2, notas1;

        //definir o teclado
        Scanner tec = new Scanner(System.in);

        //ler a duração
        System.out.println("Digite o valor");
        qtd = tec.nextInt();

        notas100 = qtd / 100;
        notas50 = qtd % 100 / 50;
        notas20 = qtd % 100 % 50 /20;
        notas10 = qtd % 100 % 50 % 20 / 10;
        notas5 = qtd % 100 % 50 % 20 % 10 / 5;
        notas2 = qtd % 100 % 50 % 20 % 10 % 5 / 2;
        notas1 = qtd % 100 % 50 % 20 %10 % 5 % 2 /1;

       System.out.println("Notas de 100: " + notas100);
       System.out.println("Notas de 50: " + notas50);
       System.out.println("Notas de 20: " + notas20);
       System.out.println("Notas de 10: " + notas10);
       System.out.println("Notas de 5: " + notas5);
       System.out.println("Notas de 2: " + notas2);
       System.out.println("Notas de 1: " + notas1);

        

    }
    
}
