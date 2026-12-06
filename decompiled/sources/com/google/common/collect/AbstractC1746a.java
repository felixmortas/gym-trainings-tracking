package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1746a extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23126b;

    protected AbstractC1746a(int i10, int i11) {
        K6.m.m(i11, i10);
        this.f23125a = i10;
        this.f23126b = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f23126b < this.f23125a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f23126b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f23126b;
        this.f23126b = i10 + 1;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f23126b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f23126b - 1;
        this.f23126b = i10;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f23126b - 1;
    }
}
