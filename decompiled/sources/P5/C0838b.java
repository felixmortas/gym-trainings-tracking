package P5;

import S5.AbstractC0903o;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.Spacing;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;

/* JADX INFO: renamed from: P5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0838b extends T5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f5743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f5745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0838b f5742e = new C0838b(0);
    public static final Parcelable.Creator<C0838b> CREATOR = new t();

    C0838b(int i10, int i11, PendingIntent pendingIntent, String str) {
        this.f5743a = i10;
        this.f5744b = i11;
        this.f5745c = pendingIntent;
        this.f5746d = str;
    }

    static String x(int i10) {
        if (i10 == 99) {
            return "UNFINISHED";
        }
        if (i10 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i10) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case Spacing.BLOCK /* 9 */:
                return "SERVICE_INVALID";
            case Spacing.BLOCK_END /* 10 */:
                return "DEVELOPER_ERROR";
            case Spacing.BLOCK_START /* 11 */:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i10) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case SentryLockReason.ANY /* 15 */:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i10 + ")";
                }
        }
    }

    public int d() {
        return this.f5744b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0838b)) {
            return false;
        }
        C0838b c0838b = (C0838b) obj;
        return this.f5744b == c0838b.f5744b && AbstractC0903o.a(this.f5745c, c0838b.f5745c) && AbstractC0903o.a(this.f5746d, c0838b.f5746d);
    }

    public int hashCode() {
        return AbstractC0903o.b(Integer.valueOf(this.f5744b), this.f5745c, this.f5746d);
    }

    public String j() {
        return this.f5746d;
    }

    public PendingIntent o() {
        return this.f5745c;
    }

    public String toString() {
        AbstractC0903o.a aVarC = AbstractC0903o.c(this);
        aVarC.a("statusCode", x(this.f5744b));
        aVarC.a("resolution", this.f5745c);
        aVarC.a("message", this.f5746d);
        return aVarC.toString();
    }

    public boolean v() {
        return (this.f5744b == 0 || this.f5745c == null) ? false : true;
    }

    public boolean w() {
        return this.f5744b == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f5743a;
        int iA = T5.c.a(parcel);
        T5.c.h(parcel, 1, i11);
        T5.c.h(parcel, 2, d());
        T5.c.l(parcel, 3, o(), i10, false);
        T5.c.m(parcel, 4, j(), false);
        T5.c.b(parcel, iA);
    }

    public C0838b(int i10) {
        this(i10, null, null);
    }

    public C0838b(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public C0838b(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str);
    }
}
