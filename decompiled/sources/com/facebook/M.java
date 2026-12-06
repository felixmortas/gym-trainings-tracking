package com.facebook;

import V2.C1012p;
import V2.C1015t;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2299b;
import p286v4.C2300c;
import p286v4.C2315s;
import p286v4.C2318v;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Executor f19253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile String f19254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f19255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f19256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f19257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile String f19258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Boolean f19259j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile boolean f19261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f19262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static p286v4.I f19263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Context f19264o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f19268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f19269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f19270u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f19275z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f19250a = new M();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f19251b = M.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HashSet f19252c = p306wb.U.f(Z.DEVELOPER_ERRORS);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static AtomicLong f19260k = new AtomicLong(65536);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static int f19265p = 64206;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ReentrantLock f19266q = new ReentrantLock();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f19267r = p286v4.P.a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicBoolean f19271v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static volatile String f19272w = "instagram.com";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static volatile String f19273x = "facebook.com";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static a f19274y = new a() { // from class: com.facebook.D
        @Override // com.facebook.M.a
        public final Q a(C1378a c1378a, String str, JSONObject jSONObject, Q.b bVar) {
            return M.F(c1378a, str, jSONObject, bVar);
        }
    };

    public interface a {
        Q a(C1378a c1378a, String str, JSONObject jSONObject, Q.b bVar);
    }

    public interface b {
        void a();
    }

    private M() {
    }

    public static final String A() {
        p286v4.Z.o();
        String str = f19257h;
        return str == null ? "" : str;
    }

    public static final boolean B(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        p286v4.Z.o();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final long C() {
        p286v4.Z.o();
        return f19260k.get();
    }

    public static final String D() {
        p286v4.Z.o();
        String str = f19256g;
        return str == null ? "" : str;
    }

    public static final String E() {
        return "18.3.0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Q F(C1378a c1378a, String str, JSONObject jSONObject, Q.b bVar) {
        return Q.f19280n.A(c1378a, str, jSONObject, bVar);
    }

    public static final boolean G() {
        return f19261l;
    }

    public static final boolean H(int i10) {
        int i11 = f19265p;
        return i10 >= i11 && i10 < i11 + 100;
    }

    public static final synchronized boolean I() {
        return f19275z;
    }

    public static final boolean J() {
        return f19271v.get();
    }

    public static final boolean K() {
        return f19262m;
    }

    public static final boolean L(Z behavior) {
        boolean z10;
        kotlin.jvm.internal.q.g(behavior, "behavior");
        HashSet hashSet = f19252c;
        synchronized (hashSet) {
            z10 = G() && hashSet.contains(behavior);
        }
        return z10;
    }

    public static final void M(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            kotlin.jvm.internal.q.f(applicationInfo, "try {\n                co…     return\n            }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f19254e == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    kotlin.jvm.internal.q.f(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (Rb.m.I(lowerCase, "fb", false, 2, null)) {
                        String strSubstring = str.substring(2);
                        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                        f19254e = strSubstring;
                    } else {
                        f19254e = str;
                    }
                } else if (obj instanceof Number) {
                    throw new C1512z("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            f19256g = applicationInfo.metaData.getString("com.facebook.sdk.RedirectURI");
            f19257h = applicationInfo.metaData.getString("com.facebook.sdk.IntentUriPackageTarget");
            if (f19255f == null) {
                f19255f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f19258i == null) {
                f19258i = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f19265p == 64206) {
                f19265p = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f19259j == null) {
                f19259j = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void N(Context context, String str) {
        try {
            if (A4.a.c(this)) {
                return;
            }
            try {
                C2299b c2299bE = C2299b.f36532f.e(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String str2 = str + "ping";
                long j10 = sharedPreferences.getLong(str2, 0L);
                try {
                    JSONObject jSONObjectA = p102h3.i.a(h3.i.a.MOBILE_INSTALL_EVENT, c2299bE, C1012p.f8694b.d(context), B(context), context);
                    String strL = C1015t.f8712c.l();
                    if (strL != null) {
                        jSONObjectA.put("install_referrer", strL);
                    }
                    kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
                    String str3 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                    kotlin.jvm.internal.q.f(str3, "format(format, *args)");
                    Q qA = f19274y.a(null, str3, jSONObjectA, null);
                    if (j10 == 0 && qA.k().b() == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(str2, System.currentTimeMillis());
                        editorEdit.apply();
                        v4.J.a aVar = p286v4.J.f36463e;
                        Z z10 = Z.APP_EVENTS;
                        String TAG = f19251b;
                        kotlin.jvm.internal.q.f(TAG, "TAG");
                        aVar.b(z10, TAG, "MOBILE_APP_INSTALL has been logged");
                    }
                } catch (JSONException e10) {
                    throw new C1512z("An error occurred while publishing install.", e10);
                }
            } catch (Exception e11) {
                p286v4.Y.k0("Facebook-publish", e11);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public static final void O(Context context, final String applicationId) {
        if (A4.a.c(M.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(applicationId, "applicationId");
            final Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            if (!C2318v.d("app_events_killswitch", n(), false)) {
                u().execute(new Runnable() { // from class: com.facebook.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        M.P(applicationContext, applicationId);
                    }
                });
            }
            if (C2315s.g(C2315s.b.OnDeviceEventProcessing) && p129j3.c.d()) {
                p129j3.c.g(applicationId, "com.facebook.sdk.attributionTracking");
            }
        } catch (Throwable th) {
            A4.a.b(th, M.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(Context applicationContext, String applicationId) {
        kotlin.jvm.internal.q.g(applicationContext, "$applicationContext");
        kotlin.jvm.internal.q.g(applicationId, "$applicationId");
        f19250a.N(applicationContext, applicationId);
    }

    public static final synchronized void Q(Context applicationContext) {
        kotlin.jvm.internal.q.g(applicationContext, "applicationContext");
        R(applicationContext, null);
    }

    public static final synchronized void R(Context applicationContext, final b bVar) {
        kotlin.jvm.internal.q.g(applicationContext, "applicationContext");
        if (f19271v.get()) {
            if (bVar != null) {
                bVar.a();
            }
            return;
        }
        try {
            FacebookActivity.a aVar = FacebookActivity.f19245b;
            p286v4.Z.g(applicationContext, false);
        } catch (ClassNotFoundException unused) {
        }
        p286v4.Z.i(applicationContext, false);
        Context applicationContext2 = applicationContext.getApplicationContext();
        kotlin.jvm.internal.q.f(applicationContext2, "applicationContext.applicationContext");
        f19264o = applicationContext2;
        C1012p.f8694b.d(applicationContext);
        Context context = f19264o;
        Context context2 = null;
        if (context == null) {
            kotlin.jvm.internal.q.v("applicationContext");
            context = null;
        }
        M(context);
        String str = f19254e;
        if (str == null || str.length() == 0) {
            throw new C1512z("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = f19258i;
        if (str2 == null || str2.length() == 0) {
            throw new C1512z("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        f19271v.set(true);
        if (p()) {
            j();
        }
        Context context3 = f19264o;
        if (context3 == null) {
            kotlin.jvm.internal.q.v("applicationContext");
            context3 = null;
        }
        if ((context3 instanceof Application) && j0.g()) {
            Context context4 = f19264o;
            if (context4 == null) {
                kotlin.jvm.internal.q.v("applicationContext");
                context4 = null;
            }
            p102h3.g.z((Application) context4, f19254e);
        } else {
            p074f3.r.i();
        }
        p102h3.j jVarA = p102h3.j.f29337b.a();
        if (jVarA != null) {
            Context context5 = f19264o;
            if (context5 == null) {
                kotlin.jvm.internal.q.v("applicationContext");
                context5 = null;
            }
            jVarA.j((Application) context5);
        }
        p286v4.A.h();
        p286v4.M.G();
        C2300c.a aVar2 = C2300c.f36545b;
        Context context6 = f19264o;
        if (context6 == null) {
            kotlin.jvm.internal.q.v("applicationContext");
        } else {
            context2 = context6;
        }
        aVar2.a(context2);
        f19263n = new p286v4.I(new Callable() { // from class: com.facebook.E
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return M.S();
            }
        });
        C2315s.a(C2315s.b.Instrument, new C2315s.a() { // from class: com.facebook.F
            @Override // p286v4.C2315s.a
            public final void a(boolean z10) {
                M.T(z10);
            }
        });
        C2315s.a(C2315s.b.AppEvents, new C2315s.a() { // from class: com.facebook.G
            @Override // p286v4.C2315s.a
            public final void a(boolean z10) {
                M.U(z10);
            }
        });
        C2315s.a(C2315s.b.ChromeCustomTabsPrefetching, new C2315s.a() { // from class: com.facebook.H
            @Override // p286v4.C2315s.a
            public final void a(boolean z10) {
                M.V(z10);
            }
        });
        C2315s.a(C2315s.b.IgnoreAppSwitchToLoggedOut, new C2315s.a() { // from class: com.facebook.I
            @Override // p286v4.C2315s.a
            public final void a(boolean z10) {
                M.W(z10);
            }
        });
        C2315s.a(C2315s.b.BypassAppSwitch, new C2315s.a() { // from class: com.facebook.J
            @Override // p286v4.C2315s.a
            public final void a(boolean z10) {
                M.X(z10);
            }
        });
        u().execute(new FutureTask(new Callable(bVar) { // from class: com.facebook.K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return M.Y(null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File S() {
        Context context = f19264o;
        if (context == null) {
            kotlin.jvm.internal.q.v("applicationContext");
            context = null;
        }
        return context.getCacheDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(boolean z10) {
        if (z10) {
            p312x4.g.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(boolean z10) {
        if (z10) {
            V2.L.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(boolean z10) {
        if (z10) {
            f19268s = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(boolean z10) {
        if (z10) {
            f19269t = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(boolean z10) {
        if (z10) {
            f19270u = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void Y(b bVar) {
        C1419k.f20033f.e().n();
        c0.f19383d.a().d();
        if (C1378a.f19351l.g()) {
            a0.b bVar2 = a0.f19368h;
            if (bVar2.b() == null) {
                bVar2.a();
            }
        }
        if (bVar != null) {
            bVar.a();
        }
        C1012p.a aVar = C1012p.f8694b;
        aVar.g(m(), f19254e);
        j0.o();
        Context applicationContext = m().getApplicationContext();
        kotlin.jvm.internal.q.f(applicationContext, "getApplicationContext().applicationContext");
        aVar.h(applicationContext).b();
        return null;
    }

    public static final void Z(boolean z10) {
        j0.t(z10);
    }

    public static final void a0(String applicationId) {
        kotlin.jvm.internal.q.g(applicationId, "applicationId");
        p286v4.Z.j(applicationId, "applicationId");
        f19254e = applicationId;
    }

    public static final void b0(String str) {
        f19255f = str;
    }

    public static final void c0(boolean z10) {
        j0.u(z10);
        if (z10) {
            j();
        }
    }

    public static final void d0(boolean z10) {
        j0.v(z10);
        if (z10) {
            Context contextM = m();
            kotlin.jvm.internal.q.e(contextM, "null cannot be cast to non-null type android.app.Application");
            p102h3.g.z((Application) contextM, n());
        }
    }

    public static final void e0(String str) {
        f19258i = str;
    }

    public static final void f0(String[] strArr, int i10, int i11) {
        if (A4.a.c(M.class)) {
            return;
        }
        if (strArr == null) {
            try {
                strArr = new String[0];
            } catch (Throwable th) {
                A4.a.b(th, M.class);
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_processing_options", new JSONArray((Collection) AbstractC2392i.f0(strArr)));
            jSONObject.put("data_processing_options_country", i10);
            jSONObject.put("data_processing_options_state", i11);
            Context context = f19264o;
            if (context == null) {
                kotlin.jvm.internal.q.v("applicationContext");
                context = null;
            }
            context.getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).edit().putString("data_processing_options", jSONObject.toString()).apply();
        } catch (JSONException unused) {
        }
    }

    public static final void g0(String graphApiVersion) {
        kotlin.jvm.internal.q.g(graphApiVersion, "graphApiVersion");
        Log.w(f19251b, "WARNING: Calling setGraphApiVersion from non-DEBUG code.");
        if (p286v4.Y.e0(graphApiVersion) || kotlin.jvm.internal.q.b(f19267r, graphApiVersion)) {
            return;
        }
        f19267r = graphApiVersion;
    }

    public static final void j() {
        f19275z = true;
    }

    public static final Boolean k() {
        return j0.d();
    }

    public static final boolean l() {
        return j0.e();
    }

    public static final Context m() {
        p286v4.Z.o();
        Context context = f19264o;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.q.v("applicationContext");
        return null;
    }

    public static final String n() {
        p286v4.Z.o();
        String str = f19254e;
        if (str != null) {
            return str;
        }
        throw new C1512z("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final String o() {
        p286v4.Z.o();
        return f19255f;
    }

    public static final boolean p() {
        return j0.f();
    }

    public static final boolean q() {
        return j0.g();
    }

    public static final int r() {
        p286v4.Z.o();
        return f19265p;
    }

    public static final String s() {
        p286v4.Z.o();
        String str = f19258i;
        if (str != null) {
            return str;
        }
        throw new C1512z("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final boolean t() {
        return j0.h();
    }

    public static final Executor u() {
        ReentrantLock reentrantLock = f19266q;
        reentrantLock.lock();
        try {
            if (f19253d == null) {
                f19253d = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            p293vb.H h10 = p293vb.H.f36859a;
            reentrantLock.unlock();
            Executor executor = f19253d;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String v() {
        return f19273x;
    }

    public static final String w() {
        return "fb.gg";
    }

    public static final String x() {
        String str = f19251b;
        kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
        String str2 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{f19267r}, 1));
        kotlin.jvm.internal.q.f(str2, "format(format, *args)");
        p286v4.Y.l0(str, str2);
        return f19267r;
    }

    public static final String y() {
        C1378a c1378aE = C1378a.f19351l.e();
        return p286v4.Y.F(c1378aE != null ? c1378aE.A() : null);
    }

    public static final String z() {
        return f19272w;
    }
}
