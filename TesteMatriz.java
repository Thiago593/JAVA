import java.io.IOException;
import java.util.Scanner;

public class TesteMatriz{

    static int contRH, contFinanc, contAlmox = 0;
    static int [][] matriz = new int [3][5];

    public static boolean verifyRep(int RP, int setor){
        boolean isDuplicated = false;
        for(int i = 0; i<matriz.length;i++){
            for(int j = 0;j< matriz[0].length; j++){
            if(RP == matriz[i][j])
                isDuplicated = true;
            }
        }
        return isDuplicated;
    }

    public static boolean verification(int menuChoice, int p1, int p2){
        if(menuChoice < p1 || menuChoice > p2)
            return false;
        else
            return true;
    }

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
    
    public static void Adicionar(){
        Scanner scanner = new Scanner(System.in);
        int setor;
        while(true){
            clear();
            setor = menu();

            if(setor == 3){
                break;
            }

            System.out.println("Insira o RP do partimônio:");
            int RP = scanner.nextInt();

            while(verification(RP, 10000, 99999) == false || verifyRep(RP, setor) == true){
            clear();
            System.out.println("RP inálido!");
            System.out.println("Insira o RP do partimônio:");
            RP = scanner.nextInt(); 
            }

            switch(setor){
                case 0:
                    matriz[setor][contRH] = RP; //mudar para objeto
                    contRH++;
                    break;
                case 1:
                    matriz[setor][contFinanc] = RP;
                    contFinanc++;
                    break;
                case 2:
                    matriz[setor][contAlmox] = RP;
                    contAlmox++;
                    break;
        }
        System.out.println("Item cadastrado com sucesso!");
    }

    }
    Scanner scanner = new Scanner(System.in);
    public static int menu(){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Selecione o setor:");
            System.out.println("(1) RH");
            System.out.println("(2) FINANCEIRO");
            System.out.println("(3) ALMOXARIFADO");
            System.out.println("(4) SAIR");
            int setor = scanner.nextInt();
            if(verification(setor, 1, 4) == false){
                clear();
                System.out.println("Setor inválido!");
                return menu();
            }
            else
                return setor-1;
    }
    public static void main(String[] args) {
        String [] setores = {"RH", "Financeiro", "Almoxarifado"};
        Adicionar();
        clear();
        for(int i = 0; i<3;i++){
            System.out.printf("\n\nSETOR %s \n\n", setores[i]);
            for(int j = 0; j<5;j++){
                if(matriz[i][j] == 0)
                    continue;
                System.out.printf("RP = %d\n", matriz[i][j]); //objeto.RP
            }
        }
    }
}
