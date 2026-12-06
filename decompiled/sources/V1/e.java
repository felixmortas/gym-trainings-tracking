package V1;

import T1.k;
import W1.g;
import W1.h;
import X1.n;
import Y1.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d, W1.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f8592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final W1.c[] f8593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f8594c;

    public e(c cVar, W1.c[] constraintControllers) {
        q.g(constraintControllers, "constraintControllers");
        this.f8592a = cVar;
        this.f8593b = constraintControllers;
        this.f8594c = new Object();
    }

    @Override // V1.d
    public void a(Iterable workSpecs) {
        q.g(workSpecs, "workSpecs");
        synchronized (this.f8594c) {
            try {
                for (W1.c cVar : this.f8593b) {
                    cVar.g(null);
                }
                for (W1.c cVar2 : this.f8593b) {
                    cVar2.e(workSpecs);
                }
                for (W1.c cVar3 : this.f8593b) {
                    cVar3.g(this);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W1.c.a
    public void b(List workSpecs) {
        q.g(workSpecs, "workSpecs");
        synchronized (this.f8594c) {
            try {
                ArrayList<u> arrayList = new ArrayList();
                for (Object obj : workSpecs) {
                    if (d(((u) obj).f9708a)) {
                        arrayList.add(obj);
                    }
                }
                for (u uVar : arrayList) {
                    k.e().a(f.f8595a, "Constraints met for " + uVar);
                }
                c cVar = this.f8592a;
                if (cVar != null) {
                    cVar.e(arrayList);
                    H h10 = H.f36859a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W1.c.a
    public void c(List workSpecs) {
        q.g(workSpecs, "workSpecs");
        synchronized (this.f8594c) {
            c cVar = this.f8592a;
            if (cVar != null) {
                cVar.a(workSpecs);
                H h10 = H.f36859a;
            }
        }
    }

    public final boolean d(String workSpecId) {
        W1.c cVar;
        boolean z10;
        q.g(workSpecId, "workSpecId");
        synchronized (this.f8594c) {
            try {
                W1.c[] cVarArr = this.f8593b;
                int length = cVarArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        cVar = null;
                        break;
                    }
                    cVar = cVarArr[i10];
                    if (cVar.d(workSpecId)) {
                        break;
                    }
                    i10++;
                }
                if (cVar != null) {
                    k.e().a(f.f8595a, "Work " + workSpecId + " constrained by " + cVar.getClass().getSimpleName());
                }
                z10 = cVar == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // V1.d
    public void reset() {
        synchronized (this.f8594c) {
            try {
                for (W1.c cVar : this.f8593b) {
                    cVar.f();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(n trackers, c cVar) {
        this(cVar, new W1.c[]{new W1.a(trackers.a()), new W1.b(trackers.b()), new h(trackers.d()), new W1.d(trackers.c()), new g(trackers.c()), new W1.f(trackers.c()), new W1.e(trackers.c())});
        q.g(trackers, "trackers");
    }
}
