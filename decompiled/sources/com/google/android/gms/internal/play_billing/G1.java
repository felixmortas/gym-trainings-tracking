package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class G1 implements InterfaceC1627d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G1 f21449a = new G1();

    private G1() {
    }

    public static G1 c() {
        return f21449a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1627d2
    public final InterfaceC1622c2 a(Class cls) {
        if (!J1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC1622c2) J1.q(cls.asSubclass(J1.class)).j(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1627d2
    public final boolean b(Class cls) {
        return J1.class.isAssignableFrom(cls);
    }
}
