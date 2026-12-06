package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1555f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C1552e1 f21217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C1552e1 f21218b;

    static {
        C1552e1 c1552e1;
        try {
            c1552e1 = (C1552e1) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c1552e1 = null;
        }
        f21217a = c1552e1;
        f21218b = new C1552e1();
    }

    static C1552e1 a() {
        return f21217a;
    }

    static C1552e1 b() {
        return f21218b;
    }
}
