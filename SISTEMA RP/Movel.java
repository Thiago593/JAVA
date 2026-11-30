package Sistema_Patrimonio;

public class Movel extends Patrimonio {

    String material;
    String cor;

    public String getMaterial(){
        return material;
    }

    public void setMaterial(String material){
        this.material = material;
    }

    public String getCor(){
        return cor;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    @Override 
    public void exibirConsulta(){
        super.exibirConsulta();
        System.out.println("Material: " + material);
        System.out.println("Cor: " +cor);
    }
}
