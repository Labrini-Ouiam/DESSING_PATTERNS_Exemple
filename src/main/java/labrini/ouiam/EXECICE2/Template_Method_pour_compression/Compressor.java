package labrini.ouiam.EXECICE2.Template_Method_pour_compression;

public abstract class Compressor {
    public final int[] compresser(int[] data) {
        preTraitement();
        data = coder(data);
        postTraitement();
        return data;
    }

    protected abstract void preTraitement();
    protected abstract int[] coder(int[] data);
    protected abstract void postTraitement();
}
