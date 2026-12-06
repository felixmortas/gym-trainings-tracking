package O2;

import S2.j;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f5387a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p242s.a f5388b = new p242s.a();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        j jVar = (j) this.f5387a.getAndSet(null);
        if (jVar == null) {
            jVar = new j(cls, cls2, cls3);
        } else {
            jVar.a(cls, cls2, cls3);
        }
        synchronized (this.f5388b) {
            list = (List) this.f5388b.get(jVar);
        }
        this.f5387a.set(jVar);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f5388b) {
            this.f5388b.put(new j(cls, cls2, cls3), list);
        }
    }
}
