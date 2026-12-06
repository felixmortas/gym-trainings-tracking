package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
final class R0 implements InterfaceC1570k1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final W0 f21165b = new P0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W0 f21166a;

    public R0() {
        W0 w10;
        C1608z0 c1608z0C = C1608z0.c();
        try {
            w10 = (W0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            w10 = f21165b;
        }
        Q0 q10 = new Q0(c1608z0C, w10);
        E0.f(q10, "messageInfoFactory");
        this.f21166a = q10;
    }

    private static boolean b(V0 v10) {
        return v10.j() == 1;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1570k1
    public final InterfaceC1567j1 a(Class cls) {
        AbstractC1573l1.g(cls);
        V0 v0A = this.f21166a.a(cls);
        if (v0A.k()) {
            return B0.class.isAssignableFrom(cls) ? C1549d1.a(AbstractC1573l1.c(), AbstractC1604x0.b(), v0A.a()) : C1549d1.a(AbstractC1573l1.a(), AbstractC1604x0.a(), v0A.a());
        }
        if (B0.class.isAssignableFrom(cls)) {
            return b(v0A) ? C1543b1.t(cls, v0A, AbstractC1555f1.b(), O0.d(), AbstractC1573l1.c(), AbstractC1604x0.b(), U0.b()) : C1543b1.t(cls, v0A, AbstractC1555f1.b(), O0.d(), AbstractC1573l1.c(), null, U0.b());
        }
        return b(v0A) ? C1543b1.t(cls, v0A, AbstractC1555f1.a(), O0.c(), AbstractC1573l1.a(), AbstractC1604x0.a(), U0.a()) : C1543b1.t(cls, v0A, AbstractC1555f1.a(), O0.c(), AbstractC1573l1.b(), null, U0.a());
    }
}
