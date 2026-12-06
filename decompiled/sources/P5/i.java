package P5;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.revenuecat.purchases.google.history.BillingConstants;
import io.sentry.protocol.SentryStackFrame;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f5757a = m.f5762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i f5758b = new i();

    i() {
    }

    public static i g() {
        return f5758b;
    }

    public void a(Context context) {
        m.a(context);
    }

    public Intent b(int i10) {
        return c(null, i10, null);
    }

    public Intent c(Context context, int i10, String str) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts(SentryStackFrame.JsonKeys.PACKAGE, "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && X5.g.d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("gcore_");
        sb2.append(f5757a);
        sb2.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append("-");
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append("-");
        if (context != null) {
            try {
                sb2.append(Z5.d.a(context).d(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage(BillingConstants.VENDING_PACKAGE);
        intent3.addFlags(524288);
        return intent3;
    }

    public PendingIntent d(Context context, int i10, int i11) {
        return e(context, i10, i11, null);
    }

    public PendingIntent e(Context context, int i10, int i11, String str) {
        Intent intentC = c(context, i10, str);
        if (intentC == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i11, intentC, p091g6.d.f28672a | 134217728);
    }

    public String f(int i10) {
        return m.c(i10);
    }

    public int h(Context context) {
        return i(context, f5757a);
    }

    public int i(Context context, int i10) {
        int iG = m.g(context, i10);
        if (m.h(context, iG)) {
            return 18;
        }
        return iG;
    }

    public boolean j(Context context, int i10) {
        return m.h(context, i10);
    }

    public boolean k(Context context, String str) {
        return m.k(context, str);
    }

    public boolean l(int i10) {
        return m.j(i10);
    }
}
