package Sistema_Patrimonio;

public class Eletronico extends Patrimonio {

    String modelo;
    String marca;

    public String getModelo(){
        return modelo;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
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
        System.out.println("Modelo: "+modelo);
        System.out.println("Marca: "+marca);
    }
}
