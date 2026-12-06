package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1590r1 extends AbstractC1582o1 {
    C1590r1() {
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1582o1
    final /* synthetic */ Object a(Object obj) {
        return ((B0) obj).zzc;
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1582o1
    final /* bridge */ /* synthetic */ Object b(Object obj, Object obj2) {
        C1585p1 c1585p1 = (C1585p1) obj2;
        return c1585p1.equals(C1585p1.a()) ? obj : C1585p1.b((C1585p1) obj, c1585p1);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1582o1
    final /* synthetic */ Object c() {
        return C1585p1.c();
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1582o1
    final /* bridge */ /* synthetic */ void d(Object obj, int i10, long j10) {
        ((C1585p1) obj).f(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1582o1
    final void e(Object obj) {
        ((B0) obj).zzc.d();
    }

    @Override // com.google.android.gms.internal.auth.AbstractC1582o1
    final /* synthetic */ void f(Object obj, Object obj2) {
        ((B0) obj).zzc = (C1585p1) obj2;
    }
}
