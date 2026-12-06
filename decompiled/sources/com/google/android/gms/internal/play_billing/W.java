package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class W extends N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final N f21654f = new W(new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient Object[] f21655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f21656e;

    W(Object[] objArr, int i10) {
        this.f21655d = objArr;
        this.f21656e = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.N, com.google.android.gms.internal.play_billing.K
    final int b(Object[] objArr, int i10) {
        Object[] objArr2 = this.f21655d;
        int i11 = this.f21656e;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final int c() {
        return this.f21656e;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final int e() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        A.a(i10, this.f21656e, "index");
        Object obj = this.f21655d[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final Object[] h() {
        return this.f21655d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21656e;
    }
}
