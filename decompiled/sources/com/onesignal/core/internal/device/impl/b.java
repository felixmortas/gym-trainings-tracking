package com.onesignal.core.internal.device.impl;

import Ab.d;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Q7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W7.a f23965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f23966b;

    static final class a extends r implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            String strA = W7.a.C0184a.a(b.this.f23965a, "OneSignal", "PREFS_OS_INSTALL_ID", null, 4, null);
            if (strA != null) {
                return UUID.fromString(strA);
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            b.this.f23965a.f("OneSignal", "PREFS_OS_INSTALL_ID", uuidRandomUUID.toString());
            return uuidRandomUUID;
        }
    }

    public b(W7.a _prefs) {
        q.g(_prefs, "_prefs");
        this.f23965a = _prefs;
        this.f23966b = k.a(new a());
    }

    private final UUID c() {
        Object value = this.f23966b.getValue();
        q.f(value, "getValue(...)");
        return (UUID) value;
    }

    @Override // Q7.b
    public Object a(d dVar) {
        return c();
    }
}
