package X9;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public interface g {
    static h a() {
        return new d();
    }

    static g b() {
        return b.f9507d;
    }

    static g e(e eVar, Object obj, e eVar2, Object obj2) {
        if (eVar == null || eVar.getKey().isEmpty() || obj == null) {
            return g(eVar2, obj2);
        }
        if (eVar2 == null || eVar2.getKey().isEmpty() || obj2 == null) {
            return g(eVar, obj);
        }
        if (eVar.getKey().equals(eVar2.getKey())) {
            return g(eVar2, obj2);
        }
        return eVar.getKey().compareTo(eVar2.getKey()) > 0 ? new b(new Object[]{eVar2, obj2, eVar, obj}) : new b(new Object[]{eVar, obj, eVar2, obj2});
    }

    static g g(e eVar, Object obj) {
        return (eVar == null || eVar.getKey().isEmpty() || obj == null) ? b() : new b(new Object[]{eVar, obj});
    }

    h c();

    void forEach(BiConsumer biConsumer);

    boolean isEmpty();

    int size();
}
