package p102h3;

import A4.a;
import Rb.m;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.facebook.M;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.q;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f29331a = new h();

    private h() {
    }

    public static final String c() {
        Context contextM = M.m();
        try {
            String str = contextM.getPackageManager().getPackageInfo(contextM.getPackageName(), 0).versionName;
            q.f(str, "{\n      val packageInfo …ageInfo.versionName\n    }");
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static final View d(Activity activity) {
        if (a.c(h.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            a.b(th, h.class);
            return null;
        }
    }

    public static final boolean e() {
        String FINGERPRINT = Build.FINGERPRINT;
        q.f(FINGERPRINT, "FINGERPRINT");
        if (m.I(FINGERPRINT, "generic", false, 2, null)) {
            return true;
        }
        q.f(FINGERPRINT, "FINGERPRINT");
        if (m.I(FINGERPRINT, "unknown", false, 2, null)) {
            return true;
        }
        String MODEL = Build.MODEL;
        q.f(MODEL, "MODEL");
        if (m.N(MODEL, "google_sdk", false, 2, null)) {
            return true;
        }
        q.f(MODEL, "MODEL");
        if (m.N(MODEL, "Emulator", false, 2, null)) {
            return true;
        }
        q.f(MODEL, "MODEL");
        if (m.N(MODEL, "Android SDK built for x86", false, 2, null)) {
            return true;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        q.f(MANUFACTURER, "MANUFACTURER");
        if (m.N(MANUFACTURER, "Genymotion", false, 2, null)) {
            return true;
        }
        String BRAND = Build.BRAND;
        q.f(BRAND, "BRAND");
        if (m.I(BRAND, "generic", false, 2, null)) {
            String DEVICE = Build.DEVICE;
            q.f(DEVICE, "DEVICE");
            if (m.I(DEVICE, "generic", false, 2, null)) {
                return true;
            }
        }
        return q.b("google_sdk", Build.PRODUCT);
    }

    public static final double f(String str) {
        try {
            Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            return NumberFormat.getNumberInstance(Y.B()).parse(matcher.group(0)).doubleValue();
        } catch (ParseException unused) {
            return 0.0d;
        }
    }

    public static final void a() {
    }

    public static final void b() {
    }
}
