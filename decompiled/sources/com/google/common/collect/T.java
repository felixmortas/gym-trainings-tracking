package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
final class T extends B {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object[] f23110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final T f23111i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f23112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f23113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient Object[] f23114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f23115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f23116g;

    static {
        Object[] objArr = new Object[0];
        f23110h = objArr;
        f23111i = new T(objArr, 0, objArr, 0, 0);
    }

    T(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f23112c = objArr;
        this.f23113d = i10;
        this.f23114e = objArr2;
        this.f23115f = i11;
        this.f23116g = i12;
    }

    @Override // com.google.common.collect.AbstractC1766v
    int c(Object[] objArr, int i10) {
        System.arraycopy(this.f23112c, 0, objArr, i10, this.f23116g);
        return i10 + this.f23116g;
    }

    @Override // com.google.common.collect.AbstractC1766v, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f23114e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iC = AbstractC1765u.c(obj);
        while (true) {
            int i10 = iC & this.f23115f;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iC = i10 + 1;
        }
    }

    @Override // com.google.common.collect.AbstractC1766v
    Object[] e() {
        return this.f23112c;
    }

    @Override // com.google.common.collect.AbstractC1766v
    int f() {
        return this.f23116g;
    }

    @Override // com.google.common.collect.AbstractC1766v
    int g() {
        return 0;
    }

    @Override // com.google.common.collect.AbstractC1766v
    boolean h() {
        return false;
    }

    @Override // com.google.common.collect.B, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f23113d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public c0 iterator() {
        return b().iterator();
    }

    @Override // com.google.common.collect.B
    AbstractC1768x s() {
        return AbstractC1768x.m(this.f23112c, this.f23116g);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f23116g;
    }

    @Override // com.google.common.collect.B
    boolean t() {
        return true;
    }

    @Override // com.google.common.collect.B, com.google.common.collect.AbstractC1766v
    Object writeReplace() {
        return super.writeReplace();
    }
}
