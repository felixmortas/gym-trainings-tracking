package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
final class Z extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object f23124c;

    Z(Object obj) {
        this.f23124c = K6.m.j(obj);
    }

    @Override // com.google.common.collect.B, com.google.common.collect.AbstractC1766v
    public AbstractC1768x b() {
        return AbstractC1768x.x(this.f23124c);
    }

    @Override // com.google.common.collect.AbstractC1766v
    int c(Object[] objArr, int i10) {
        objArr[i10] = this.f23124c;
        return i10 + 1;
    }

    @Override // com.google.common.collect.AbstractC1766v, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f23124c.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC1766v
    boolean h() {
        return false;
    }

    @Override // com.google.common.collect.B, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f23124c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public c0 iterator() {
        return D.s(this.f23124c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f23124c.toString() + ']';
    }

    @Override // com.google.common.collect.B, com.google.common.collect.AbstractC1766v
    Object writeReplace() {
        return super.writeReplace();
    }
}
