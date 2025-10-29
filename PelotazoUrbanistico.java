package OPTATIVA.UD2;

import java.util.Scanner;

public class PelotazoUrbanistico {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        //casos
        int casos = sc.nextInt();

        for(int i = 0; i < casos; i++){
            //ancho
            int w = sc.nextInt();
            //largo
            int h = sc.nextInt();
            //valor del mcd de w y h, es lado
            int lado = gcd(w,h);
            //numero de parcelas
            int numParcelas = (w / lado) * (h / lado);

            System.out.println("El mínimo nº de parcelas en las que puede dividirse el terreno es: " + numParcelas);
        }
    }

    public static int gcd(int a, int b) {
        return (b == 0) ? a : gcd(b, a % b);
    }
}
