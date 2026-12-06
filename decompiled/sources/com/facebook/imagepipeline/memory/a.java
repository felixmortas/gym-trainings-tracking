package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.Set;
import p182n4.F;
import p182n4.G;
import p285v3.k;
import p285v3.m;
import p285v3.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p324y3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f19629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p324y3.d f19630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final F f19631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final SparseArray f19632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set f19633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final C0352a f19635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final C0352a f19636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final G f19637i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19638j;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.a$a, reason: collision with other inner class name */
    static class C0352a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f19640b;

        C0352a() {
        }

        public void a(int i10) {
            int i11;
            int i12 = this.f19640b;
            if (i12 < i10 || (i11 = this.f19639a) <= 0) {
                p298w3.a.O("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i10), Integer.valueOf(this.f19640b), Integer.valueOf(this.f19639a));
            } else {
                this.f19639a = i11 - 1;
                this.f19640b = i12 - i10;
            }
        }

        public void b(int i10) {
            this.f19639a++;
            this.f19640b += i10;
        }
    }

    public static class b extends RuntimeException {
        public b(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    public static class c extends RuntimeException {
        public c(int i10, int i11, int i12, int i13) {
            super("Pool hard cap violation? Hard cap = " + i10 + " Used size = " + i11 + " Free size = " + i12 + " Request size = " + i13);
        }
    }

    public a(p324y3.d dVar, F f10, G g10) {
        this.f19629a = getClass();
        this.f19630b = (p324y3.d) k.g(dVar);
        F f11 = (F) k.g(f10);
        this.f19631c = f11;
        this.f19637i = (G) k.g(g10);
        this.f19632d = new SparseArray();
        if (f11.f32504f) {
            p();
        } else {
            t(new SparseIntArray(0));
        }
        this.f19633e = m.b();
        this.f19636h = new C0352a();
        this.f19635g = new C0352a();
    }

    private synchronized void g() {
        try {
            k.i(!r() || this.f19636h.f19640b == 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void h(SparseIntArray sparseIntArray) {
        this.f19632d.clear();
        for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
            int iKeyAt = sparseIntArray.keyAt(i10);
            this.f19632d.put(iKeyAt, new com.facebook.imagepipeline.memory.b(n(iKeyAt), sparseIntArray.valueAt(i10), 0, this.f19631c.f32504f));
        }
    }

    private synchronized com.facebook.imagepipeline.memory.b k(int i10) {
        return (com.facebook.imagepipeline.memory.b) this.f19632d.get(i10);
    }

    private synchronized void p() {
        try {
            SparseIntArray sparseIntArray = this.f19631c.f32501c;
            if (sparseIntArray != null) {
                h(sparseIntArray);
                this.f19634f = false;
            } else {
                this.f19634f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void t(SparseIntArray sparseIntArray) {
        try {
            k.g(sparseIntArray);
            this.f19632d.clear();
            SparseIntArray sparseIntArray2 = this.f19631c.f32501c;
            if (sparseIntArray2 != null) {
                for (int i10 = 0; i10 < sparseIntArray2.size(); i10++) {
                    int iKeyAt = sparseIntArray2.keyAt(i10);
                    this.f19632d.put(iKeyAt, new com.facebook.imagepipeline.memory.b(n(iKeyAt), sparseIntArray2.valueAt(i10), sparseIntArray.get(iKeyAt, 0), this.f19631c.f32504f));
                }
                this.f19634f = false;
            } else {
                this.f19634f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void u() {
        if (p298w3.a.w(2)) {
            p298w3.a.B(this.f19629a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.f19635g.f19639a), Integer.valueOf(this.f19635g.f19640b), Integer.valueOf(this.f19636h.f19639a), Integer.valueOf(this.f19636h.f19640b));
        }
    }

    protected abstract Object e(int i10);

    synchronized boolean f(int i10) {
        if (this.f19638j) {
            return true;
        }
        F f10 = this.f19631c;
        int i11 = f10.f32499a;
        int i12 = this.f19635g.f19640b;
        if (i10 > i11 - i12) {
            this.f19637i.g();
            return false;
        }
        int i13 = f10.f32500b;
        if (i10 > i13 - (i12 + this.f19636h.f19640b)) {
            w(i13 - i10);
        }
        if (i10 <= i11 - (this.f19635g.f19640b + this.f19636h.f19640b)) {
            return true;
        }
        this.f19637i.g();
        return false;
    }

    @Override // p324y3.f
    public Object get(int i10) throws Throwable {
        Object objE;
        Object objO;
        g();
        int iL = l(i10);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.b bVarJ = j(iL);
                if (bVarJ != null && (objO = o(bVarJ)) != null) {
                    k.i(this.f19633e.add(objO));
                    int iM = m(objO);
                    int iN = n(iM);
                    this.f19635g.b(iN);
                    this.f19636h.a(iN);
                    this.f19637i.e(iN);
                    u();
                    if (p298w3.a.w(2)) {
                        p298w3.a.z(this.f19629a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objO)), Integer.valueOf(iM));
                    }
                    return objO;
                }
                int iN2 = n(iL);
                if (!f(iN2)) {
                    throw new c(this.f19631c.f32499a, this.f19635g.f19640b, this.f19636h.f19640b, iN2);
                }
                this.f19635g.b(iN2);
                if (bVarJ != null) {
                    bVarJ.e();
                }
                try {
                    objE = e(iL);
                } catch (Throwable th) {
                    synchronized (this) {
                        try {
                            this.f19635g.a(iN2);
                            com.facebook.imagepipeline.memory.b bVarJ2 = j(iL);
                            if (bVarJ2 != null) {
                                bVarJ2.b();
                            }
                            p.c(th);
                            objE = null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                synchronized (this) {
                    try {
                        k.i(this.f19633e.add(objE));
                        x();
                        this.f19637i.d(iN2);
                        u();
                        if (p298w3.a.w(2)) {
                            p298w3.a.z(this.f19629a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objE)), Integer.valueOf(iL));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return objE;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    protected abstract void i(Object obj);

    synchronized com.facebook.imagepipeline.memory.b j(int i10) {
        try {
            com.facebook.imagepipeline.memory.b bVar = (com.facebook.imagepipeline.memory.b) this.f19632d.get(i10);
            if (bVar == null && this.f19634f) {
                if (p298w3.a.w(2)) {
                    p298w3.a.y(this.f19629a, "creating new bucket %s", Integer.valueOf(i10));
                }
                com.facebook.imagepipeline.memory.b bVarV = v(i10);
                this.f19632d.put(i10, bVarV);
                return bVarV;
            }
            return bVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected abstract int l(int i10);

    protected abstract int m(Object obj);

    protected abstract int n(int i10);

    protected synchronized Object o(com.facebook.imagepipeline.memory.b bVar) {
        return bVar.c();
    }

    protected void q() {
        this.f19630b.a(this);
        this.f19637i.f(this);
    }

    synchronized boolean r() {
        boolean z10;
        z10 = this.f19635g.f19640b + this.f19636h.f19640b > this.f19631c.f32500b;
        if (z10) {
            this.f19637i.a();
        }
        return z10;
    }

    @Override // p324y3.f, p337z3.g
    public void release(Object obj) {
        k.g(obj);
        int iM = m(obj);
        int iN = n(iM);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.b bVarK = k(iM);
                if (!this.f19633e.remove(obj)) {
                    p298w3.a.k(this.f19629a, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iM));
                    i(obj);
                    this.f19637i.b(iN);
                } else if (bVarK == null || bVarK.f() || r() || !s(obj)) {
                    if (bVarK != null) {
                        bVarK.b();
                    }
                    if (p298w3.a.w(2)) {
                        p298w3.a.z(this.f19629a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iM));
                    }
                    i(obj);
                    this.f19635g.a(iN);
                    this.f19637i.b(iN);
                } else {
                    bVarK.h(obj);
                    this.f19636h.b(iN);
                    this.f19635g.a(iN);
                    this.f19637i.c(iN);
                    if (p298w3.a.w(2)) {
                        p298w3.a.z(this.f19629a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iM));
                    }
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected boolean s(Object obj) {
        k.g(obj);
        return true;
    }

    com.facebook.imagepipeline.memory.b v(int i10) {
        return new com.facebook.imagepipeline.memory.b(n(i10), ViewDefaults.NUMBER_OF_LINES, 0, this.f19631c.f32504f);
    }

    synchronized void w(int i10) {
        try {
            int i11 = this.f19635g.f19640b;
            int i12 = this.f19636h.f19640b;
            int iMin = Math.min((i11 + i12) - i10, i12);
            if (iMin <= 0) {
                return;
            }
            if (p298w3.a.w(2)) {
                p298w3.a.A(this.f19629a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i10), Integer.valueOf(this.f19635g.f19640b + this.f19636h.f19640b), Integer.valueOf(iMin));
            }
            u();
            for (int i13 = 0; i13 < this.f19632d.size() && iMin > 0; i13++) {
                com.facebook.imagepipeline.memory.b bVar = (com.facebook.imagepipeline.memory.b) k.g((com.facebook.imagepipeline.memory.b) this.f19632d.valueAt(i13));
                while (iMin > 0) {
                    Object objG = bVar.g();
                    if (objG == null) {
                        break;
                    }
                    i(objG);
                    int i14 = bVar.f19641a;
                    iMin -= i14;
                    this.f19636h.a(i14);
                }
            }
            u();
            if (p298w3.a.w(2)) {
                p298w3.a.z(this.f19629a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i10), Integer.valueOf(this.f19635g.f19640b + this.f19636h.f19640b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void x() {
        if (r()) {
            w(this.f19631c.f32500b);
        }
    }

    public a(p324y3.d dVar, F f10, G g10, boolean z10) {
        this(dVar, f10, g10);
        this.f19638j = z10;
    }
}
