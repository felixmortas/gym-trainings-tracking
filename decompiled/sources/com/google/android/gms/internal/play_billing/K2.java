package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import io.sentry.SentryLockReason;

/* JADX INFO: loaded from: classes2.dex */
final class K2 implements M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final M1 f21460a = new K2();

    private K2() {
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
            case 14:
            case SentryLockReason.ANY /* 15 */:
                return true;
            default:
                switch (i10) {
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    case 30:
                    case 31:
                    case com.amazon.c.a.a.c.f18035h /* 32 */:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                        return true;
                    default:
                        return false;
                }
        }
    }
}
