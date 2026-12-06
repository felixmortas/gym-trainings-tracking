package E2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L.e f1937b;

    static class a implements com.bumptech.glide.load.data.d, com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f1938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final L.e f1939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.bumptech.glide.h f1941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.bumptech.glide.load.data.d.a f1942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f1943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1944g;

        a(List list, L.e eVar) {
            this.f1939b = eVar;
            S2.k.c(list);
            this.f1938a = list;
            this.f1940c = 0;
        }

        private void g() {
            if (this.f1944g) {
                return;
            }
            if (this.f1940c < this.f1938a.size() - 1) {
                this.f1940c++;
                e(this.f1941d, this.f1942e);
            } else {
                S2.k.d(this.f1943f);
                this.f1942e.c(new A2.q("Fetch failed", new ArrayList(this.f1943f)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return ((com.bumptech.glide.load.data.d) this.f1938a.get(0)).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List list = this.f1943f;
            if (list != null) {
                this.f1939b.release(list);
            }
            this.f1943f = null;
            Iterator it = this.f1938a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) S2.k.d(this.f1943f)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f1944g = true;
            Iterator it = this.f1938a.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public p323y2.a d() {
            return ((com.bumptech.glide.load.data.d) this.f1938a.get(0)).d();
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            this.f1941d = hVar;
            this.f1942e = aVar;
            this.f1943f = (List) this.f1939b.acquire();
            ((com.bumptech.glide.load.data.d) this.f1938a.get(this.f1940c)).e(hVar, this);
            if (this.f1944g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(Object obj) {
            if (obj != null) {
                this.f1942e.f(obj);
            } else {
                g();
            }
        }
    }

    q(List list, L.e eVar) {
        this.f1936a = list;
        this.f1937b = eVar;
    }

    @Override // E2.n
    public boolean a(Object obj) {
        Iterator it = this.f1936a.iterator();
        while (it.hasNext()) {
            if (((n) it.next()).a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // E2.n
    public n.a b(Object obj, int i10, int i11, p323y2.i iVar) {
        n.a aVarB;
        int size = this.f1936a.size();
        ArrayList arrayList = new ArrayList(size);
        p323y2.f fVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n nVar = (n) this.f1936a.get(i12);
            if (nVar.a(obj) && (aVarB = nVar.b(obj, i10, i11, iVar)) != null) {
                fVar = aVarB.f1929a;
                arrayList.add(aVarB.f1931c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new n.a(fVar, new a(arrayList, this.f1937b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f1936a.toArray()) + '}';
    }
}
