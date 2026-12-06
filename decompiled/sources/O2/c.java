package O2;

import A2.i;
import A2.t;
import M2.g;
import S2.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t f5384c = new t(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p242s.a f5385a = new p242s.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f5386b = new AtomicReference();

    private j b(Class cls, Class cls2, Class cls3) {
        j jVar = (j) this.f5386b.getAndSet(null);
        if (jVar == null) {
            jVar = new j();
        }
        jVar.a(cls, cls2, cls3);
        return jVar;
    }

    public t a(Class cls, Class cls2, Class cls3) {
        t tVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f5385a) {
            tVar = (t) this.f5385a.get(jVarB);
        }
        this.f5386b.set(jVarB);
        return tVar;
    }

    public boolean c(t tVar) {
        return f5384c.equals(tVar);
    }

    public void d(Class cls, Class cls2, Class cls3, t tVar) {
        synchronized (this.f5385a) {
            p242s.a aVar = this.f5385a;
            j jVar = new j(cls, cls2, cls3);
            if (tVar == null) {
                tVar = f5384c;
            }
            aVar.put(jVar, tVar);
        }
    }
}
