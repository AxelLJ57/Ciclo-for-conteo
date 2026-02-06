import java.util.Scanner;
public class Conteo_Numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=0, limite=0;
        System.out.println("Hasta que numero quiere contar");
        limite = sc.nextInt();
        System.out.println("De cuanto en cuanto quiere contar");
        num = sc.nextInt();
        for(int i=0; i<=limite; i+=num ){
            System.out.println(i);
        }
    }
}
