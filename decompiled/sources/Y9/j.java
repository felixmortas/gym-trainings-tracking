package Y9;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public interface j {
    g a();

    default j b(X9.e eVar, Object obj) {
        return (eVar == null || eVar.getKey().isEmpty() || obj == null) ? this : g(e.a(eVar), obj);
    }

    default j c(X9.g gVar) {
        if (gVar == null) {
            return this;
        }
        gVar.forEach(new BiConsumer() { // from class: Y9.i
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f9864a.b((X9.e) obj, obj2);
            }
        });
        return this;
    }

    default j f(g gVar) {
        if (gVar == null) {
            return this;
        }
        gVar.forEach(new BiConsumer() { // from class: Y9.h
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f9863a.g((e) obj, obj2);
            }
        });
        return this;
    }

    j g(e eVar, Object obj);
}
