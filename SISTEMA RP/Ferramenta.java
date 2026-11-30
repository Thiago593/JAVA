package Sistema_Patrimonio;

public class Ferramenta extends Patrimonio {

    String marca;
    String tipo;

    public String getTipo(){
        return tipo;
    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca){
        this.marca = marca;
    }


    @Override 
    public void exibirConsulta(){
        super.exibirConsulta();
        System.out.println("Tipo: "+ tipo);
        System.out.println("Marca: "+marca);
    }
}
