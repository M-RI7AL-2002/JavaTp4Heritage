package entities;

public class Bibliotheque {
    private Document[] documents;
    private int nbDocuments;  // nombre réel de documents ajoutés

    public Bibliotheque(int capacite) {
        this.documents = new Document[capacite];
        this.nbDocuments = 0;
    }

    public boolean ajouter(Document doc) {
        if (nbDocuments < documents.length) {
            documents[nbDocuments++] = doc;
            return true;
        }
        return false; // échec : pas de place
    }

    public boolean supprimer(Document doc) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].equals(doc)) {
                // décalage des éléments
                for (int j = i; j < nbDocuments - 1; j++) {
                    documents[j] = documents[j + 1];
                }
                documents[--nbDocuments] = null; // nettoyer la dernière case
                return true;
            }
        }
        return false;
    }

    public Document document(int numEnreg) {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i].getNumEnreg() == numEnreg) {
                return documents[i];
            }
        }
        return null;
    }

    public void afficherDocuments() {
        for (int i = 0; i < nbDocuments; i++) {
            System.out.println(documents[i]);
        }
    }

    public void afficherAuteurs() {
        for (int i = 0; i < nbDocuments; i++) {
            if (documents[i] instanceof Livre) {
                Livre l = (Livre) documents[i];
                System.out.println(l.getAuteur());
            }
        }
    }
}