package labrini.ouiam.EXERCICE1.DesignPatternComposite;

public class GroupeFigures implements Figure {
    private java.util.List<Figure> enfants = new java.util.ArrayList<>();

    public void ajouter(Figure f) {
        enfants.add(f);
    }

    @Override
    public void dessiner() {
        for (Figure f : enfants) {
            f.dessiner();
        }
    }
}
