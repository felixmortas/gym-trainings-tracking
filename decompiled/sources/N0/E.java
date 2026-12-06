package N0;

import p152l0.O;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p282v0.D[] f4950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x[] f4951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f4952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4953e;

    public E(p282v0.D[] dArr, x[] xVarArr, O o10, Object obj) {
        AbstractC2240a.a(dArr.length == xVarArr.length);
        this.f4950b = dArr;
        this.f4951c = (x[]) xVarArr.clone();
        this.f4952d = o10;
        this.f4953e = obj;
        this.f4949a = dArr.length;
    }

    public boolean a(E e10) {
        if (e10 == null || e10.f4951c.length != this.f4951c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f4951c.length; i10++) {
            if (!b(e10, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(E e10, int i10) {
        return e10 != null && N.c(this.f4950b[i10], e10.f4950b[i10]) && N.c(this.f4951c[i10], e10.f4951c[i10]);
    }

    public boolean c(int i10) {
        return this.f4950b[i10] != null;
    }
}
