import java.util.Scanner;
public class execUserInput{
    public static void main(String args[]){
    Scanner scanner = new Scanner(System.in);
       

        System.out.println("Digite uma altura:");
        double altura = scanner.nextDouble();

        System.out.println("Digite uma largura:");
        double largura = scanner.nextDouble();

        System.out.println("ÁREA CALCULADA: " + (altura*largura));

        scanner.close();
    }
}