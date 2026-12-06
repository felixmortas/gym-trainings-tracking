package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class a0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f23127a;

    a0(Iterator it) {
        this.f23127a = (Iterator) K6.m.j(it);
    }

    abstract Object b(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23127a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return b(this.f23127a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f23127a.remove();
    }
}
