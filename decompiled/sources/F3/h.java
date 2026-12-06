package F3;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p285v3.k;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class h implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f2291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2292b;

    private h(List list, boolean z10) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f2291a = list;
        this.f2292b = z10;
    }

    public static h c(List list, boolean z10) {
        return new h(list, z10);
    }

    @Override // p285v3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return p285v3.i.a(this.f2291a, ((h) obj).f2291a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2291a.hashCode();
    }

    public String toString() {
        return p285v3.i.b(this).b("list", this.f2291a).toString();
    }

    private class a extends F3.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ArrayList f2293h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f2294i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f2295j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private AtomicInteger f2296k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Throwable f2297l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Map f2298m;

        public a() {
            if (h.this.f2292b) {
                return;
            }
            y();
        }

        private synchronized c A(int i10) {
            ArrayList arrayList;
            arrayList = this.f2293h;
            return (arrayList == null || i10 >= arrayList.size()) ? null : (c) this.f2293h.get(i10);
        }

        private synchronized c B() {
            return A(this.f2294i);
        }

        private void C() {
            Throwable th;
            if (this.f2296k.incrementAndGet() != this.f2295j || (th = this.f2297l) == null) {
                return;
            }
            o(th, this.f2298m);
        }

        private void D(int i10, c cVar, boolean z10) {
            synchronized (this) {
                try {
                    int i11 = this.f2294i;
                    if (cVar == A(i10) && i10 != this.f2294i) {
                        if (B() == null || (z10 && i10 < this.f2294i)) {
                            this.f2294i = i10;
                        } else {
                            i10 = i11;
                        }
                        while (i11 > i10) {
                            x(z(i11));
                            i11--;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(int i10, c cVar) {
            x(G(i10, cVar));
            if (i10 == 0) {
                this.f2297l = cVar.b();
                this.f2298m = cVar.getExtras();
            }
            C();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(int i10, c cVar) {
            D(i10, cVar, cVar.isFinished());
            if (cVar == B()) {
                s(null, i10 == 0 && cVar.isFinished(), cVar.getExtras());
            }
            C();
        }

        private synchronized c G(int i10, c cVar) {
            if (cVar == B()) {
                return null;
            }
            if (cVar != A(i10)) {
                return cVar;
            }
            return z(i10);
        }

        private void x(c cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        private void y() {
            if (this.f2296k != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f2296k == null) {
                        this.f2296k = new AtomicInteger(0);
                        int size = h.this.f2291a.size();
                        this.f2295j = size;
                        this.f2294i = size;
                        this.f2293h = new ArrayList(size);
                        for (int i10 = 0; i10 < size; i10++) {
                            c cVar = (c) ((n) h.this.f2291a.get(i10)).get();
                            this.f2293h.add(cVar);
                            cVar.c(new C0057a(i10), p259t3.a.a());
                            if (cVar.a()) {
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private synchronized c z(int i10) {
            c cVar;
            ArrayList arrayList = this.f2293h;
            cVar = null;
            if (arrayList != null && i10 < arrayList.size()) {
                cVar = (c) this.f2293h.set(i10, null);
            }
            return cVar;
        }

        @Override // F3.a, F3.c
        public synchronized boolean a() {
            c cVarB;
            try {
                if (h.this.f2292b) {
                    y();
                }
                cVarB = B();
            } catch (Throwable th) {
                throw th;
            }
            return cVarB != null && cVarB.a();
        }

        @Override // F3.a, F3.c
        public boolean close() {
            if (h.this.f2292b) {
                y();
            }
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    ArrayList arrayList = this.f2293h;
                    this.f2293h = null;
                    if (arrayList == null) {
                        return true;
                    }
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        x((c) arrayList.get(i10));
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // F3.a, F3.c
        public synchronized Object getResult() {
            c cVarB;
            try {
                if (h.this.f2292b) {
                    y();
                }
                cVarB = B();
            } catch (Throwable th) {
                throw th;
            }
            return cVarB != null ? cVarB.getResult() : null;
        }

        /* JADX INFO: renamed from: F3.h$a$a, reason: collision with other inner class name */
        private class C0057a implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f2300a;

            public C0057a(int i10) {
                this.f2300a = i10;
            }

            @Override // F3.e
            public void onFailure(c cVar) {
                a.this.E(this.f2300a, cVar);
            }

            @Override // F3.e
            public void onNewResult(c cVar) {
                if (cVar.a()) {
                    a.this.F(this.f2300a, cVar);
                } else if (cVar.isFinished()) {
                    a.this.E(this.f2300a, cVar);
                }
            }

            @Override // F3.e
            public void onProgressUpdate(c cVar) {
                if (this.f2300a == 0) {
                    a.this.q(cVar.d());
                }
            }

            @Override // F3.e
            public void onCancellation(c cVar) {
            }
        }
    }
}
