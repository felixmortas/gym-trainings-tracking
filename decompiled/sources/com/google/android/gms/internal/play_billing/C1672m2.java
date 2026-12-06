package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1672m2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C1672m2 f21744c = new C1672m2();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f21745d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f21747b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1692q2 f21746a = new Y1();

    private C1672m2() {
    }

    public static C1672m2 a() {
        return f21744c;
    }

    public final InterfaceC1687p2 b(Class cls) {
        P1.c(cls, "messageType");
        ConcurrentMap concurrentMap = this.f21747b;
        InterfaceC1687p2 interfaceC1687p2A = (InterfaceC1687p2) concurrentMap.get(cls);
        if (interfaceC1687p2A == null) {
            interfaceC1687p2A = this.f21746a.a(cls);
            P1.c(cls, "messageType");
            InterfaceC1687p2 interfaceC1687p2 = (InterfaceC1687p2) concurrentMap.putIfAbsent(cls, interfaceC1687p2A);
            if (interfaceC1687p2 != null) {
                return interfaceC1687p2;
            }
        }
        return interfaceC1687p2A;
    }
}
