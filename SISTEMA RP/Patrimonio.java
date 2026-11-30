package Sistema_Patrimonio;

public class Patrimonio {

    int RP;
    String setor;
    String nome;

    public int getRP(){
        return RP;
    }
    public void setRP(int RP){
        this.RP = RP;
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    public String getSetor(){
        return setor;
    }
    public void setSetor(String setor){
        this.setor = setor;
    }

    public void exibirConsulta(){
        System.out.println("RP: "   + RP);
        System.out.println("Nome: " + nome);
        System.out.println("Setor: "+ setor);
    }
}