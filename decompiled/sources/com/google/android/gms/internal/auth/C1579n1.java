package com.google.android.gms.internal.auth;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1579n1 extends RuntimeException {
    public C1579n1(Y0 y10) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final G0 a() {
        return new G0(getMessage());
    }
}
