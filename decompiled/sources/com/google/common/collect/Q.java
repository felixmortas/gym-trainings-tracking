package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class Q extends AbstractC1768x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AbstractC1768x f23093e = new Q(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f23094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f23095d;

    Q(Object[] objArr, int i10) {
        this.f23094c = objArr;
        this.f23095d = i10;
    }

    @Override // com.google.common.collect.AbstractC1768x, com.google.common.collect.AbstractC1766v
    int c(Object[] objArr, int i10) {
        System.arraycopy(this.f23094c, 0, objArr, i10, this.f23095d);
        return i10 + this.f23095d;
    }

    @Override // com.google.common.collect.AbstractC1766v
    Object[] e() {
        return this.f23094c;
    }

    @Override // com.google.common.collect.AbstractC1766v
    int f() {
        return this.f23095d;
    }

    @Override // com.google.common.collect.AbstractC1766v
    int g() {
        return 0;
    }

    @Override // java.util.List
    public Object get(int i10) {
        K6.m.h(i10, this.f23095d);
        Object obj = this.f23094c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.AbstractC1766v
    boolean h() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f23095d;
    }

    @Override // com.google.common.collect.AbstractC1768x, com.google.common.collect.AbstractC1766v
    Object writeReplace() {
        return super.writeReplace();
    }
}
