package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class b0 extends a0 implements ListIterator {
    b0(ListIterator listIterator) {
        super(listIterator);
    }

    private ListIterator d() {
        return (ListIterator) this.f23127a;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return d().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return d().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b(d().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return d().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
