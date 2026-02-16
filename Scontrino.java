public class Scontrino {
    private Prodotto prodotti[];
    private static final int MAX_PRODOTTI = 10;


    public Scontrino(){
        prodotti = new Prodotto[MAX_PRODOTTI];
    }
// conta quanti prodotti ci sono
    public int getNumeroProdotti(){
        int conta=0;
        for(int i=0 ;i<prodotti.length;i++){
            if(prodotti[i]!=null)
                conta++;
    }
     return conta;

}


    public void aggiungiProdotti(Prodotto x){

        if(x!=null){
            for(int i=0; i<prodotti.length;i++){
                if(prodotti[i]==null){
                    prodotti[i] = new Prodotto(x);
                    return;
                }
            }
        }
    }
        public int  RimuoviProdotti(int posizione){

        if(posizione <0  || posizione > MAX_PRODOTTI)
            return -1;
        if(prodotti[posizione] ==null)
            return -2;
        
        prodotti[posizione] = null;
        return posizione;

    }



    public double getCosto(){
        Double totale = 0.0;
        for(int i = 0; i < prodotti.length ; i++){
            if(prodotti[i]!= null)
            totale += prodotti[i].getCosto();
        }
        return totale;
    }
    public String StampaScontrino(){
        String s = "";
        Double totale = 0.00;

        for(int i=0; i<prodotti.length; i++){
            if(prodotti[i] != null){
                s += prodotti[i] + "\n";
                totale += prodotti[i].getCosto();
            }

        }
        return s+ " Costo Totale : " + totale + " euro ";
    }
    // TOSTRING a differenza di stampaScontrino stampa anche le posizioni nulle
        public String toString(){
        String s = "";
        Double totale = 0.00;

        for(int i=0; i<prodotti.length; i++){
            if(prodotti[i] != null){
                s += prodotti[i] + "\n";
                totale += prodotti[i].getCosto();
            }
            else{
                s += " Posizione vuota \n";

            }

        }
        return s+ " Costo Totale : " + totale + " euro ";
    }


    public static void main(String[] args) {
        // creo 4 prodotti 
        Prodotto x = new Prodotto("Palla", 12.00);
        Prodotto y = new Prodotto("Scarpe", 78.99);
        Prodotto z = new Prodotto("Orologio", 100.02);
        Prodotto s = new Prodotto("Caramella", 1.00);

        // creo il vettore con valori nulli dentro
        Scontrino scontrino = new Scontrino();

        // aggiungo i 4 prodotti 
        scontrino.aggiungiProdotti(x);
        scontrino.aggiungiProdotti(y);
        scontrino.aggiungiProdotti(z);
        scontrino.aggiungiProdotti(s);
        // controllo se riesco a stampare lo scontrino 
        System.out.println(scontrino.StampaScontrino());

        //controllo il tostring che mi stampa le posizioni vuote 
        System.out.println(scontrino);


        // provo il rimuoviProdotti

        scontrino.RimuoviProdotti(0);
        System.out.println(scontrino.StampaScontrino());
        // ok funziona


        // controllo se funziona il conto di prodotti
        System.out.println(" Totale prodotti : " + scontrino.getNumeroProdotti());

    }

}
