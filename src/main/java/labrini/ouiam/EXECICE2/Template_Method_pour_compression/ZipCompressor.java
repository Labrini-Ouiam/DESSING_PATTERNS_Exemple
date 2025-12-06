package labrini.ouiam.EXECICE2.Template_Method_pour_compression;

public class ZipCompressor extends Compressor {
    protected void preTraitement() { System.out.println("Préparer ZIP"); }
    protected int[] coder(int[] data) { System.out.println("Compression ZIP"); return data; }
    protected void postTraitement() { System.out.println("Terminé ZIP"); }
}
