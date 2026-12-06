package p061e4;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p285v3.k;
import p285v3.l;
import p285v3.n;
import p337z3.g;

/* JADX INFO: loaded from: classes.dex */
public class w implements n, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final m f27641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m f27642b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D f27644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x.a f27645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f27646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected y f27647g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f27649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f27650j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f27643c = new WeakHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f27648h = SystemClock.uptimeMillis();

    class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ D f27651a;

        a(D d10) {
            this.f27651a = d10;
        }

        @Override // p061e4.D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(n.a aVar) {
            return w.this.f27649i ? aVar.f27632f : this.f27651a.a(aVar.f27628b.v());
        }
    }

    class b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n.a f27653a;

        b(n.a aVar) {
            this.f27653a = aVar;
        }

        @Override // p337z3.g
        public void release(Object obj) {
            w.this.x(this.f27653a);
        }
    }

    public w(D d10, x.a aVar, n nVar, n.b bVar, boolean z10, boolean z11) {
        this.f27644d = d10;
        this.f27641a = new m(z(d10));
        this.f27642b = new m(z(d10));
        this.f27645e = aVar;
        this.f27646f = nVar;
        this.f27647g = (y) k.h((y) nVar.get(), "mMemoryCacheParamsSupplier returned null");
        this.f27649i = z10;
        this.f27650j = z11;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    private synchronized boolean h(int i10) {
        boolean z10;
        if (i10 <= this.f27647g.f27659e) {
            z10 = j() <= this.f27647g.f27656b - 1 && k() <= this.f27647g.f27655a - i10;
        }
        return z10;
    }

    private synchronized void i(n.a aVar) {
        k.g(aVar);
        k.i(aVar.f27629c > 0);
        aVar.f27629c--;
    }

    private synchronized void l(n.a aVar) {
        k.g(aVar);
        k.i(!aVar.f27630d);
        aVar.f27629c++;
    }

    private synchronized void m(n.a aVar) {
        k.g(aVar);
        k.i(!aVar.f27630d);
        aVar.f27630d = true;
    }

    private synchronized void n(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m((n.a) it.next());
            }
        }
    }

    private synchronized boolean o(n.a aVar) {
        if (aVar.f27630d || aVar.f27629c != 0) {
            return false;
        }
        this.f27641a.g(aVar.f27627a, aVar);
        return true;
    }

    private void p(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                p337z3.a.o(w((n.a) it.next()));
            }
        }
    }

    private void t(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                s((n.a) it.next());
            }
        }
    }

    private synchronized void u() {
        if (this.f27648h + this.f27647g.f27660f > SystemClock.uptimeMillis()) {
            return;
        }
        this.f27648h = SystemClock.uptimeMillis();
        this.f27647g = (y) k.h((y) this.f27646f.get(), "mMemoryCacheParamsSupplier returned null");
    }

    private synchronized p337z3.a v(n.a aVar) {
        l(aVar);
        return p337z3.a.j0(aVar.f27628b.v(), new b(aVar));
    }

    private synchronized p337z3.a w(n.a aVar) {
        k.g(aVar);
        return (aVar.f27630d && aVar.f27629c == 0) ? aVar.f27628b : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(n.a aVar) {
        boolean zO;
        p337z3.a aVarW;
        k.g(aVar);
        synchronized (this) {
            i(aVar);
            zO = o(aVar);
            aVarW = w(aVar);
        }
        p337z3.a.o(aVarW);
        if (!zO) {
            aVar = null;
        }
        r(aVar);
        u();
        q();
    }

    private synchronized ArrayList y(int i10, int i11) {
        int iMax = Math.max(i10, 0);
        int iMax2 = Math.max(i11, 0);
        if (this.f27641a.b() <= iMax && this.f27641a.e() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f27641a.b() <= iMax && this.f27641a.e() <= iMax2) {
                break;
            }
            Object objC = this.f27641a.c();
            if (objC == null) {
                if (!this.f27650j) {
                    throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.f27641a.b()), Integer.valueOf(this.f27641a.e())));
                }
                this.f27641a.j();
                break;
            }
            this.f27641a.h(objC);
            arrayList.add((n.a) this.f27642b.h(objC));
        }
        return arrayList;
    }

    private D z(D d10) {
        return new a(d10);
    }

    @Override // p061e4.x
    public void a(Object obj) {
        k.g(obj);
        synchronized (this) {
            try {
                n.a aVar = (n.a) this.f27641a.h(obj);
                if (aVar != null) {
                    this.f27641a.g(obj, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p061e4.x
    public int b(l lVar) {
        ArrayList arrayListI;
        ArrayList arrayListI2;
        synchronized (this) {
            arrayListI = this.f27641a.i(lVar);
            arrayListI2 = this.f27642b.i(lVar);
            n(arrayListI2);
        }
        p(arrayListI2);
        t(arrayListI);
        u();
        q();
        return arrayListI2.size();
    }

    @Override // p061e4.x
    public synchronized boolean c(l lVar) {
        return !this.f27642b.d(lVar).isEmpty();
    }

    @Override // p061e4.x
    public p337z3.a d(Object obj, p337z3.a aVar) {
        return g(obj, aVar, null);
    }

    public p337z3.a g(Object obj, p337z3.a aVar, n.b bVar) {
        n.a aVar2;
        p337z3.a aVarV;
        p337z3.a aVarW;
        k.g(obj);
        k.g(aVar);
        u();
        synchronized (this) {
            try {
                aVar2 = (n.a) this.f27641a.h(obj);
                n.a aVar3 = (n.a) this.f27642b.h(obj);
                aVarV = null;
                if (aVar3 != null) {
                    m(aVar3);
                    aVarW = w(aVar3);
                } else {
                    aVarW = null;
                }
                int iA = this.f27644d.a(aVar.v());
                if (h(iA)) {
                    n.a aVarA = this.f27649i ? n.a.a(obj, aVar, iA, bVar) : n.a.b(obj, aVar, bVar);
                    this.f27642b.g(obj, aVarA);
                    aVarV = v(aVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p337z3.a.o(aVarW);
        s(aVar2);
        q();
        return aVarV;
    }

    @Override // p061e4.x
    public p337z3.a get(Object obj) {
        n.a aVar;
        p337z3.a aVarV;
        k.g(obj);
        synchronized (this) {
            try {
                aVar = (n.a) this.f27641a.h(obj);
                n.a aVar2 = (n.a) this.f27642b.a(obj);
                aVarV = aVar2 != null ? v(aVar2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        s(aVar);
        u();
        q();
        return aVarV;
    }

    public synchronized int j() {
        return this.f27642b.b() - this.f27641a.b();
    }

    public synchronized int k() {
        return this.f27642b.e() - this.f27641a.e();
    }

    public void q() {
        ArrayList arrayListY;
        synchronized (this) {
            y yVar = this.f27647g;
            int iMin = Math.min(yVar.f27658d, yVar.f27656b - j());
            y yVar2 = this.f27647g;
            arrayListY = y(iMin, Math.min(yVar2.f27657c, yVar2.f27655a - k()));
            n(arrayListY);
        }
        p(arrayListY);
        t(arrayListY);
    }

    private static void r(n.a aVar) {
    }

    private static void s(n.a aVar) {
    }
}
