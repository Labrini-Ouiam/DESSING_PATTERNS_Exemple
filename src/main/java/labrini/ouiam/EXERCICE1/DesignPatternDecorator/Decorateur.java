package labrini.ouiam.EXERCICE1.DesignPatternDecorator;

abstract class Decorateur implements Composant {
    protected Composant composant;
    public Decorateur(Composant c) { composant = c; }
}
