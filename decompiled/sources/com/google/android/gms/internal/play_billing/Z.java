package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class Z extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Q f21672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient N f21673d;

    Z(Q q10, N n10) {
        this.f21672c = q10;
        this.f21673d = n10;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final int b(Object[] objArr, int i10) {
        return this.f21673d.b(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.K, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f21672c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.S, com.google.android.gms.internal.play_billing.K
    public final N f() {
        return this.f21673d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f21673d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f21672c.size();
    }
}
