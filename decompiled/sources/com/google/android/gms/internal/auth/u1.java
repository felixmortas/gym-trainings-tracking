package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends AbstractList implements RandomAccess, I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final I0 f21350a;

    public u1(I0 i10) {
        this.f21350a = i10;
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final List d() {
        return this.f21350a.d();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((H0) this.f21350a).get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C1596t1(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new C1593s1(this, i10);
    }

    @Override // com.google.android.gms.internal.auth.I0
    public final I0 o() {
        return this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21350a.size();
    }
}
