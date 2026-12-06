package p011aa;

import X9.e;
import X9.g;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public interface d extends p067ea.d {
    @Override // p067ea.d
    d b(e eVar, Object obj);

    @Override // p067ea.d
    default d a(g gVar) {
        if (gVar != null && !gVar.isEmpty()) {
            gVar.forEach(new BiConsumer() { // from class: aa.c
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f10325a.b((e) obj, obj2);
                }
            });
        }
        return this;
    }
}
