package p061e4;

import com.facebook.imagepipeline.image.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p194o3.d;
import p285v3.k;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f27585b = C.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f27586a = new HashMap();

    private C() {
    }

    public static C d() {
        return new C();
    }

    private synchronized void e() {
        a.y(f27585b, "Count = %d", Integer.valueOf(this.f27586a.size()));
    }

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f27586a.values());
            this.f27586a.clear();
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            h hVar = (h) arrayList.get(i10);
            if (hVar != null) {
                hVar.close();
            }
        }
    }

    public synchronized boolean b(d dVar) {
        k.g(dVar);
        if (!this.f27586a.containsKey(dVar)) {
            return false;
        }
        h hVar = (h) this.f27586a.get(dVar);
        synchronized (hVar) {
            if (h.B0(hVar)) {
                return true;
            }
            this.f27586a.remove(dVar);
            a.G(f27585b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(hVar)), dVar.a(), Integer.valueOf(System.identityHashCode(dVar)));
            return false;
        }
    }

    public synchronized h c(d dVar) {
        k.g(dVar);
        h hVarB = (h) this.f27586a.get(dVar);
        if (hVarB != null) {
            synchronized (hVarB) {
                if (!h.B0(hVarB)) {
                    this.f27586a.remove(dVar);
                    a.G(f27585b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(hVarB)), dVar.a(), Integer.valueOf(System.identityHashCode(dVar)));
                    return null;
                }
                hVarB = h.b(hVarB);
            }
        }
        return hVarB;
    }

    public synchronized void f(d dVar, h hVar) {
        k.g(dVar);
        k.b(Boolean.valueOf(h.B0(hVar)));
        h.d((h) this.f27586a.put(dVar, h.b(hVar)));
        e();
    }

    public boolean g(d dVar) {
        h hVar;
        k.g(dVar);
        synchronized (this) {
            hVar = (h) this.f27586a.remove(dVar);
        }
        if (hVar == null) {
            return false;
        }
        try {
            return hVar.q0();
        } finally {
            hVar.close();
        }
    }

    public synchronized boolean h(d dVar, h hVar) {
        k.g(dVar);
        k.g(hVar);
        k.b(Boolean.valueOf(h.B0(hVar)));
        h hVar2 = (h) this.f27586a.get(dVar);
        if (hVar2 == null) {
            return false;
        }
        p337z3.a aVarJ = hVar2.j();
        p337z3.a aVarJ2 = hVar.j();
        if (aVarJ != null && aVarJ2 != null) {
            try {
                if (aVarJ.v() == aVarJ2.v()) {
                    this.f27586a.remove(dVar);
                    p337z3.a.o(aVarJ2);
                    p337z3.a.o(aVarJ);
                    h.d(hVar2);
                    e();
                    return true;
                }
            } catch (Throwable th) {
                p337z3.a.o(aVarJ2);
                p337z3.a.o(aVarJ);
                h.d(hVar2);
                throw th;
            }
        }
        p337z3.a.o(aVarJ2);
        p337z3.a.o(aVarJ);
        h.d(hVar2);
        return false;
    }
}
