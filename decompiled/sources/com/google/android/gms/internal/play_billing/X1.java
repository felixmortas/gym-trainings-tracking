package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class X1 implements InterfaceC1627d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1627d2[] f21659a;

    X1(InterfaceC1627d2... interfaceC1627d2Arr) {
        this.f21659a = interfaceC1627d2Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1627d2
    public final InterfaceC1622c2 a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC1627d2 interfaceC1627d2 = this.f21659a[i10];
            if (interfaceC1627d2.b(cls)) {
                return interfaceC1627d2.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1627d2
    public final boolean b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f21659a[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
