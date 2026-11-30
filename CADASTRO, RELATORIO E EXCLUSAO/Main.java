package Sistema_Patrimonio;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    static int [] cont = {0,0,0,0};
    static String [] setores = {"RH", "FINANCEIRO", "ALMOXARIFADO", "ATENDIMENTO"};
    static Patrimonio [][] matriz = new Patrimonio [setores.length][10];

    public static boolean verifyRep(int RP){
        boolean isDuplicated = false;
        for(int i = 0; i<matriz.length;i++){
            for(int j = 0;j< matriz[0].length; j++){
            if(matriz[i][j] != null && RP == matriz[i][j].getRP())
                isDuplicated = true;
            }
        }
        return isDuplicated;
    }

    public static boolean verifyExis(int RP, int setor){
        boolean isExiste = false;
            for(int j = 0;j<=cont[setor]; j++){
                if(matriz[setor][j] != null && RP == matriz[setor][j].getRP())
                    isExiste = true;
                }
        return isExiste;
    }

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
        Scanner scanner = new Scanner(System.in);
        int setor;
        while(true){
            clear();
            setor = menuSetor();

            //saindo da seção de cadastro
            if(setor == (setores.length)){
                break;
            }

            clear();
            System.out.println("Insira o RP do partimônio:");
            int RP = scanner.nextInt();

            while(verification(RP, 10000, 99999) == false || verifyRep(RP) == true){
                clear();
                System.out.println("RP inválido!");
                System.out.println("Insira o RP do partimônio:");
                RP = scanner.nextInt(); 
            }

            scanner.nextLine();
            System.out.println("Digite o nome do Patrimônio:");
            String nome = scanner.next().toUpperCase();

            while(nome.isEmpty()){
                System.out.println("nome inválido!");
                System.out.println("Digite o nome do Patrimônio:");
                scanner.nextLine();
            }


            switch(setor){
                case 0:
                    matriz[setor][cont[setor]] = new Patrimonio(); //mudar para objeto
                    matriz[setor][cont[setor]].setRP(RP);
                    matriz[setor][cont[setor]].setSetor(setores[setor]);
                    matriz[setor][cont[setor]].setNome(nome);
                    cont[setor]++;
                    break;
                case 1:
                    matriz[setor][cont[setor]] = new Patrimonio();
                    matriz[setor][cont[setor]].setRP(RP);
                    matriz[setor][cont[setor]].setSetor(setores[setor]);
                    matriz[setor][cont[setor]].setNome(nome);
                    cont[setor]++;
                    break;
                case 2:
                    matriz[setor][cont[setor]] = new Patrimonio();
                    matriz[setor][cont[setor]].setRP(RP);
                    matriz[setor][cont[setor]].setSetor(setores[setor]);
                    matriz[setor][cont[setor]].setNome(nome);
                    cont[setor]++;
                    break;
                case 3:
                    matriz[setor][cont[setor]] = new Patrimonio();
                    matriz[setor][cont[setor]].setRP(RP);
                    matriz[setor][cont[setor]].setSetor(setores[setor]);
                    matriz[setor][cont[setor]].setNome(nome);
                    cont[setor]++;
                    break;
        }
            scanner.nextLine();
            System.out.println("\nItem cadastrado com sucesso!");
            System.out.print("Pressione Enter para continuar...");
            scanner.nextLine();
        }

    }

    public static int menuSetor(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n======== SELEÇÃO DE SETOR ========\n");
        System.out.println("(1) RH");
        System.out.println("(2) FINANCEIRO");
        System.out.println("(3) ALMOXARIFADO");
        System.out.println("(4) ATENDIMENTO");
        System.out.println("(5) VOLTAR AO MENU");
        System.out.println("\n==================================\n");
        int setor = scanner.nextInt();
            if(verification(setor, 1, (setores.length)+1) == false){
                clear();
                System.out.println("Setor inválido!");
                return menuSetor();
            }
            else
                return setor-1;
    }
    
    //relatorios
    public static void relatorio() {
        clear();
        System.out.println("\n======== RELATÓRIO DE PATRIMÔNIO ========\n");
        for(int i = 0; i<matriz.length;i++){
            System.out.printf("\n\nSETOR %s \n\n", setores[i]);
            for(int j = 0; j<matriz[0].length;j++){
                if(matriz[i][j] == null)
                    continue;
                System.out.printf("RP = %d | NOME: %s\n", matriz[i][j].getRP(), matriz[i][j].getNome());
            }
        }
        System.out.println("\n=========================================\n");
    }

    //exclusao
    public static void exclusao() {
        Scanner scanner = new Scanner(System.in);
        clear();
        int setor = menuSetor();
                    //saindo da seção de cadastro
            if(setor == (setores.length)){

            }
            else{
            if(cont[setor] == 0){
                System.out.println("Não há itens nesse setor");
            }
            else{
                clear();
                System.out.println("\n======== EXCLUSÃO DE PATRIMÔNIO ========\n");
                relatorio();
                System.out.println("Insira o RP do partimônio:");
                int RP = scanner.nextInt();

                while(verification(RP, 10000, 99999) == false ||  verifyExis(RP, setor) == false){
                    clear();
                    System.out.println("RP inválido ou inexistente!");
                    System.out.println("Insira o RP do partimônio:");
                    RP = scanner.nextInt(); 
                }

                int aux = 0;
                while(matriz[setor][aux].getRP() != RP){
                    aux++;
                }
                matriz[setor][aux] = null;
                for(int i = aux+1;i<cont[setor];i++){
                    matriz[setor][i-1] = matriz[setor][i];
                    matriz[setor][i] = null;
                }
                scanner.nextLine();
                System.out.println("\nItem excluído com sucesso!");
            }
        }
    }

    //consulta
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
        System.out.println("\n==============================================================\n");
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
