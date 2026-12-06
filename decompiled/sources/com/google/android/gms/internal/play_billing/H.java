package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class H extends AbstractC1630e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21451b;

    protected H(int i10, int i11) {
        A.b(i11, i10, "index");
        this.f21450a = i10;
        this.f21451b = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f21451b < this.f21450a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21451b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f21451b;
        this.f21451b = i10 + 1;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21451b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f21451b - 1;
        this.f21451b = i10;
        return b(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21451b - 1;
    }
}
