package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1657j2 implements InterfaceC1687p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1637f2 f21731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1716v2 f21732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f21733c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A1 f21734d;

    private C1657j2(AbstractC1716v2 abstractC1716v2, A1 a10, InterfaceC1637f2 interfaceC1637f2) {
        this.f21732b = abstractC1716v2;
        this.f21734d = a10;
        this.f21731a = interfaceC1637f2;
    }

    static C1657j2 i(AbstractC1716v2 abstractC1716v2, A1 a10, InterfaceC1637f2 interfaceC1637f2) {
        return new C1657j2(abstractC1716v2, a10, interfaceC1637f2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final int a(Object obj) {
        int iHashCode = ((J1) obj).zzc.hashCode();
        if (!this.f21733c) {
            return iHashCode;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final int b(Object obj) {
        int iB = ((J1) obj).zzc.b();
        if (!this.f21733c) {
            return iB;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void c(Object obj, G2 g10) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void d(Object obj) {
        this.f21732b.b(obj);
        this.f21734d.a(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void e(Object obj, Object obj2) {
        AbstractC1696r2.u(this.f21732b, obj, obj2);
        if (this.f21733c) {
            AbstractC1696r2.t(this.f21734d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final boolean f(Object obj, Object obj2) {
        if (!((J1) obj).zzc.equals(((J1) obj2).zzc)) {
            return false;
        }
        if (!this.f21733c) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void g(Object obj, byte[] bArr, int i10, int i11, C1626d1 c1626d1) {
        J1 j10 = (J1) obj;
        if (j10.zzc == C1720w2.c()) {
            j10.zzc = C1720w2.f();
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final boolean h(Object obj) {
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final Object o() {
        InterfaceC1637f2 interfaceC1637f2 = this.f21731a;
        return interfaceC1637f2 instanceof J1 ? ((J1) interfaceC1637f2).r() : interfaceC1637f2.b().d();
    }
}
