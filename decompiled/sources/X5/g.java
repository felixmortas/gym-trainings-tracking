package X5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import io.sentry.SentryBaseEvent;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f9487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f9488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f9489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f9490d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f9490d == null) {
            boolean z10 = false;
            if (j.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z10 = true;
            }
            f9490d = Boolean.valueOf(z10);
        }
        return f9490d.booleanValue();
    }

    public static boolean b() {
        int i10 = P5.m.f5762a;
        return SentryBaseEvent.JsonKeys.USER.equals(Build.TYPE);
    }

    public static boolean c(Context context) {
        return g(context.getPackageManager());
    }

    public static boolean d(Context context) {
        if (c(context) && !j.g()) {
            return true;
        }
        if (e(context)) {
            return !j.h() || j.k();
        }
        return false;
    }

    public static boolean e(Context context) {
        if (f9488b == null) {
            boolean z10 = false;
            if (j.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z10 = true;
            }
            f9488b = Boolean.valueOf(z10);
        }
        return f9488b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f9489c == null) {
            boolean z10 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z10 = false;
            }
            f9489c = Boolean.valueOf(z10);
        }
        return f9489c.booleanValue();
    }

    public static boolean g(PackageManager packageManager) {
        if (f9487a == null) {
            boolean z10 = false;
            if (j.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z10 = true;
            }
            f9487a = Boolean.valueOf(z10);
        }
        return f9487a.booleanValue();
    }
}
