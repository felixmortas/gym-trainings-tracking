package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1549d1 implements InterfaceC1567j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y0 f21211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1582o1 f21212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1600v0 f21213c;

    private C1549d1(AbstractC1582o1 abstractC1582o1, AbstractC1600v0 abstractC1600v0, Y0 y10) {
        this.f21212b = abstractC1582o1;
        this.f21213c = abstractC1600v0;
        this.f21211a = y10;
    }

    static C1549d1 a(AbstractC1582o1 abstractC1582o1, AbstractC1600v0 abstractC1600v0, Y0 y10) {
        return new C1549d1(abstractC1582o1, abstractC1600v0, y10);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final int b(Object obj) {
        return this.f21212b.a(obj).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final void c(Object obj) {
        this.f21212b.e(obj);
        this.f21213c.b(obj);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final boolean d(Object obj, Object obj2) {
        return this.f21212b.a(obj).equals(this.f21212b.a(obj2));
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final void e(Object obj, byte[] bArr, int i10, int i11, C1548d0 c1548d0) {
        B0 b10 = (B0) obj;
        if (b10.zzc == C1585p1.a()) {
            b10.zzc = C1585p1.c();
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final void f(Object obj, Object obj2) {
        AbstractC1573l1.f(this.f21212b, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final boolean g(Object obj) {
        this.f21213c.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final Object l() {
        return ((A0) ((B0) this.f21211a).i(5, null, null)).d();
    }
}
