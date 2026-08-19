import java.util.Scanner;

public class Atividade {

    public static void main(String[] args) {
        
        double totalHora, horaExtra, valorHora, salarioBase, salarioExtra, salarioTotal;

        //definir o teclado
        Scanner tec = new Scanner(System.in);

        System.out.println("Digite o total de horas trabalhadas");
        totalHora = tec.nextInt();

        System.out.println("Digite o valor da hora");
        valorHora = tec.nextInt();
        
        if (totalHora > 160) {

            horaExtra = totalHora - 160;
            salarioBase = 160 * valorHora; 
            salarioExtra = horaExtra * valorHora * 1.5; 
            salarioTotal = salarioBase + salarioExtra;

            System.out.println("Valor do salário: R$" + salarioBase);
            System.out.println("Valor da hora extra: R$" + salarioExtra);
            System.out.println("Valor do salário total: R$" + salarioTotal);
            
        }
        else if ( totalHora < 160) {
            
            salarioBase = totalHora * valorHora;
            System.out.println("Valor do salário: R$" + salarioBase);
        }

    
    }
}


