package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class Y1 implements InterfaceC1692q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC1627d2 f21664b = new W1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1627d2 f21665a;

    public Y1() {
        G1 g1C = G1.c();
        int i10 = C1672m2.f21745d;
        X1 x10 = new X1(g1C, f21664b);
        byte[] bArr = P1.f21490b;
        this.f21665a = x10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1692q2
    public final InterfaceC1687p2 a(Class cls) {
        int i10 = AbstractC1696r2.f21785b;
        if (!J1.class.isAssignableFrom(cls)) {
            int i11 = C1672m2.f21745d;
        }
        InterfaceC1622c2 interfaceC1622c2A = this.f21665a.a(cls);
        if (interfaceC1622c2A.k()) {
            int i12 = C1672m2.f21745d;
            return C1657j2.i(AbstractC1696r2.r(), C1.a(), interfaceC1622c2A.a());
        }
        int i13 = C1672m2.f21745d;
        return C1652i2.A(cls, interfaceC1622c2A, AbstractC1667l2.a(), U1.a(), AbstractC1696r2.r(), interfaceC1622c2A.j() + (-1) != 1 ? C1.a() : null, AbstractC1617b2.a());
    }
}
