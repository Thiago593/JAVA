import java.util.Scanner;
public class condition{

public static void main(String args[]){
Scanner scanner = new Scanner(System.in);

System.out.println("Digite sua idade:");
int age = scanner.nextInt();
scanner.nextLine();

System.out.println("Digite seu nome:");
String name = scanner.nextLine();

System.out.println("Nome: "+name);
System.out.println("Idade: "+age);

if(age>100){
    System.out.println("Você é muito velho");
}
else if (age>18) {
    System.out.println("Você é maior de idade");
}
else if(age<18){
    System.out.println("Você é menor de idade");
}
else{
    System.out.println("Idade inválida");
}
    }
}