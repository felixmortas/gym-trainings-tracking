package E2;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S2.h f1923a;

    class a extends S2.h {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // S2.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b bVar, Object obj) {
            bVar.c();
        }
    }

    static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue f1925d = S2.l.g(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f1928c;

        private b() {
        }

        static b a(Object obj, int i10, int i11) {
            b bVar;
            Queue queue = f1925d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b();
            }
            bVar.b(obj, i10, i11);
            return bVar;
        }

        private void b(Object obj, int i10, int i11) {
            this.f1928c = obj;
            this.f1927b = i10;
            this.f1926a = i11;
        }

        public void c() {
            Queue queue = f1925d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f1927b == bVar.f1927b && this.f1926a == bVar.f1926a && this.f1928c.equals(bVar.f1928c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f1926a * 31) + this.f1927b) * 31) + this.f1928c.hashCode();
        }
    }

    public m(long j10) {
        this.f1923a = new a(j10);
    }

    public Object a(Object obj, int i10, int i11) {
        b bVarA = b.a(obj, i10, i11);
        Object objG = this.f1923a.g(bVarA);
        bVarA.c();
        return objG;
    }

    public void b(Object obj, int i10, int i11, Object obj2) {
        this.f1923a.k(b.a(obj, i10, i11), obj2);
    }
}
