package Sistema_Patrimonio;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    //Limpeza
    public static void clear() {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            ProcessBuilder pb;

            if (os.contains("win")) {
                pb = new ProcessBuilder("cmd", "/c", "cls");
            } else {
                pb = new ProcessBuilder("clear");
            }

            pb.inheritIO().start().waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    //Verificação
    public static boolean verification(int menuChoice, int p1, int p2){
        if(menuChoice < p1 || menuChoice > p2)
            return false;
        else
            return true;
    }
    
    //cadastrar
    public static void cadastrar() {
        System.out.println("cadastrar");
    }
    
    //relatorios
    public static void relatorio() {
        System.out.println("relatorio");
    }

    //exclusao
    public static void exclusao() {
        System.out.println("exclusao");
    }

    //movimentacao
    public static void consulta() {
        System.out.println("consulta");
    }

    //Menu Principal
    public static void menuPrincipal(){
        Scanner scanner = new Scanner(System.in);

        while(true){

            clear();
            exibirMenu();

            int menuChoice = scanner.nextInt();

            if(verification(menuChoice, 1, 4) == false){
                scanner.nextLine();
                System.out.println("Opção inválida!");
                System.out.println("Pressione Enter para continuar...");
                scanner.nextLine();
                clear();
                menuPrincipal();
            }

            else{
                menuSelecao(menuChoice);
                scanner.nextLine();
                System.out.println("Pressione Enter para continuar...");
                scanner.nextLine();
            }
        }
    }
    
    //Exibir Menu
    public static void exibirMenu(){
        System.out.println("\n======== SISTEMA DE CADASTRO E CONTROLE DE PATRIMÔNIO ========\n");
        System.out.println("Cadastro de Patrimônio ------ (1)");
        System.out.println("Consulta detalhada ---------- (2)");
        System.out.println("Relatório de Patrimônio ----- (3)");
        System.out.println("Exclusão de Patrimônio ------ (4)");
    }
    
    //Seleção
    public static void menuSelecao(int menuChoice){
        switch(menuChoice) {
            case 1:
                cadastrar();
            break;

            case 2:
                consulta();
            break;

            case 3:
                relatorio();
            break;

            case 4:
                exclusao();
            break;
        }
    }
     
    public static void main(String[] args) {
        menuPrincipal();
    }
}
