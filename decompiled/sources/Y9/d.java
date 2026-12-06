package Y9;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9852a = new ArrayList();

    d() {
    }

    @Override // Y9.j
    public g a() {
        return (this.f9852a.size() != 2 || this.f9852a.get(0) == null) ? c.o(this.f9852a.toArray()) : new c(this.f9852a.toArray());
    }

    @Override // Y9.j
    public j g(e eVar, Object obj) {
        if (eVar != null && !eVar.getKey().isEmpty() && obj != null) {
            this.f9852a.add(eVar);
            this.f9852a.add(obj);
        }
        return this;
    }
}
