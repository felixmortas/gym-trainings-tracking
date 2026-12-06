package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O implements Comparator {
    protected O() {
    }

    public static O b(Comparator comparator) {
        return comparator instanceof O ? (O) comparator : new C1760o(comparator);
    }

    public static O d() {
        return L.f23092a;
    }

    public O a(Comparator comparator) {
        return new C1762q(this, (Comparator) K6.m.j(comparator));
    }

    public AbstractC1768x c(Iterable iterable) {
        return AbstractC1768x.C(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    O e() {
        return f(H.e());
    }

    public O f(K6.f fVar) {
        return new C1755j(fVar, this);
    }

    public O g() {
        return new V(this);
    }
}
