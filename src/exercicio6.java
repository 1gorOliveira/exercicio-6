import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int [][] matriz = new int[3][3];


        System.out.println("Olá, seja bem-vindo(a). Vamos completar uma matriz 3x3");
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.println("\nDigite uma valor para a casa ["+i+"] ["+j+"] da matriz");
                matriz[i][j] = scanner.nextInt();
            }
        }



        exibeMatriz(matriz);


        scanner.close();

    }

    public static void exibeMatriz(int[][] matriz){
        System.out.println("\nAqui está a matriz 3x3 com os valores completos");
        for(int i = 0; i < 3; i++){
            System.out.println();
            for(int j = 0; j < 3; j++){
                System.out.print("["+matriz[i][j]+"]");
            }
        }


    }

}
