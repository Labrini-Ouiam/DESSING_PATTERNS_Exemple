package labrini.ouiam.EXERCICE1.DesignPatternDecorator;

public class ComposantConcret implements Composant {
    @Override
    public void traitement() {
        System.out.println("Traitement du composant");
    }
}
