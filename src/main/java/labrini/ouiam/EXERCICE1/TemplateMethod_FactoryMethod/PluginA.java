package labrini.ouiam.EXERCICE1.TemplateMethod_FactoryMethod;

public class PluginA extends Plugin {
    @Override
    protected void partie1() {
        System.out.println("PluginA partie1");
    }

    @Override
    protected void partie2() {
        System.out.println("PluginA partie2");
    }
}
