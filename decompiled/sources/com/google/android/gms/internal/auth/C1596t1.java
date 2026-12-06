package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1596t1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f21346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u1 f21347b;

    C1596t1(u1 u1Var) {
        this.f21347b = u1Var;
        this.f21346a = u1Var.f21350a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21346a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f21346a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
