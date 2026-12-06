package V2;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.android.vending.billing.IInAppBillingService;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.Z;
import com.facebook.j0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2315s;
import p286v4.C2318v;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: V2.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1015t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8712c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f8713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ScheduledThreadPoolExecutor f8714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static C1012p.b f8715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f8716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile String f8717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f8718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f8719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final v4.F.a f8720k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0997a f8722b;

    /* JADX INFO: renamed from: V2.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(Context context, C1015t logger) {
            kotlin.jvm.internal.q.g(context, "$context");
            kotlin.jvm.internal.q.g(logger, "$logger");
            Bundle bundle = new Bundle();
            String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", IInAppBillingService.DESCRIPTOR};
            String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int i10 = 0;
            for (int i11 = 0; i11 < 11; i11++) {
                String str = strArr[i11];
                String str2 = strArr2[i11];
                try {
                    Class.forName(str);
                    bundle.putInt(str2, 1);
                    i10 |= 1 << i11;
                } catch (ClassNotFoundException unused) {
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (sharedPreferences.getInt("kitsBitmask", 0) != i10) {
                sharedPreferences.edit().putInt("kitsBitmask", i10).apply();
                logger.w("fb_sdk_initialize", null, bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void q() {
            synchronized (C1015t.g()) {
                if (C1015t.c() != null) {
                    return;
                }
                C1015t.k(new ScheduledThreadPoolExecutor(1));
                p293vb.H h10 = p293vb.H.f36859a;
                Runnable runnable = new Runnable() { // from class: V2.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1015t.a.r();
                    }
                };
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorC = C1015t.c();
                if (scheduledThreadPoolExecutorC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorC.scheduleAtFixedRate(runnable, 0L, 86400L, TimeUnit.SECONDS);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r() {
            HashSet hashSet = new HashSet();
            Iterator it = C1010n.p().iterator();
            while (it.hasNext()) {
                hashSet.add(((C0997a) it.next()).b());
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                p286v4.A.v((String) it2.next(), true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void s(C1001e c1001e, C0997a c0997a) {
            C1010n.g(c0997a, c1001e);
            if (C2315s.g(C2315s.b.OnDevicePostInstallEventProcessing) && p129j3.c.d()) {
                p129j3.c.e(c0997a.b(), c1001e);
            }
            if (C2315s.g(C2315s.b.GPSARATriggers)) {
                p032c3.g.f17169a.i(c0997a.b(), c1001e);
            }
            if (C2315s.g(C2315s.b.GPSPACAProcessing)) {
                p046d3.C.f27446a.d(c0997a.b(), c1001e);
            }
            if (c1001e.b() || C1015t.h()) {
                return;
            }
            if (kotlin.jvm.internal.q.b(c1001e.f(), "fb_mobile_activate_app")) {
                C1015t.i(true);
            } else {
                p286v4.J.f36463e.b(Z.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void t(String str) {
            p286v4.J.f36463e.b(Z.DEVELOPER_ERRORS, "AppEvents", str);
        }

        private final String v() {
            return com.facebook.M.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
        }

        public final void f(Application application, String str) {
            kotlin.jvm.internal.q.g(application, "application");
            if (!com.facebook.M.J()) {
                throw new C1512z("The Facebook sdk must be initialized before calling activateApp");
            }
            C1000d.e();
            Y.f();
            if (str == null) {
                str = com.facebook.M.n();
            }
            com.facebook.M.O(application, str);
            p102h3.g.z(application, str);
            if (C2315s.g(C2315s.b.GPSPACAProcessing)) {
                p046d3.C.f27446a.e(str, "fb_mobile_app_install");
            }
            if (C2315s.g(C2315s.b.GPSARATriggers)) {
                p032c3.g.f17169a.i(str, new C1001e("unknown", "MOBILE_INSTALL_EVENT", null, null, false, p102h3.g.p(), p102h3.g.n(), null));
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005a  */
        public final p293vb.q g(Bundle bundle, Q q10, boolean z10) {
            Q.a aVar;
            String str = p102h3.k.g() ? "1" : "0";
            Q.a aVar2 = Q.f8613b;
            S s10 = S.IAPParameters;
            p293vb.q qVarB = aVar2.b(s10, "is_implicit_purchase_logging_enabled", str, bundle, q10);
            Object objC = aVar2.c(s10, "fb_iap_product_id", bundle, q10);
            String str2 = objC instanceof String ? (String) objC : null;
            if (z10) {
                aVar = aVar2;
            } else {
                if ((bundle != null ? bundle.getString("fb_content_id") : null) != null || str2 == null) {
                    aVar = aVar2;
                } else {
                    aVar = aVar2;
                    p293vb.q qVarB2 = aVar.b(s10, "fb_content_id", str2, bundle, q10);
                    qVarB = aVar.b(s10, "android_dynamic_ads_content_id", "client_manual", (Bundle) qVarB2.c(), (Q) qVarB2.d());
                }
            }
            p293vb.q qVarB3 = aVar.b(s10, "is_autolog_app_events_enabled", j0.g() ? "1" : "0", (Bundle) qVarB.c(), (Q) qVarB.d());
            return new p293vb.q((Bundle) qVarB3.c(), (Q) qVarB3.d());
        }

        public final void h() {
            if (k() != C1012p.b.EXPLICIT_ONLY) {
                C1010n.l(M.EAGER_FLUSHING_EVENT);
            }
        }

        public final Executor i() {
            if (C1015t.c() == null) {
                q();
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorC = C1015t.c();
            if (scheduledThreadPoolExecutorC != null) {
                return scheduledThreadPoolExecutorC;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String j(Context context) {
            kotlin.jvm.internal.q.g(context, "context");
            if (C1015t.b() == null) {
                synchronized (C1015t.g()) {
                    try {
                        if (C1015t.b() == null) {
                            C1015t.j(context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null));
                            if (C1015t.b() == null) {
                                C1015t.j("XZ" + UUID.randomUUID());
                                context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", C1015t.b()).apply();
                            }
                        }
                        p293vb.H h10 = p293vb.H.f36859a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            String strB = C1015t.b();
            if (strB != null) {
                return strB;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final C1012p.b k() {
            C1012p.b bVarD;
            synchronized (C1015t.g()) {
                bVarD = C1015t.d();
            }
            return bVarD;
        }

        public final String l() {
            p286v4.F.e(C1015t.e());
            return v();
        }

        public final String m() {
            p286v4.F.f(C1015t.e());
            return v();
        }

        public final String n() {
            String strF;
            synchronized (C1015t.g()) {
                strF = C1015t.f();
            }
            return strF;
        }

        public final void o(final Context context, String str) {
            kotlin.jvm.internal.q.g(context, "context");
            if (com.facebook.M.q()) {
                final C1015t c1015t = new C1015t(context, str, (C1378a) null);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorC = C1015t.c();
                if (scheduledThreadPoolExecutorC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorC.execute(new Runnable() { // from class: V2.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1015t.a.p(context, c1015t);
                    }
                });
            }
        }

        public final void u() {
            C1010n.s();
        }

        public final void w(C1012p.b flushBehavior) {
            kotlin.jvm.internal.q.g(flushBehavior, "flushBehavior");
            synchronized (C1015t.g()) {
                C1015t.l(flushBehavior);
                p293vb.H h10 = p293vb.H.f36859a;
            }
        }

        public final void x(String str) {
            SharedPreferences sharedPreferences = com.facebook.M.m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (str != null) {
                sharedPreferences.edit().putString("install_referrer", str).apply();
            }
        }

        public final void y(String str) {
            synchronized (C1015t.g()) {
                try {
                    if (!p286v4.Y.K0(C1015t.f(), str)) {
                        C1015t.m(str);
                        C1015t c1015t = new C1015t(com.facebook.M.m(), (String) null, (C1378a) null);
                        c1015t.q("fb_mobile_obtain_push_token");
                        if (C1015t.f8712c.k() != C1012p.b.EXPLICIT_ONLY) {
                            c1015t.n();
                        }
                    }
                    p293vb.H h10 = p293vb.H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private a() {
        }
    }

    static {
        String canonicalName = C1015t.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        f8713d = canonicalName;
        f8715f = C1012p.b.AUTO;
        f8716g = new Object();
        f8720k = new v4.F.a() { // from class: V2.q
            @Override // v4.F.a
            public final void a(String str) {
                C1015t.p(str);
            }
        };
    }

    public C1015t(String activityName, String str, C1378a c1378a) {
        kotlin.jvm.internal.q.g(activityName, "activityName");
        p286v4.Z.o();
        this.f8721a = activityName;
        c1378a = c1378a == null ? C1378a.f19351l.e() : c1378a;
        if (c1378a == null || c1378a.G() || !(str == null || kotlin.jvm.internal.q.b(str, c1378a.o()))) {
            str = str == null ? p286v4.Y.K(com.facebook.M.m()) : str;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.f8722b = new C0997a(null, str);
        } else {
            this.f8722b = new C0997a(c1378a);
        }
        f8712c.q();
    }

    public static /* synthetic */ void B(C1015t c1015t, BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z10, Q q10, int i10, Object obj) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        if ((i10 & 16) != 0) {
            q10 = null;
        }
        try {
            c1015t.A(bigDecimal, currency, bundle, z10, q10);
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public static final /* synthetic */ String b() {
        if (A4.a.c(C1015t.class)) {
            return null;
        }
        try {
            return f8717h;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor c() {
        if (A4.a.c(C1015t.class)) {
            return null;
        }
        try {
            return f8714e;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return null;
        }
    }

    public static final /* synthetic */ C1012p.b d() {
        if (A4.a.c(C1015t.class)) {
            return null;
        }
        try {
            return f8715f;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return null;
        }
    }

    public static final /* synthetic */ v4.F.a e() {
        if (A4.a.c(C1015t.class)) {
            return null;
        }
        try {
            return f8720k;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return null;
        }
    }

    public static final /* synthetic */ String f() {
        if (A4.a.c(C1015t.class)) {
            return null;
        }
        try {
            return f8719j;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return null;
        }
    }

    public static final /* synthetic */ Object g() {
        if (A4.a.c(C1015t.class)) {
            return null;
        }
        try {
            return f8716g;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return null;
        }
    }

    public static final /* synthetic */ boolean h() {
        if (A4.a.c(C1015t.class)) {
            return false;
        }
        try {
            return f8718i;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return false;
        }
    }

    public static final /* synthetic */ void i(boolean z10) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        try {
            f8718i = z10;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public static final /* synthetic */ void j(String str) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        try {
            f8717h = str;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public static final /* synthetic */ void k(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        try {
            f8714e = scheduledThreadPoolExecutor;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public static final /* synthetic */ void l(C1012p.b bVar) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        try {
            f8715f = bVar;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public static final /* synthetic */ void m(String str) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        try {
            f8719j = str;
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public static final String o() {
        if (A4.a.c(C1015t.class)) {
            return null;
        }
        try {
            return f8712c.m();
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(String str) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        try {
            f8712c.x(str);
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public static /* synthetic */ void u(C1015t c1015t, String str, Double d10, Bundle bundle, boolean z10, UUID uuid, Q q10, int i10, Object obj) {
        if (A4.a.c(C1015t.class)) {
            return;
        }
        if ((i10 & 32) != 0) {
            q10 = null;
        }
        try {
            c1015t.t(str, d10, bundle, z10, uuid, q10);
        } catch (Throwable th) {
            A4.a.b(th, C1015t.class);
        }
    }

    public final void A(BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z10, Q q10) {
        Throwable th;
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                f8712c.t("purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                f8712c.t("currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                try {
                    t("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, z10, p102h3.g.n(), q10);
                    f8712c.h();
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    A4.a.b(th, this);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void C(BigDecimal bigDecimal, Currency currency, Bundle bundle, Q q10) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            A(bigDecimal, currency, bundle, true, q10);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void D(Bundle payload, String str) {
        String string;
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(payload, "payload");
            try {
                String string2 = payload.getString("fb_push_payload");
                if (p286v4.Y.e0(string2)) {
                    return;
                } else {
                    string = new JSONObject(string2).getString("campaign");
                }
            } catch (JSONException unused) {
                string = null;
            }
            if (string == null) {
                p286v4.J.f36463e.b(Z.DEVELOPER_ERRORS, f8713d, "Malformed payload specified for logging a push notification open.");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_push_campaign", string);
            if (str != null) {
                bundle.putString("fb_push_action", str);
            }
            s("fb_mobile_push_opened", bundle);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void n() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            C1010n.l(M.EXPLICIT);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void q(String str) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            s(str, null);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void r(String str, double d10, Bundle bundle) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            try {
                u(this, str, Double.valueOf(d10), bundle, false, p102h3.g.n(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                A4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void s(String str, Bundle bundle) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            try {
                u(this, str, null, bundle, false, p102h3.g.n(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                A4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    public final void t(String str, Double d10, Bundle bundle, boolean z10, UUID uuid, Q q10) {
        Bundle bundle2;
        Q q11 = q10;
        if (A4.a.c(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            if (!z10 && p102h3.k.g() && (kotlin.jvm.internal.q.b(str, "fb_mobile_purchase") || kotlin.jvm.internal.q.b(str, "Subscribe") || kotlin.jvm.internal.q.b(str, "StartTrial"))) {
                Log.w(f8713d, "You are logging purchase events while auto-logging of in-app purchase is enabled in the SDK. Make sure you don't log duplicate events");
                if ((C2315s.g(C2315s.b.AndroidManualImplicitPurchaseDedupe) && kotlin.jvm.internal.q.b(str, "fb_mobile_purchase")) || (C2315s.g(C2315s.b.AndroidManualImplicitSubsDedupe) && (kotlin.jvm.internal.q.b(str, "Subscribe") || kotlin.jvm.internal.q.b(str, "StartTrial")))) {
                    p074f3.p pVar = p074f3.p.f27987a;
                    Double dG = pVar.g(d10, bundle);
                    Currency currencyB = pVar.b(bundle);
                    if (dG == null || currencyB == null) {
                        bundle2 = bundle;
                    } else {
                        p293vb.q qVarA = pVar.a(p074f3.s.f(AbstractC2399p.e(new p074f3.a(str, dG.doubleValue(), currencyB)), System.currentTimeMillis(), false, AbstractC2399p.e(new p293vb.q(bundle, q11))), bundle, q11);
                        Bundle bundle3 = (Bundle) qVarA.a();
                        q11 = (Q) qVarA.b();
                        bundle2 = bundle3;
                    }
                } else {
                    bundle2 = bundle;
                }
            } else {
                bundle2 = bundle;
            }
            if (C2318v.d("app_events_killswitch", com.facebook.M.n(), false)) {
                p286v4.J.f36463e.c(Z.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            if (p088g3.b.b(str)) {
                return;
            }
            a aVar = f8712c;
            p293vb.q qVarG = aVar.g(bundle2, q11, z10);
            Bundle bundle4 = (Bundle) qVarG.a();
            Q q12 = (Q) qVarG.b();
            try {
                try {
                    if (!p088g3.e.f28321a.g(bundle4)) {
                        p088g3.g.c(bundle4, str);
                    }
                    p088g3.a.d(bundle4);
                    p088g3.d.h(bundle4, str);
                    p088g3.h.g(bundle4);
                    p088g3.e.f(bundle4);
                    p088g3.i.i(str, bundle4);
                    aVar.s(new C1001e(this.f8721a, str, d10, bundle4, z10, p102h3.g.p(), uuid, q12), this.f8722b);
                } catch (C1512z e10) {
                    p286v4.J.f36463e.c(Z.APP_EVENTS, "AppEvents", "Invalid app event: %s", e10.toString());
                }
            } catch (JSONException e11) {
                p286v4.J.f36463e.c(Z.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e11.toString());
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void v(String str, String str2) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", str2);
            s(str, bundle);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void w(String str, Double d10, Bundle bundle) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            try {
                u(this, str, d10, bundle, true, p102h3.g.n(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                A4.a.b(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void x(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, Q q10) {
        Throwable th;
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (bigDecimal == null || currency == null) {
                p286v4.Y.l0(f8713d, "purchaseAmount and currency cannot be null");
                return;
            }
            if (bundle == null) {
                try {
                    bundle = new Bundle();
                } catch (Throwable th2) {
                    th = th2;
                    A4.a.b(th, this);
                }
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                t(str, Double.valueOf(bigDecimal.doubleValue()), bundle2, true, p102h3.g.n(), q10);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                A4.a.b(th, this);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void y(String str, C1012p.c cVar, C1012p.d dVar, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Currency currency, String str6, String str7, String str8, Bundle bundle) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (str == null) {
                f8712c.t("itemID cannot be null");
                return;
            }
            if (cVar == null) {
                f8712c.t("availability cannot be null");
                return;
            }
            if (dVar == null) {
                f8712c.t("condition cannot be null");
                return;
            }
            if (str2 == null) {
                f8712c.t("description cannot be null");
                return;
            }
            if (str3 == null) {
                f8712c.t("imageLink cannot be null");
                return;
            }
            if (str4 == null) {
                f8712c.t("link cannot be null");
                return;
            }
            if (str5 == null) {
                f8712c.t("title cannot be null");
                return;
            }
            if (bigDecimal == null) {
                f8712c.t("priceAmount cannot be null");
                return;
            }
            if (currency == null) {
                f8712c.t("currency cannot be null");
                return;
            }
            if (str6 == null && str7 == null && str8 == null) {
                f8712c.t("Either gtin, mpn or brand is required");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("fb_product_item_id", str);
            bundle.putString("fb_product_availability", cVar.name());
            bundle.putString("fb_product_condition", dVar.name());
            bundle.putString("fb_product_description", str2);
            bundle.putString("fb_product_image_link", str3);
            bundle.putString("fb_product_link", str4);
            bundle.putString("fb_product_title", str5);
            bundle.putString("fb_product_price_amount", bigDecimal.setScale(3, RoundingMode.HALF_UP).toString());
            bundle.putString("fb_product_price_currency", currency.getCurrencyCode());
            if (str6 != null) {
                bundle.putString("fb_product_gtin", str6);
            }
            if (str7 != null) {
                bundle.putString("fb_product_mpn", str7);
            }
            if (str8 != null) {
                bundle.putString("fb_product_brand", str8);
            }
            s("fb_mobile_catalog_update", bundle);
            f8712c.h();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void z(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            B(this, bigDecimal, currency, bundle, false, null, 16, null);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public C1015t(Context context, String str, C1378a c1378a) {
        this(p286v4.Y.u(context), str, c1378a);
    }
}
