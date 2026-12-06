package com.google.android.gms.internal.auth;

import java.util.ListIterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1593s1 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ListIterator f21342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f21343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u1 f21344c;

    C1593s1(u1 u1Var, int i10) {
        this.f21344c = u1Var;
        this.f21343b = i10;
        this.f21342a = u1Var.f21350a.listIterator(i10);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f21342a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21342a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f21342a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21342a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f21342a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21342a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
