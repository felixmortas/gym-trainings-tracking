package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1610a0 extends N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Object[] f21677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f21678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f21679f;

    C1610a0(Object[] objArr, int i10, int i11) {
        this.f21677d = objArr;
        this.f21678e = i10;
        this.f21679f = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        A.a(i10, this.f21679f, "index");
        Object obj = this.f21677d[i10 + i10 + this.f21678e];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21679f;
    }
}
