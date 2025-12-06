package labrini.ouiam.EXERCICE1.DesignPatternDecorator;

public class DecorateurAvantApres extends Decorateur{
    public DecorateurAvantApres(Composant c) { super(c); }

    public void traitement() {
        System.out.println("Avant traitement");
        composant.traitement();
        System.out.println("Après traitement");
    }
}
