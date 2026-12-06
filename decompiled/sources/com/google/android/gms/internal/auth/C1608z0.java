package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1608z0 implements W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C1608z0 f21362a = new C1608z0();

    private C1608z0() {
    }

    public static C1608z0 c() {
        return f21362a;
    }

    @Override // com.google.android.gms.internal.auth.W0
    public final V0 a(Class cls) {
        if (!B0.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (V0) B0.b(cls.asSubclass(B0.class)).i(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.auth.W0
    public final boolean b(Class cls) {
        return B0.class.isAssignableFrom(cls);
    }
}
