package labrini.ouiam.EXERCICE1.TemplateMethod_FactoryMethod;

public class PluginFactory {
    public static Plugin create(String className) throws Exception {
        return (Plugin) Class.forName(className).getDeclaredConstructor().newInstance();
    }
}
