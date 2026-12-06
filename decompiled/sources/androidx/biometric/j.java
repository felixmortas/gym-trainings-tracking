package androidx.biometric;

import android.content.Context;
import android.util.Log;
import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;

/* JADX INFO: loaded from: classes.dex */
abstract class j {
    static String a(Context context, int i10) {
        if (context == null) {
            return "";
        }
        if (i10 == 1) {
            return context.getString(t.f11985d);
        }
        if (i10 != 7) {
            switch (i10) {
                case Spacing.BLOCK /* 9 */:
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    return context.getString(t.f11989h);
                case Spacing.BLOCK_START /* 11 */:
                    return context.getString(t.f11988g);
                case 12:
                    return context.getString(t.f11986e);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i10);
                    return context.getString(t.f11983b);
            }
        }
        return context.getString(t.f11987f);
    }

    static boolean b(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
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
            case 6:
            default:
                return false;
        }
    }

    static boolean c(int i10) {
        return i10 == 7 || i10 == 9;
    }
}
