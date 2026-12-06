package F3;

import java.util.List;
import p285v3.k;
import p285v3.n;

/* JADX INFO: loaded from: classes.dex */
public class f implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f2285a;

    private class a extends F3.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f2286h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c f2287i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private c f2288j = null;

        /* JADX INFO: renamed from: F3.f$a$a, reason: collision with other inner class name */
        private class C0056a implements e {
            @Override // F3.e
            public void onFailure(c cVar) {
                a.this.C(cVar);
            }

            @Override // F3.e
            public void onNewResult(c cVar) {
                if (cVar.a()) {
                    a.this.D(cVar);
                } else if (cVar.isFinished()) {
                    a.this.C(cVar);
                }
            }

            @Override // F3.e
            public void onProgressUpdate(c cVar) {
                a.this.q(Math.max(a.this.d(), cVar.d()));
            }

            private C0056a() {
            }

            @Override // F3.e
            public void onCancellation(c cVar) {
            }
        }

        public a() {
            if (F()) {
                return;
            }
            n(new RuntimeException("No data source supplier or supplier returned null."));
        }

        private synchronized n A() {
            if (i() || this.f2286h >= f.this.f2285a.size()) {
                return null;
            }
            List list = f.this.f2285a;
            int i10 = this.f2286h;
            this.f2286h = i10 + 1;
            return (n) list.get(i10);
        }

        private void B(c cVar, boolean z10) {
            c cVar2;
            synchronized (this) {
                if (cVar == this.f2287i && cVar != (cVar2 = this.f2288j)) {
                    if (cVar2 == null || z10) {
                        this.f2288j = cVar;
                    } else {
                        cVar2 = null;
                    }
                    y(cVar2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C(c cVar) {
            if (x(cVar)) {
                if (cVar != z()) {
                    y(cVar);
                }
                if (F()) {
                    return;
                }
                o(cVar.b(), cVar.getExtras());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void D(c cVar) {
            B(cVar, cVar.isFinished());
            if (cVar == z()) {
                s(null, cVar.isFinished(), cVar.getExtras());
            }
        }

        private synchronized boolean E(c cVar) {
            if (i()) {
                return false;
            }
            this.f2287i = cVar;
            return true;
        }

        private boolean F() {
            n nVarA = A();
            c cVar = nVarA != null ? (c) nVarA.get() : null;
            if (!E(cVar) || cVar == null) {
                y(cVar);
                return false;
            }
            cVar.c(new C0056a(), p259t3.a.a());
            return true;
        }

        private synchronized boolean x(c cVar) {
            if (!i() && cVar == this.f2287i) {
                this.f2287i = null;
                return true;
            }
            return false;
        }

        private void y(c cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        private synchronized c z() {
            return this.f2288j;
        }

        @Override // F3.a, F3.c
        public synchronized boolean a() {
            c cVarZ;
            cVarZ = z();
            return cVarZ != null && cVarZ.a();
        }

        @Override // F3.a, F3.c
        public boolean close() {
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    c cVar = this.f2287i;
                    this.f2287i = null;
                    c cVar2 = this.f2288j;
                    this.f2288j = null;
                    y(cVar2);
                    y(cVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // F3.a, F3.c
        public synchronized Object getResult() {
            c cVarZ;
            cVarZ = z();
            return cVarZ != null ? cVarZ.getResult() : null;
        }
    }

    private f(List list) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f2285a = list;
    }

    public static f b(List list) {
        return new f(list);
    }

    @Override // p285v3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return p285v3.i.a(this.f2285a, ((f) obj).f2285a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2285a.hashCode();
    }

    public String toString() {
        return p285v3.i.b(this).b("list", this.f2285a).toString();
    }
}
