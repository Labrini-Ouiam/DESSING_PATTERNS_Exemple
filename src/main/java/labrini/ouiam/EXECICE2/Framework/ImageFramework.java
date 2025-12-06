package labrini.ouiam.EXECICE2.Framework;

import labrini.ouiam.EXECICE2.Strategy_pour_filtres.FilterStrategy;
import labrini.ouiam.EXECICE2.Template_Method_pour_compression.Compressor;

public class ImageFramework {
    private FilterStrategy filter;
    private Compressor compressor;

    public void setFilter(FilterStrategy f) { filter = f; }
    public void setCompressor(Compressor c) { compressor = c; }

    public int[] appliquerFiltre(int[] data) {
        return filter.filter(data);
    }

    public int[] compresser(int[] data) {
        return compressor.compresser(data);
    }
}

