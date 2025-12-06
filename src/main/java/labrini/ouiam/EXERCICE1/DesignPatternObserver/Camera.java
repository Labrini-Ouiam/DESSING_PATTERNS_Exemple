package labrini.ouiam.EXERCICE1.DesignPatternObserver;

public class Camera implements Observateur {
    @Override
    public void update(int src) {
        System.out.println("Caméra détecte nouveau score : " + src);
    }
}
