package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1604x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1600v0 f21356a = new C1602w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1600v0 f21357b;

    static {
        AbstractC1600v0 abstractC1600v0;
        try {
            abstractC1600v0 = (AbstractC1600v0) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC1600v0 = null;
        }
        f21357b = abstractC1600v0;
    }

    static AbstractC1600v0 a() {
        AbstractC1600v0 abstractC1600v0 = f21357b;
        if (abstractC1600v0 != null) {
            return abstractC1600v0;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC1600v0 b() {
        return f21356a;
    }
}
