package X9;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9509a;

    d() {
        this.f9509a = new ArrayList();
    }

    @Override // X9.h
    public g a() {
        return (this.f9509a.size() != 2 || this.f9509a.get(0) == null) ? b.n(this.f9509a.toArray()) : new b(this.f9509a.toArray());
    }

    @Override // X9.h
    public h b(e eVar, Object obj) {
        if (eVar != null && !eVar.getKey().isEmpty() && obj != null) {
            this.f9509a.add(eVar);
            this.f9509a.add(obj);
        }
        return this;
    }

    @Override // X9.h
    public h c(g gVar) {
        if (gVar == null) {
            return this;
        }
        gVar.forEach(new BiConsumer() { // from class: X9.c
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.f9508a.b((e) obj, obj2);
            }
        });
        return this;
    }

    @Override // X9.h
    public h e(e eVar, int i10) {
        return b(eVar, Long.valueOf(i10));
    }

    d(List list) {
        this.f9509a = list;
    }
}
