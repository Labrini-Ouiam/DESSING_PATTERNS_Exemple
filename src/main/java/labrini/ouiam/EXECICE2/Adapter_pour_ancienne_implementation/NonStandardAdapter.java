package labrini.ouiam.EXECICE2.Adapter_pour_ancienne_implementation;

import labrini.ouiam.EXECICE2.Strategy_pour_filtres.FilterStrategy;

public class NonStandardAdapter implements FilterStrategy {
    private ImplNonStandard oldImpl;

    public NonStandardAdapter(ImplNonStandard impl) {
        this.oldImpl = impl;
    }

    public int[] filter(int[] data) {
        return oldImpl.appliquerFiltre("legacy", data);
    }
}
