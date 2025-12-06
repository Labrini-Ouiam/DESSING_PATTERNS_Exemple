package labrini.ouiam.EXERCICE1.DesignPatternObserver;

public class Joueur {
    private int score;
    private java.util.List<Observateur> observateurs = new java.util.ArrayList<>();

    public void attacher(Observateur o) {
        observateurs.add(o);
    }

    public void setScore(int score) {
        this.score = score;
        notifier();
    }

    private void notifier() {
        for (Observateur o : observateurs) {
            o.update(score);
        }
    }
}
