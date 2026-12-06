package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
abstract class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final T0 f21172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final T0 f21173b;

    static {
        T0 t10;
        try {
            t10 = (T0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            t10 = null;
        }
        f21172a = t10;
        f21173b = new T0();
    }

    static T0 a() {
        return f21172a;
    }

    static T0 b() {
        return f21173b;
    }
}
