package com.google.android.gms.internal.auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1558g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C1558g1 f21221c = new C1558g1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f21223b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1570k1 f21222a = new R0();

    private C1558g1() {
    }

    public static C1558g1 a() {
        return f21221c;
    }

    public final InterfaceC1567j1 b(Class cls) {
        E0.f(cls, "messageType");
        InterfaceC1567j1 interfaceC1567j1 = (InterfaceC1567j1) this.f21223b.get(cls);
        if (interfaceC1567j1 != null) {
            return interfaceC1567j1;
        }
        InterfaceC1567j1 interfaceC1567j1A = this.f21222a.a(cls);
        E0.f(cls, "messageType");
        E0.f(interfaceC1567j1A, com.amazon.device.simplesignin.a.a.a.f18363E);
        InterfaceC1567j1 interfaceC1567j2 = (InterfaceC1567j1) this.f21223b.putIfAbsent(cls, interfaceC1567j1A);
        return interfaceC1567j2 == null ? interfaceC1567j1A : interfaceC1567j2;
    }
}
