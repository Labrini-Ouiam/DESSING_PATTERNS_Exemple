package labrini.ouiam;

import labrini.ouiam.EXECICE2.Framework.ImageFramework;
import labrini.ouiam.EXECICE2.Strategy_pour_filtres.FilterStrategy;
import labrini.ouiam.EXECICE2.Template_Method_pour_compression.Compressor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        ImageFramework fw = new ImageFramework();

        System.out.print("Nom de la classe FilterStrategy : ");
        String filterClass = sc.nextLine();
        fw.setFilter((FilterStrategy) Class
                .forName(filterClass)
                .getDeclaredConstructor()
                .newInstance());

        System.out.print("Nom de la classe Compressor : ");
        String compClass = sc.nextLine();
        fw.setCompressor((Compressor) Class
                .forName(compClass)
                .getDeclaredConstructor()
                .newInstance());

        int[] image = {1, 2, 3};

        fw.appliquerFiltre(image);
        fw.compresser(image);
    }
}
