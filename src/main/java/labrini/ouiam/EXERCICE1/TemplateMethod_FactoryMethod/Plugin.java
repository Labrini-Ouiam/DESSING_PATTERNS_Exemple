package labrini.ouiam.EXERCICE1.TemplateMethod_FactoryMethod;

abstract class Plugin {
    public final void operation() {
        partie1();
        System.out.println("Étapes fixes de l'algorithme.");
        partie2();
    }

    protected abstract void partie1();
    protected abstract void partie2();
}
