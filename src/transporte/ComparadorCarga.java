package transporte;

import java.util.List;

import paquete.Paquete;

public final class ComparadorCarga {
    private ComparadorCarga() {
    }

    public static boolean mismaListaOrdenada(List<Paquete> a, List<Paquete> b) {
        if (a == null || b == null || a.size() != b.size()) {
            return false;
        }
        for (int i = 0; i < a.size(); i++) {
            if (!a.get(i).tieneMismosAtributosPropios(b.get(i))) {
                return false;
            }
        }
        return true;
    }
}