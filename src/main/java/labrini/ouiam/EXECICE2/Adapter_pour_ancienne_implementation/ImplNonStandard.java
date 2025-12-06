package labrini.ouiam.EXECICE2.Adapter_pour_ancienne_implementation;

public class ImplNonStandard {
    public int[] appliquerFiltre(String filterName, int[] data) {
        System.out.println("Old filter: " + filterName);
        return data;
    }
}
