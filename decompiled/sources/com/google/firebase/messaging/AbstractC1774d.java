package com.google.firebase.messaging;

import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.hermes.intl.Constants;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.concurrent.atomic.AtomicInteger;
import p031c2.AbstractC1293i;

/* JADX INFO: renamed from: com.google.firebase.messaging.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1774d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f23505a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: renamed from: com.google.firebase.messaging.d$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.core.app.l.e f23506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23508c;

        a(androidx.core.app.l.e eVar, String str, int i10) {
            this.f23506a = eVar;
            this.f23507b = str;
            this.f23508c = i10;
        }
    }

    private static PendingIntent a(Context context, J j10, String str, PackageManager packageManager) {
        Intent intentF = f(str, j10, packageManager);
        if (intentF == null) {
            return null;
        }
        intentF.addFlags(67108864);
        intentF.putExtras(j10.y());
        if (q(j10)) {
            intentF.putExtra("gcm.n.analytics_data", j10.x());
        }
        return PendingIntent.getActivity(context, g(), intentF, l(1073741824));
    }

    private static PendingIntent b(Context context, Context context2, J j10) {
        if (q(j10)) {
            return c(context, context2, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(j10.x()));
        }
        return null;
    }

    private static PendingIntent c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, g(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", intent), l(1073741824));
    }

    public static a d(Context context, Context context2, J j10, String str, Bundle bundle) {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        androidx.core.app.l.e eVar = new androidx.core.app.l.e(context2, str);
        String strN = j10.n(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strN)) {
            eVar.r(strN);
        }
        String strN2 = j10.n(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strN2)) {
            eVar.q(strN2);
            eVar.P(new androidx.core.app.l.c().h(strN2));
        }
        eVar.L(m(packageManager, resources, packageName, j10.p("gcm.n.icon"), bundle));
        Uri uriN = n(packageName, j10, resources);
        if (uriN != null) {
            eVar.O(uriN);
        }
        eVar.p(a(context, j10, packageName, packageManager));
        PendingIntent pendingIntentB = b(context, context2, j10);
        if (pendingIntentB != null) {
            eVar.t(pendingIntentB);
        }
        Integer numH = h(context2, j10.p("gcm.n.color"), bundle);
        if (numH != null) {
            eVar.m(numH.intValue());
        }
        eVar.h(!j10.a("gcm.n.sticky"));
        eVar.C(j10.a("gcm.n.local_only"));
        String strP = j10.p("gcm.n.ticker");
        if (strP != null) {
            eVar.R(strP);
        }
        Integer numM = j10.m();
        if (numM != null) {
            eVar.G(numM.intValue());
        }
        Integer numR = j10.r();
        if (numR != null) {
            eVar.V(numR.intValue());
        }
        Integer numL = j10.l();
        if (numL != null) {
            eVar.D(numL.intValue());
        }
        Long lJ = j10.j("gcm.n.event_time");
        if (lJ != null) {
            eVar.K(true);
            eVar.W(lJ.longValue());
        }
        long[] jArrQ = j10.q();
        if (jArrQ != null) {
            eVar.U(jArrQ);
        }
        int[] iArrE = j10.e();
        if (iArrE != null) {
            eVar.B(iArrE[0], iArrE[1], iArrE[2]);
        }
        eVar.s(i(j10));
        return new a(eVar, o(j10), 0);
    }

    static a e(Context context, J j10) {
        Bundle bundleJ = j(context.getPackageManager(), context.getPackageName());
        return d(context, context, j10, k(context, j10.k(), bundleJ), bundleJ);
    }

    private static Intent f(String str, J j10, PackageManager packageManager) {
        String strP = j10.p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strP)) {
            Intent intent = new Intent(strP);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriF = j10.f();
        if (uriF != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriF);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    private static int g() {
        return f23505a.incrementAndGet();
    }

    private static Integer h(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i10 == 0) {
            return null;
        }
        try {
            return Integer.valueOf(androidx.core.content.c.c(context, i10));
        } catch (Resources.NotFoundException unused2) {
            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int i(J j10) {
        boolean zA = j10.a("gcm.n.default_sound");
        ?? r10 = zA;
        if (j10.a("gcm.n.default_vibrate_timings")) {
            r10 = (zA ? 1 : 0) | 2;
        }
        return j10.a("gcm.n.default_light_settings") ? r10 | 4 : r10;
    }

    private static Bundle j(PackageManager packageManager, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e10);
        }
        return Bundle.EMPTY;
    }

    public static String k(Context context, String str, Bundle bundle) {
        String string;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (notificationManager.getNotificationChannel(str) != null) {
                    return str;
                }
                Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (TextUtils.isEmpty(string2)) {
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                if (notificationManager.getNotificationChannel(string2) != null) {
                    return string2;
                }
                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                if (identifier == 0) {
                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                notificationManager.createNotificationChannel(AbstractC1293i.a("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static int l(int i10) {
        return i10 | 67108864;
    }

    private static int m(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && p(resources, identifier2)) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i10 == 0 || !p(resources, i10)) {
            try {
                i10 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e10) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e10);
            }
        }
        return (i10 == 0 || !p(resources, i10)) ? R.drawable.sym_def_app_icon : i10;
    }

    private static Uri n(String str, J j10, Resources resources) {
        String strO = j10.o();
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        if (Constants.COLLATION_DEFAULT.equals(strO) || resources.getIdentifier(strO, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strO);
    }

    private static String o(J j10) {
        String strP = j10.p("gcm.n.tag");
        if (!TextUtils.isEmpty(strP)) {
            return strP;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    private static boolean p(Resources resources, int i10) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!AbstractC1773c.a(resources.getDrawable(i10, null))) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i10);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i10 + ", treating it as an invalid icon");
            return false;
        }
    }

    static boolean q(J j10) {
        return j10.a("google.c.a.e");
    }
}
