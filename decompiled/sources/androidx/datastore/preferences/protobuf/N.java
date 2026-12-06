package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class N implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J f13216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f13217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbstractC1160n f13219d;

    private N(f0 f0Var, AbstractC1160n abstractC1160n, J j10) {
        this.f13217b = f0Var;
        this.f13218c = abstractC1160n.e(j10);
        this.f13219d = abstractC1160n;
        this.f13216a = j10;
    }

    private int j(f0 f0Var, Object obj) {
        return f0Var.i(f0Var.g(obj));
    }

    private void k(f0 f0Var, AbstractC1160n abstractC1160n, Object obj, X x10, C1159m c1159m) throws Throwable {
        f0 f0Var2;
        Object objF = f0Var.f(obj);
        C1163q c1163qD = abstractC1160n.d(obj);
        while (x10.E() != Integer.MAX_VALUE) {
            try {
                f0Var2 = f0Var;
                AbstractC1160n abstractC1160n2 = abstractC1160n;
                X x11 = x10;
                C1159m c1159m2 = c1159m;
                try {
                    if (!m(x11, c1159m2, abstractC1160n2, c1163qD, f0Var2, objF)) {
                        f0Var2.o(obj, objF);
                        return;
                    }
                    x10 = x11;
                    c1159m = c1159m2;
                    abstractC1160n = abstractC1160n2;
                    f0Var = f0Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    f0Var2.o(obj, objF);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                f0Var2 = f0Var;
            }
        }
        f0Var.o(obj, objF);
    }

    static N l(f0 f0Var, AbstractC1160n abstractC1160n, J j10) {
        return new N(f0Var, abstractC1160n, j10);
    }

    private boolean m(X x10, C1159m c1159m, AbstractC1160n abstractC1160n, C1163q c1163q, f0 f0Var, Object obj) throws C1167v {
        int iB = x10.b();
        if (iB != l0.f13354a) {
            if (l0.b(iB) != 2) {
                return x10.I();
            }
            Object objB = abstractC1160n.b(c1159m, this.f13216a, l0.a(iB));
            if (objB == null) {
                return f0Var.m(obj, x10);
            }
            abstractC1160n.h(x10, objB, c1159m, c1163q);
            return true;
        }
        Object objB2 = null;
        int iK = 0;
        AbstractC1152f abstractC1152fC = null;
        while (x10.E() != Integer.MAX_VALUE) {
            int iB2 = x10.b();
            if (iB2 == l0.f13356c) {
                iK = x10.k();
                objB2 = abstractC1160n.b(c1159m, this.f13216a, iK);
            } else if (iB2 == l0.f13357d) {
                if (objB2 != null) {
                    abstractC1160n.h(x10, objB2, c1159m, c1163q);
                } else {
                    abstractC1152fC = x10.c();
                }
            } else if (!x10.I()) {
                break;
            }
        }
        if (x10.b() != l0.f13355b) {
            throw C1167v.b();
        }
        if (abstractC1152fC != null) {
            if (objB2 != null) {
                abstractC1160n.i(abstractC1152fC, objB2, c1159m, c1163q);
            } else {
                f0Var.d(obj, iK, abstractC1152fC);
            }
        }
        return true;
    }

    private void n(f0 f0Var, Object obj, m0 m0Var) {
        f0Var.s(f0Var.g(obj), m0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void a(Object obj, Object obj2) {
        a0.F(this.f13217b, obj, obj2);
        if (this.f13218c) {
            a0.D(this.f13219d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void b(Object obj, X x10, C1159m c1159m) throws Throwable {
        k(this.f13217b, this.f13219d, obj, x10, c1159m);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void c(Object obj) {
        this.f13217b.j(obj);
        this.f13219d.f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean d(Object obj) {
        return this.f13219d.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public int e(Object obj) {
        int iJ = j(this.f13217b, obj);
        return this.f13218c ? iJ + this.f13219d.c(obj).f() : iJ;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public Object f() {
        J j10 = this.f13216a;
        return j10 instanceof AbstractC1165t ? ((AbstractC1165t) j10).H() : j10.b().V();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public int g(Object obj) {
        int iHashCode = this.f13217b.g(obj).hashCode();
        return this.f13218c ? (iHashCode * 53) + this.f13219d.c(obj).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void h(Object obj, m0 m0Var) {
        Iterator itN = this.f13219d.c(obj).n();
        if (itN.hasNext()) {
            android.support.v4.media.session.b.a(((Map.Entry) itN.next()).getKey());
            throw null;
        }
        n(this.f13217b, obj, m0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public boolean i(Object obj, Object obj2) {
        if (!this.f13217b.g(obj).equals(this.f13217b.g(obj2))) {
            return false;
        }
        if (this.f13218c) {
            return this.f13219d.c(obj).equals(this.f13219d.c(obj2));
        }
        return true;
    }
}
