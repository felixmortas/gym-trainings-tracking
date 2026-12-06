package p122i9;

import android.net.NetworkInfo;
import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;

/* JADX INFO: loaded from: classes2.dex */
public enum a {
    CG_2G("2g"),
    CG_3G("3g"),
    CG_4G("4g"),
    CG_5G("5g");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29604a;

    a(String str) {
        this.f29604a = str;
    }

    public static a b(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return null;
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == 20) {
            return CG_5G;
        }
        switch (subtype) {
            case 1:
            case 2:
            case 4:
            case 7:
            case Spacing.BLOCK_START /* 11 */:
                return CG_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case 12:
            case 14:
                return CG_3G;
            case 13:
            case SentryLockReason.ANY /* 15 */:
                return CG_4G;
            default:
                return null;
        }
    }
}
