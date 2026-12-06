package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
abstract class f0 {
    f0() {
    }

    abstract void a(Object obj, int i10, int i11);

    abstract void b(Object obj, int i10, long j10);

    abstract void c(Object obj, int i10, Object obj2);

    abstract void d(Object obj, int i10, AbstractC1152f abstractC1152f);

    abstract void e(Object obj, int i10, long j10);

    abstract Object f(Object obj);

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    final void l(Object obj, X x10) {
        while (x10.E() != Integer.MAX_VALUE && m(obj, x10)) {
        }
    }

    final boolean m(Object obj, X x10) throws C1167v {
        int iB = x10.b();
        int iA = l0.a(iB);
        int iB2 = l0.b(iB);
        if (iB2 == 0) {
            e(obj, iA, x10.M());
            return true;
        }
        if (iB2 == 1) {
            b(obj, iA, x10.a());
            return true;
        }
        if (iB2 == 2) {
            d(obj, iA, x10.c());
            return true;
        }
        if (iB2 != 3) {
            if (iB2 == 4) {
                return false;
            }
            if (iB2 != 5) {
                throw C1167v.e();
            }
            a(obj, iA, x10.d());
            return true;
        }
        Object objN = n();
        int iC = l0.c(iA, 4);
        l(objN, x10);
        if (iC != x10.b()) {
            throw C1167v.b();
        }
        c(obj, iA, r(objN));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(X x10);

    abstract Object r(Object obj);

    abstract void s(Object obj, m0 m0Var);

    abstract void t(Object obj, m0 m0Var);
}
