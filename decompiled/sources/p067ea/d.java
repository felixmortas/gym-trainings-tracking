package p067ea;

import X9.e;
import X9.g;
import java.time.Instant;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public interface d {
    default d a(g gVar) {
        if (gVar != null && !gVar.isEmpty()) {
            gVar.forEach(new BiConsumer() { // from class: ea.c
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f27679a.b((e) obj, obj2);
                }
            });
        }
        return this;
    }

    d b(e eVar, Object obj);

    d c(Instant instant);

    default d d(String str, String str2) {
        return b(e.b(str), str2);
    }

    d e(h hVar);

    void f();

    d g(String str);
}
