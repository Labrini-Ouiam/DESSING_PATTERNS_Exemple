package labrini.ouiam.EXECICE2.Strategy_pour_filtres;

public class FiltreA implements FilterStrategy {
    @Override
    public int[] filter(int[] data) {
        System.out.println("Filtre A appliqué");
        return data;
    }
}
