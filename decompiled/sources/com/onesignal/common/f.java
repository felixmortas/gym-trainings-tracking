package com.onesignal.common;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f23677a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f23678b = 3;

    public enum a {
        INVALID,
        RETRYABLE,
        UNAUTHORIZED,
        MISSING,
        CONFLICT;

        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    }

    private f() {
    }

    public final int a() {
        return f23678b;
    }

    public final a b(int i10) {
        if (i10 == 409) {
            return a.CONFLICT;
        }
        if (i10 != 410) {
            if (i10 == 429) {
                return a.RETRYABLE;
            }
            switch (i10) {
                case 400:
                case 402:
                    return a.INVALID;
                case RCHTTPStatusCodes.UNAUTHORIZED /* 401 */:
                case RCHTTPStatusCodes.FORBIDDEN /* 403 */:
                    return a.UNAUTHORIZED;
                case RCHTTPStatusCodes.NOT_FOUND /* 404 */:
                    break;
                default:
                    return a.RETRYABLE;
            }
        }
        return a.MISSING;
    }
}
