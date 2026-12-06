package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1663k3 implements M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final M1 f21736a = new C1663k3();

    private C1663k3() {
    }

    @Override // com.google.android.gms.internal.play_billing.M1
    public final boolean d(int i10) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case Spacing.BLOCK_START /* 11 */:
            case 12:
            case 13:
            case 17:
            case 18:
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 20:
                return true;
            case 14:
            case SentryLockReason.ANY /* 15 */:
            case 16:
            default:
                return false;
        }
    }
}
