package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class M extends N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final transient int f21465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient int f21466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ N f21467f;

    M(N n10, int i10, int i11) {
        Objects.requireNonNull(n10);
        this.f21467f = n10;
        this.f21465d = i10;
        this.f21466e = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final int c() {
        return this.f21467f.e() + this.f21465d + this.f21466e;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final int e() {
        return this.f21467f.e() + this.f21465d;
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        A.a(i10, this.f21466e, "index");
        return this.f21467f.get(i10 + this.f21465d);
    }

    @Override // com.google.android.gms.internal.play_billing.K
    final Object[] h() {
        return this.f21467f.h();
    }

    @Override // com.google.android.gms.internal.play_billing.N
    /* JADX INFO: renamed from: i */
    public final N subList(int i10, int i11) {
        A.d(i10, i11, this.f21466e);
        int i12 = this.f21465d;
        return this.f21467f.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21466e;
    }

    @Override // com.google.android.gms.internal.play_billing.N, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
