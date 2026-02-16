public class Prodotto {
    private String nome;
    private double costo;

    Prodotto(String nome, double costo){
        this.nome = nome;
        this.costo = costo;
    }


    Prodotto(Prodotto x){
        if(x != null){
        this.nome = x.nome;
        this.costo = x.costo;
        }
        else{
        this.nome = "Errore";
        this.costo = 0;
        }
    }


    Prodotto(){
        this.nome = "Default";
        this.costo = 0;
    }

    public String getNome() {
        return nome;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String toString(){
        return " Nome Prodotto: " + nome + " Costo prodotto: " + costo +" euro \n";
    }
}