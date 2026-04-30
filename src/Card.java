public class Card {
    private final int value; // j'ai utiliser final car chaque carte a une valeur qui ne change pas
    private boolean visible;

    public Card(int value) {
        if (value < 1 || value > 10) {
            throw new IllegalArgumentException("La valeur d'une carte doit être entre 1 et 10.");
        }

        this.value = value;
        this.visible = false; // j'ai mis ici false par defaut dans le constructeur car dans le jeux le jeux commence avec les carte tournés
    }
    // get et set pour visible  et get pour value
    public int getValue() {
        return value;
    }

    public boolean getVisible() {
        return visible;
    }

    public void setVisible(boolean a){
        this.visible = a;
    }

    @Override
    public String toString() {
        if (this.visible==true){
            return ("cette carte est de valeur :"+this.value+" et la carte est visible");
        }
        return ("cette carte est de valeur :"+this.value+" et la carte n'est pas visible");

    }
}