package labrini.ouiam.EXERCICE1.DesignPatternObserver;

public class Gardien implements Observateur {
    @Override
    public void update(int src) {
        System.out.println("Gardien averti : score = " + src);
    }
}
