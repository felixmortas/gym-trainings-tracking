package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.hermes.intl.Constants;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.protocol.App;
import io.sentry.protocol.SentryThread;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2299b;
import p286v4.C2319w;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f20019a = new j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f20020b = j0.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f20021c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f20022d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f20023e = new a(true, "com.facebook.sdk.AutoInitEnabled");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f20024f = new a(true, "com.facebook.sdk.AutoLogAppEventsEnabled");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f20025g = new a(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f20026h = new a(false, "auto_event_setup_enabled");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f20027i = new a(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SharedPreferences f20028j;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f20029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f20031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f20032d;

        public a(boolean z10, String key) {
            kotlin.jvm.internal.q.g(key, "key");
            this.f20029a = z10;
            this.f20030b = key;
        }

        public final boolean a() {
            return this.f20029a;
        }

        public final String b() {
            return this.f20030b;
        }

        public final long c() {
            return this.f20032d;
        }

        public final Boolean d() {
            return this.f20031c;
        }

        public final boolean e() {
            Boolean bool = this.f20031c;
            return bool != null ? bool.booleanValue() : this.f20029a;
        }

        public final void f(long j10) {
            this.f20032d = j10;
        }

        public final void g(Boolean bool) {
            this.f20031c = bool;
        }
    }

    private j0() {
    }

    private final boolean b() {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            Map mapG = p286v4.A.g();
            if (mapG != null && !mapG.isEmpty()) {
                Boolean bool = (Boolean) mapG.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) mapG.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean boolC = c();
                if (boolC != null) {
                    return boolC.booleanValue();
                }
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                return true;
            }
            return f20024f.e();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final Boolean c() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            Boolean boolR = r();
            if (boolR != null) {
                return boolR;
            }
            Boolean boolM = m();
            if (boolM != null) {
                return boolM;
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final Boolean d() {
        if (A4.a.c(j0.class)) {
            return null;
        }
        try {
            f20019a.k();
            SharedPreferences sharedPreferences = f20028j;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.q.v("userSettingPref");
                sharedPreferences = null;
            }
            if (!sharedPreferences.contains("com.facebook.sdk.AddToMessagingCustomerBaseForWhatsApp")) {
                return null;
            }
            SharedPreferences sharedPreferences2 = f20028j;
            if (sharedPreferences2 == null) {
                kotlin.jvm.internal.q.v("userSettingPref");
                sharedPreferences2 = null;
            }
            return Boolean.valueOf(sharedPreferences2.getBoolean("com.facebook.sdk.AddToMessagingCustomerBaseForWhatsApp", false));
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
            return null;
        }
    }

    public static final boolean e() {
        if (A4.a.c(j0.class)) {
            return false;
        }
        try {
            f20019a.k();
            return f20025g.e();
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
            return false;
        }
    }

    public static final boolean f() {
        if (A4.a.c(j0.class)) {
            return false;
        }
        try {
            f20019a.k();
            return f20023e.e();
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
            return false;
        }
    }

    public static final boolean g() {
        if (A4.a.c(j0.class)) {
            return false;
        }
        try {
            j0 j0Var = f20019a;
            j0Var.k();
            return j0Var.b();
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
            return false;
        }
    }

    public static final boolean h() {
        if (A4.a.c(j0.class)) {
            return false;
        }
        try {
            f20019a.k();
            return f20026h.e();
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
            return false;
        }
    }

    private final void i() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            a aVar = f20026h;
            s(aVar);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.d() == null || jCurrentTimeMillis - aVar.c() >= 604800000) {
                aVar.g(null);
                aVar.f(0L);
                if (f20022d.compareAndSet(false, true)) {
                    M.u().execute(new Runnable() { // from class: com.facebook.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            j0.j(jCurrentTimeMillis);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(long j10) {
        C2319w c2319wV;
        if (A4.a.c(j0.class)) {
            return;
        }
        try {
            if (f20025g.e() && (c2319wV = p286v4.A.v(M.n(), false)) != null && c2319wV.d()) {
                C2299b c2299bE = C2299b.f36532f.e(M.m());
                String strH = (c2299bE == null || c2299bE.h() == null) ? null : c2299bE.h();
                if (strH != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("advertiser_id", strH);
                    bundle.putString("fields", "auto_event_setup_enabled");
                    Q qX = Q.f19280n.x(null, App.TYPE, null);
                    qX.J(bundle);
                    JSONObject jSONObjectC = qX.k().c();
                    if (jSONObjectC != null) {
                        a aVar = f20026h;
                        aVar.g(Boolean.valueOf(jSONObjectC.optBoolean("auto_event_setup_enabled", false)));
                        aVar.f(j10);
                        f20019a.x(aVar);
                    }
                }
            }
            f20022d.set(false);
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
        }
    }

    private final void k() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (M.J() && f20021c.compareAndSet(false, true)) {
                SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                kotlin.jvm.internal.q.f(sharedPreferences, "getApplicationContext()\n…GS, Context.MODE_PRIVATE)");
                f20028j = sharedPreferences;
                l(f20024f, f20025g, f20023e);
                i();
                q();
                p();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void l(a... aVarArr) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            for (a aVar : aVarArr) {
                if (aVar == f20026h) {
                    i();
                } else if (aVar.d() == null) {
                    s(aVar);
                    if (aVar.d() == null) {
                        n(aVar);
                    }
                } else {
                    x(aVar);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final Boolean m() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            w();
            try {
                Context contextM = M.m();
                ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                kotlin.jvm.internal.q.f(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    a aVar = f20024f;
                    if (bundle.containsKey(aVar.b())) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.b()));
                    }
                }
            } catch (PackageManager.NameNotFoundException e10) {
                p286v4.Y.k0(f20020b, e10);
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final void n(a aVar) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            w();
            try {
                Context contextM = M.m();
                ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                kotlin.jvm.internal.q.f(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(aVar.b())) {
                    return;
                }
                aVar.g(Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.b(), aVar.a())));
                return;
            } catch (PackageManager.NameNotFoundException e10) {
                p286v4.Y.k0(f20020b, e10);
                return;
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
        A4.a.b(th, this);
    }

    public static final void o() {
        if (A4.a.c(j0.class)) {
            return;
        }
        try {
            Context contextM = M.m();
            ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            kotlin.jvm.internal.q.f(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            V2.P p10 = new V2.P(contextM);
            Bundle bundle2 = new Bundle();
            if (!p286v4.Y.W()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                Log.w(f20020b, "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            p10.d("fb_auto_applink", bundle2);
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
        }
    }

    private final void p() {
        int i10;
        int i11;
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (f20021c.get() && M.J()) {
                Context contextM = M.m();
                int i12 = 0;
                int i13 = (f20023e.e() ? 1 : 0) | ((f20024f.e() ? 1 : 0) << 1) | ((f20025g.e() ? 1 : 0) << 2) | ((f20027i.e() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f20028j;
                SharedPreferences sharedPreferences2 = null;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.q.v("userSettingPref");
                    sharedPreferences = null;
                }
                int i14 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i14 != i13) {
                    SharedPreferences sharedPreferences3 = f20028j;
                    if (sharedPreferences3 == null) {
                        kotlin.jvm.internal.q.v("userSettingPref");
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i13).apply();
                    try {
                        ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        kotlin.jvm.internal.q.f(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            i11 = 0;
                            i10 = 0;
                            while (i12 < 4) {
                                try {
                                    i10 |= (applicationInfo.metaData.containsKey(strArr[i12]) ? 1 : 0) << i12;
                                    i11 |= (applicationInfo.metaData.getBoolean(strArr[i12], zArr[i12]) ? 1 : 0) << i12;
                                    i12++;
                                } catch (PackageManager.NameNotFoundException unused) {
                                    i12 = i11;
                                    i11 = i12;
                                    i12 = i10;
                                    V2.P p10 = new V2.P(contextM);
                                    Bundle bundle = new Bundle();
                                    bundle.putInt(Constants.COLLATION_OPTION_USAGE, i12);
                                    bundle.putInt("initial", i11);
                                    bundle.putInt("previous", i14);
                                    bundle.putInt(SentryThread.JsonKeys.CURRENT, i13);
                                    p10.b(bundle);
                                }
                            }
                            i12 = i10;
                        } else {
                            i11 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i10 = 0;
                    }
                    V2.P p11 = new V2.P(contextM);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(Constants.COLLATION_OPTION_USAGE, i12);
                    bundle2.putInt("initial", i11);
                    bundle2.putInt("previous", i14);
                    bundle2.putInt(SentryThread.JsonKeys.CURRENT, i13);
                    p11.b(bundle2);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void q() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Context contextM = M.m();
            ApplicationInfo applicationInfo = contextM.getPackageManager().getApplicationInfo(contextM.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            kotlin.jvm.internal.q.f(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w(f20020b, "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (e()) {
                    return;
                }
                Log.w(f20020b, "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private static final Boolean r() {
        String str = "";
        if (A4.a.c(j0.class)) {
            return null;
        }
        try {
            f20019a.w();
            try {
                SharedPreferences sharedPreferences = f20028j;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.q.v("userSettingPref");
                    sharedPreferences = null;
                }
                String string = sharedPreferences.getString(f20024f.b(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
                }
            } catch (JSONException e10) {
                p286v4.Y.k0(f20020b, e10);
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
            return null;
        }
    }

    private final void s(a aVar) {
        String str = "";
        if (A4.a.c(this)) {
            return;
        }
        try {
            w();
            try {
                SharedPreferences sharedPreferences = f20028j;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.q.v("userSettingPref");
                    sharedPreferences = null;
                }
                String string = sharedPreferences.getString(aVar.b(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    aVar.g(Boolean.valueOf(jSONObject.getBoolean("value")));
                    aVar.f(jSONObject.getLong("last_timestamp"));
                }
            } catch (JSONException e10) {
                p286v4.Y.k0(f20020b, e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public static final void t(boolean z10) {
        if (A4.a.c(j0.class)) {
            return;
        }
        try {
            a aVar = f20025g;
            aVar.g(Boolean.valueOf(z10));
            aVar.f(System.currentTimeMillis());
            if (f20021c.get()) {
                f20019a.x(aVar);
            } else {
                f20019a.k();
            }
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
        }
    }

    public static final void u(boolean z10) {
        if (A4.a.c(j0.class)) {
            return;
        }
        try {
            a aVar = f20023e;
            aVar.g(Boolean.valueOf(z10));
            aVar.f(System.currentTimeMillis());
            if (f20021c.get()) {
                f20019a.x(aVar);
            } else {
                f20019a.k();
            }
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
        }
    }

    public static final void v(boolean z10) {
        if (A4.a.c(j0.class)) {
            return;
        }
        try {
            a aVar = f20024f;
            aVar.g(Boolean.valueOf(z10));
            aVar.f(System.currentTimeMillis());
            if (f20021c.get()) {
                f20019a.x(aVar);
            } else {
                f20019a.k();
            }
        } catch (Throwable th) {
            A4.a.b(th, j0.class);
        }
    }

    private final void w() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (f20021c.get()) {
            } else {
                throw new N("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void x(a aVar) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            w();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", aVar.d());
                jSONObject.put("last_timestamp", aVar.c());
                SharedPreferences sharedPreferences = f20028j;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.q.v("userSettingPref");
                    sharedPreferences = null;
                }
                sharedPreferences.edit().putString(aVar.b(), jSONObject.toString()).apply();
                p();
            } catch (Exception e10) {
                p286v4.Y.k0(f20020b, e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
