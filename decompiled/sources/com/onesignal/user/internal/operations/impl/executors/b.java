package com.onesignal.user.internal.operations.impl.executors;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final d a(U7.f op, String onesignalId, com.onesignal.user.internal.jwt.c jwtTokenStore, com.onesignal.core.internal.config.impl.c identityVerificationService) {
        q.g(op, "op");
        q.g(onesignalId, "onesignalId");
        q.g(jwtTokenStore, "jwtTokenStore");
        q.g(identityVerificationService, "identityVerificationService");
        return identityVerificationService.b() ? b(op, onesignalId, jwtTokenStore, identityVerificationService.a()) : d.f26047d.a(onesignalId);
    }

    public static final d b(U7.f op, String onesignalId, com.onesignal.user.internal.jwt.c jwtTokenStore, boolean z10) {
        q.g(op, "op");
        q.g(onesignalId, "onesignalId");
        q.g(jwtTokenStore, "jwtTokenStore");
        if (!z10) {
            return d.f26047d.a(onesignalId);
        }
        String externalId = op.getExternalId();
        if (externalId != null) {
            return new d("external_id", externalId, jwtTokenStore.d(externalId));
        }
        com.onesignal.debug.internal.logging.a.f("IV active but op has null externalId; falling back to onesignal_id", null, 2, null);
        return d.f26047d.a(onesignalId);
    }

    public static final String c(U7.f op, com.onesignal.user.internal.jwt.c jwtTokenStore, boolean z10) {
        String externalId;
        q.g(op, "op");
        q.g(jwtTokenStore, "jwtTokenStore");
        if (z10 && (externalId = op.getExternalId()) != null) {
            return jwtTokenStore.d(externalId);
        }
        return null;
    }

    public static final String d(U7.f op, com.onesignal.user.internal.jwt.c jwtTokenStore, com.onesignal.core.internal.config.impl.c identityVerificationService) {
        q.g(op, "op");
        q.g(jwtTokenStore, "jwtTokenStore");
        q.g(identityVerificationService, "identityVerificationService");
        if (identityVerificationService.b()) {
            return c(op, jwtTokenStore, identityVerificationService.a());
        }
        return null;
    }

    public static final boolean e(boolean z10) {
        return z10;
    }
}
