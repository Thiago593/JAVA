package Sistema_Patrimonio;

public class Patrimonio {
    int RP;
    String setor;
    String nome;
    int categoria;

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
}