package Sistema_Patrimonio;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    static int contRH, contFinanc, contAlmox,contAtend = 0;
    static String [] setores = {"RH", "Financeiro", "Almoxarifado", "Atendimento"};
    static Patrimonio [][] matriz = new Patrimonio [setores.length][10];

    public static boolean verifyRep(int RP, int setor){
        boolean isDuplicated = false;
        for(int i = 0; i<matriz.length;i++){
            for(int j = 0;j< matriz[0].length; j++){
            if(matriz[i][j] != null && RP == matriz[i][j].getRP())
                isDuplicated = true;
            }
        }
        return isDuplicated;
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
            menuCadastro();
            setor = scanner.nextInt();

            if(setor == (setores.length)+1){
                break;
            }

            if(verification(setor, 1, setores.length) == false){
                scanner.nextLine();
                System.out.println("Setor inválido!");
                System.out.print("Pressione Enter para continuar...");
                scanner.nextLine();
                cadastrar();
            }

            else
                setor = setor-1;

            //saindo da seção de cadastro
            clear();
            System.out.println("Insira o RP do partimônio:");
            int RP = scanner.nextInt();

            while(verification(RP, 10000, 99999) == false || verifyRep(RP, setor) == true){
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
                    matriz[setor][contRH] = new Patrimonio(); //mudar para objeto
                    matriz[setor][contRH].setRP(RP);
                    matriz[setor][contRH].setSetor("RH");
                    matriz[setor][contRH].setNome(nome);
                    contRH++;
                    break;
                case 1:
                    matriz[setor][contFinanc] = new Patrimonio();
                    matriz[setor][contFinanc].setRP(RP);
                    matriz[setor][contFinanc].setSetor("Financeiro");
                    matriz[setor][contFinanc].setNome(nome);
                    contFinanc++;
                    break;
                case 2:
                    matriz[setor][contAlmox] = new Patrimonio();
                    matriz[setor][contAlmox].setRP(RP);
                    matriz[setor][contAlmox].setSetor("Almoxarifado");
                    matriz[setor][contAlmox].setNome(nome);
                    contAlmox++;
                    break;
                case 4:
                    matriz[setor][contAtend] = new Patrimonio();
                    matriz[setor][contAtend].setRP(RP);
                    matriz[setor][contAtend].setSetor("Atendimento");
                    matriz[setor][contAtend].setNome(nome);
                    contAlmox++;
                    break;
        }
            scanner.nextLine();
            System.out.println("\nItem cadastrado com sucesso!");
            System.out.print("Pressione Enter para continuar...");
            scanner.nextLine();
        }

    }

    public static void menuCadastro(){
        System.out.println("\n======== SELEÇÃO DE SETOR ========\n");
        System.out.println("(1) RH");
        System.out.println("(2) FINANCEIRO");
        System.out.println("(3) ALMOXARIFADO");
        System.out.println("(4) ATENDIMENTO");
        System.out.println("(5) VOLTAR AO MENU");
        System.out.println("\n==================================\n");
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
                System.out.printf("RP = %d | NOME: %s\n", matriz[i][j].getRP(), matriz[i][j].getNome()); //objeto.RP
            }
        }
        System.out.println("\n=========================================\n");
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
