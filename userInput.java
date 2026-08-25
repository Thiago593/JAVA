import java.util.Scanner;
public class userInput{
    public static void main(String args[]){

    Scanner scanner = new Scanner(System.in);

    System.out.print("User Input:");
    //System.out.print("User Input:"); Input na mesma linha

    String userInput = scanner.nextLine();      //nextLine é utilizado para Strings
    //String userInput = scanner.next(); Para a leitura quando encontra um espaço

    System.out.print("Integer User Input: ");
    int intInput = scanner.nextInt();           //nextInt é utilizada para leitura de inteiros

    System.out.print("Double user Input; ");
    double doubleInput = scanner.nextDouble(); //nextDouble é utilizada para leitura de decimais

    System.out.print("Boolean user Input; ");
    boolean boolInput = scanner.nextBoolean(); //nextBoolean é utilizada para leitura de booeleanos

    System.out.println(userInput);
    System.out.println(intInput); 
    System.out.println(doubleInput);
    System.out.println(boolInput);

/* 
A utilização de scanner.nextInt ou double antes de um nextLine pode gerar problemas de 
input, pulando a interação com o usuário na segunda linha.Para isso, basta declarar um 
scanner.nextLine(); sem atribuição uma linha pós a leitura de inteiros ou decimais.

por exemplo:

System.out.println("Digite um número:");
Int num = scanner.nextInt();
scanner.nextLine(); --> Resolve o problema de buffer da memória.

System.out.println("Digite um texto");
String text = scanner.nextLine();
 */
    scanner.close();
    }
}