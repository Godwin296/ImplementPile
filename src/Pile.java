public class Pile {
    private int sommet;
    private String[] tab;

    public Pile(int capacite) {
        tab = new String[capacite];
        sommet = -1;
    }

    public boolean estVide() {
        return sommet == -1;
    }

    public boolean estPleine() {
        return sommet == tab.length - 1;
    }

    public int getTaille() {
        return sommet + 1;
    }

    public int getCapacite() {
        return tab.length;
    }

    public boolean empiler(String x) {
        if (estPleine()) {
            return false;
        }
        sommet = sommet + 1;
        tab[sommet] = x;
        return true;
    }

    public String depiler() {
        if (estVide()) {
            return null;
        }
        String element = tab[sommet];
        tab[sommet] = null;
        sommet = sommet - 1;
        return element;
    }

    public int depiler(int n) {
        int nbDepiles = 0;
        while (nbDepiles < n && !estVide()) {
            depiler();
            nbDepiles = nbDepiles + 1;
        }
        return nbDepiles;
    }

    public String getElement(int i) {
        return tab[i];
    }

    
}