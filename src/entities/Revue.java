package entities;

public class Revue extends Document {
    private int numero;

    public Revue(String titre, int numero) {
        super(titre);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Revue [numEnreg=" + getNumEnreg() +
               ", titre=" + getTitre() +
               ", numero=" + numero + "]";
    }
}
