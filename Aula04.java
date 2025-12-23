package CI.Aula04;

import java.util.Scanner;

public class Aula04 {
    static void main() {
        int pontuacao;
        Scanner scanner = new Scanner(System.in);

        pontuacao = scanner.nextInt();

        if(pontuacao > 700){
            System.out.println("Passou!!!!!!!");
        } else if (pontuacao >= 600 && pontuacao <= 700){
            System.out.println("Continue tentando!!!!!");
        } else{
            System.out.println("Sinto muito, mas muita boa sorte na próxima!!!");
        }
    }
}
