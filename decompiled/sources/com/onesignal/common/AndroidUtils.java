package com.onesignal.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.UserManager;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Keep;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class AndroidUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AndroidUtils f23642a = new AndroidUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f23643b = Build.VERSION.SDK_INT;

    public enum a {
        DATA("data"),
        HTTPS("https"),
        HTTP("http");

        private final String text;
        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
        public static final C0392a Companion = new C0392a(null);

        /* JADX INFO: renamed from: com.onesignal.common.AndroidUtils$a$a, reason: collision with other inner class name */
        public static final class C0392a {
            public /* synthetic */ C0392a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String str) {
                for (a aVar : a.values()) {
                    if (Rb.m.x(aVar.text, str, true)) {
                        return aVar;
                    }
                }
                return null;
            }

            private C0392a() {
            }
        }

        a(String str) {
            this.text = str;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23644a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.DATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.HTTPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.HTTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23644a = iArr;
        }
    }

    private AndroidUtils() {
    }

    public final List a(List permissions, L7.f applicationService) throws PackageManager.NameNotFoundException {
        kotlin.jvm.internal.q.g(permissions, "permissions");
        kotlin.jvm.internal.q.g(applicationService, "applicationService");
        PackageInfo packageInfo = applicationService.g().getPackageManager().getPackageInfo(applicationService.g().getPackageName(), 4096);
        kotlin.jvm.internal.q.f(packageInfo, "getPackageInfo(...)");
        String[] requestedPermissions = packageInfo.requestedPermissions;
        kotlin.jvm.internal.q.f(requestedPermissions, "requestedPermissions");
        List listN = AbstractC2399p.n(Arrays.copyOf(requestedPermissions, requestedPermissions.length));
        ArrayList arrayList = new ArrayList();
        for (Object obj : permissions) {
            if (listN.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void b(Activity activity) {
        kotlin.jvm.internal.q.g(activity, "activity");
        if (activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        activity.finish();
    }

    public final int c() {
        return f23643b;
    }

    public final String d(Context context) {
        Integer numValueOf;
        kotlin.jvm.internal.q.g(context, "context");
        try {
            numValueOf = Integer.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.toString();
        }
        return null;
    }

    public final String e(Context context, String str) {
        kotlin.jvm.internal.q.g(context, "context");
        Bundle bundleG = g(context);
        if (bundleG != null) {
            return bundleG.getString(str);
        }
        return null;
    }

    public final boolean f(Context context, String str) {
        kotlin.jvm.internal.q.g(context, "context");
        Bundle bundleG = g(context);
        if (bundleG != null) {
            return bundleG.getBoolean(str);
        }
        return false;
    }

    public final Bundle g(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            kotlin.jvm.internal.q.f(applicationInfo, "getApplicationInfo(...)");
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException e10) {
            com.onesignal.debug.internal.logging.a.e("Manifest application info not found", e10);
            return null;
        }
    }

    public final int h(int i10, int i11) {
        return new Random().nextInt((i11 + 1) - i10) + i10;
    }

    public final String i(Context context, String str, String str2) {
        kotlin.jvm.internal.q.g(context, "context");
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "string", context.getPackageName());
        return identifier != 0 ? resources.getString(identifier) : str2;
    }

    public final String j(Throwable throwable) {
        kotlin.jvm.internal.q.g(throwable, "throwable");
        return k(throwable).getMessage();
    }

    public final Throwable k(Throwable subjectThrowable) {
        kotlin.jvm.internal.q.g(subjectThrowable, "subjectThrowable");
        while (subjectThrowable.getCause() != null && subjectThrowable.getCause() != subjectThrowable) {
            subjectThrowable = subjectThrowable.getCause();
            kotlin.jvm.internal.q.d(subjectThrowable);
        }
        return subjectThrowable;
    }

    public final int l(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            kotlin.jvm.internal.q.f(applicationInfo, "getApplicationInfo(...)");
            return applicationInfo.targetSdkVersion;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return 21;
        }
    }

    public final boolean m(Activity activity, int i10) {
        kotlin.jvm.internal.q.g(activity, "activity");
        try {
            return (activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).configChanges & i10) != 0;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public final boolean n() {
        return true;
    }

    public final boolean o(String permission, boolean z10, L7.f applicationService) {
        kotlin.jvm.internal.q.g(permission, "permission");
        kotlin.jvm.internal.q.g(applicationService, "applicationService");
        try {
            PackageInfo packageInfo = applicationService.g().getPackageManager().getPackageInfo(applicationService.g().getPackageName(), 4096);
            kotlin.jvm.internal.q.f(packageInfo, "getPackageInfo(...)");
            String[] requestedPermissions = packageInfo.requestedPermissions;
            kotlin.jvm.internal.q.f(requestedPermissions, "requestedPermissions");
            if (AbstractC2399p.n(Arrays.copyOf(requestedPermissions, requestedPermissions.length)).contains(permission)) {
                return (z10 && androidx.core.content.c.a(applicationService.g(), permission) == -1) ? false : true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    @Keep
    public final boolean opaqueHasClass(Class<?> _class) {
        kotlin.jvm.internal.q.g(_class, "_class");
        return true;
    }

    public final boolean p(Activity activity) {
        kotlin.jvm.internal.q.g(activity, "activity");
        boolean z10 = activity.getWindow().getDecorView().getApplicationWindowToken() != null;
        View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.q.f(decorView, "getDecorView(...)");
        return z10 && (decorView.getRootWindowInsets() != null);
    }

    public final boolean q(Context appContext) {
        kotlin.jvm.internal.q.g(appContext, "appContext");
        Object systemService = appContext.getSystemService(SentryBaseEvent.JsonKeys.USER);
        UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
        if (userManager != null) {
            return userManager.isUserUnlocked();
        }
        return true;
    }

    public final boolean r() {
        return kotlin.jvm.internal.q.b(Thread.currentThread(), Looper.getMainLooper().getThread());
    }

    public final boolean s(String str) {
        return !TextUtils.isEmpty(str);
    }

    public final boolean t(String str) {
        return (str == null || new Rb.j("^[0-9]").d(str)) ? false : true;
    }

    public final void u(Context appContext, Uri uri) {
        kotlin.jvm.internal.q.g(appContext, "appContext");
        kotlin.jvm.internal.q.g(uri, "uri");
        appContext.startActivity(w(uri));
    }

    public final void v(Context appContext, String url) {
        kotlin.jvm.internal.q.g(appContext, "appContext");
        kotlin.jvm.internal.q.g(url, "url");
        int length = url.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.q.i(url.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        Uri uri = Uri.parse(url.subSequence(i10, length + 1).toString());
        kotlin.jvm.internal.q.f(uri, "parse(...)");
        u(appContext, uri);
    }

    public final Intent w(Uri uri) {
        Intent intentMakeMainSelectorActivity;
        kotlin.jvm.internal.q.g(uri, "uri");
        a aVarA = uri.getScheme() != null ? a.Companion.a(uri.getScheme()) : null;
        if (aVarA == null) {
            aVarA = a.HTTP;
            String string = uri.toString();
            kotlin.jvm.internal.q.f(string, "toString(...)");
            if (!Rb.m.N(string, "://", false, 2, null)) {
                uri = Uri.parse("http://" + uri);
                kotlin.jvm.internal.q.f(uri, "parse(...)");
            }
        }
        int i10 = b.f23644a[aVarA.ordinal()];
        if (i10 != 1) {
            intentMakeMainSelectorActivity = (i10 == 2 || i10 != 3) ? new Intent("android.intent.action.VIEW", uri) : new Intent("android.intent.action.VIEW", uri);
        } else {
            intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
            kotlin.jvm.internal.q.f(intentMakeMainSelectorActivity, "makeMainSelectorActivity(...)");
            intentMakeMainSelectorActivity.setData(uri);
        }
        intentMakeMainSelectorActivity.addFlags(268435456);
        return intentMakeMainSelectorActivity;
    }
}
