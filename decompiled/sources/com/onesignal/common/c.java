package com.onesignal.common;

import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f23648a = new c();

    private c() {
    }

    public final String a() {
        return "local-" + UUID.randomUUID();
    }

    public final boolean b(String id) {
        kotlin.jvm.internal.q.g(id, "id");
        return Rb.m.I(id, "local-", false, 2, null);
    }
}
