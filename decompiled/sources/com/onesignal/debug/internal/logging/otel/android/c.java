package com.onesignal.debug.internal.logging.otel.android;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.onesignal.common.h;
import com.onesignal.otel.g;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import io.sentry.ProfileChunk;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.k;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f24235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f24238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function0 f24239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.debug.internal.logging.otel.android.b f24240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f24241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f24242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f24243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f24244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f24245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f24246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f24247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f24248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f24249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Lazy f24250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Lazy f24251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Lazy f24252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Lazy f24253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f24254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Lazy f24255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Lazy f24256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f24257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f24258x;

    static final class a extends r implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c.this.f24240f.g();
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.debug.internal.logging.otel.android.d f24260a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.onesignal.debug.internal.logging.otel.android.d dVar) {
            super(0);
            this.f24260a = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String strD = this.f24260a.d();
            com.onesignal.debug.internal.logging.a.k("OneSignal: Crash logs stored at: " + strD, null, 2, null);
            return strD;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.debug.internal.logging.otel.android.c$c, reason: collision with other inner class name */
    static final class C0419c extends r implements Function0 {
        C0419c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(c.this.f24240f.m());
        }
    }

    static final class d extends r implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c.this.f24240f.j();
        }
    }

    static final class e extends r implements Function0 {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c.this.f24240f.k();
        }
    }

    static final class f extends r implements Function0 {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            try {
                Z7.b bVarL = c.this.f24240f.l();
                if (bVarL != null) {
                    return bVarL.name();
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public c(com.onesignal.debug.internal.logging.otel.android.d config, Function0 featureManagerProvider) {
        q.g(config, "config");
        q.g(featureManagerProvider, "featureManagerProvider");
        this.f24235a = featureManagerProvider;
        this.f24236b = config.a();
        this.f24237c = config.b();
        Context contextC = config.c();
        this.f24238d = contextC;
        this.f24239e = config.e();
        this.f24240f = new com.onesignal.debug.internal.logging.otel.android.b(contextC);
        this.f24241g = ProfileChunk.PLATFORM_ANDROID;
        this.f24242h = com.onesignal.common.g.f23679a.b();
        String MANUFACTURER = Build.MANUFACTURER;
        q.f(MANUFACTURER, "MANUFACTURER");
        this.f24243i = MANUFACTURER;
        String MODEL = Build.MODEL;
        q.f(MODEL, "MODEL");
        this.f24244j = MODEL;
        this.f24245k = "Android";
        String RELEASE = Build.VERSION.RELEASE;
        q.f(RELEASE, "RELEASE");
        this.f24246l = RELEASE;
        String ID = Build.ID;
        q.f(ID, "ID");
        this.f24247m = ID;
        this.f24248n = h.a();
        this.f24249o = h.b();
        this.f24250p = k.a(new a());
        this.f24251q = k.a(new d());
        this.f24252r = k.a(new e());
        this.f24253s = k.a(new b(config));
        this.f24254t = HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS;
        this.f24255u = k.a(new C0419c());
        this.f24256v = k.a(new f());
        this.f24258x = "https://api.onesignal.com/";
    }

    @Override // com.onesignal.otel.g
    public String a() {
        return (String) this.f24251q.getValue();
    }

    @Override // com.onesignal.otel.g
    public String b() {
        String strX = x();
        return strX == null ? "" : strX;
    }

    @Override // com.onesignal.otel.g
    public String c() {
        return this.f24249o;
    }

    @Override // com.onesignal.otel.g
    public String d() {
        return (String) this.f24256v.getValue();
    }

    @Override // com.onesignal.otel.g
    public String e() {
        return (String) this.f24252r.getValue();
    }

    @Override // com.onesignal.otel.g
    public String f() {
        return (String) this.f24253s.getValue();
    }

    @Override // com.onesignal.otel.g
    public String g() {
        return this.f24241g;
    }

    @Override // com.onesignal.otel.g
    public String getCurrentThreadName() {
        String name = Thread.currentThread().getName();
        q.f(name, "getName(...)");
        return name;
    }

    @Override // com.onesignal.otel.g
    public boolean h() {
        return this.f24257w;
    }

    @Override // com.onesignal.otel.g
    public String i() {
        return this.f24247m;
    }

    @Override // com.onesignal.otel.g
    public List j() {
        try {
            return ((com.onesignal.core.internal.features.d) this.f24235a.invoke()).a();
        } catch (Throwable unused) {
            return AbstractC2399p.k();
        }
    }

    @Override // com.onesignal.otel.g
    public String k() {
        return this.f24244j;
    }

    @Override // com.onesignal.otel.g
    public String l() {
        return this.f24246l;
    }

    @Override // com.onesignal.otel.g
    public long m() {
        return SystemClock.uptimeMillis() - Process.getStartUptimeMillis();
    }

    @Override // com.onesignal.otel.g
    public String n() {
        return this.f24236b;
    }

    @Override // com.onesignal.otel.g
    public Object o(Ab.d dVar) {
        return this.f24240f.i();
    }

    @Override // com.onesignal.otel.g
    public String p() {
        return this.f24248n;
    }

    @Override // com.onesignal.otel.g
    public String q() {
        return this.f24242h;
    }

    @Override // com.onesignal.otel.g
    public String r() {
        return this.f24243i;
    }

    @Override // com.onesignal.otel.g
    public String s() {
        return this.f24237c;
    }

    @Override // com.onesignal.otel.g
    public String t() {
        return this.f24258x;
    }

    @Override // com.onesignal.otel.g
    public String u() {
        return this.f24245k;
    }

    @Override // com.onesignal.otel.g
    public long v() {
        return this.f24254t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
    
        if (r5.intValue() != 200) goto L43;
     */
    @Override // com.onesignal.otel.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String w() {
        /*
            r8 = this;
            java.lang.String r0 = "unknown"
            kotlin.jvm.functions.Function0 r1 = r8.f24239e     // Catch: java.lang.Exception -> L79
            java.lang.String r2 = "background"
            java.lang.String r3 = "foreground"
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Exception -> L79
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L1b
            boolean r0 = r1.booleanValue()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L78
            r2 = r3
            goto L78
        L1b:
            android.content.Context r1 = r8.f24238d     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L79
            java.lang.String r4 = "activity"
            java.lang.Object r1 = r1.getSystemService(r4)     // Catch: java.lang.Exception -> L79
            boolean r4 = r1 instanceof android.app.ActivityManager     // Catch: java.lang.Exception -> L79
            r5 = 0
            if (r4 == 0) goto L2d
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Exception -> L79
            goto L2e
        L2d:
            r1 = r5
        L2e:
            if (r1 == 0) goto L35
            java.util.List r1 = r1.getRunningAppProcesses()     // Catch: java.lang.Exception -> L79
            goto L36
        L35:
            r1 = r5
        L36:
            if (r1 == 0) goto L56
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L79
        L3c:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Exception -> L79
            if (r4 == 0) goto L52
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Exception -> L79
            r6 = r4
            android.app.ActivityManager$RunningAppProcessInfo r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6     // Catch: java.lang.Exception -> L79
            int r6 = r6.pid     // Catch: java.lang.Exception -> L79
            int r7 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L79
            if (r6 != r7) goto L3c
            goto L53
        L52:
            r4 = r5
        L53:
            android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4     // Catch: java.lang.Exception -> L79
            goto L57
        L56:
            r4 = r5
        L57:
            if (r4 == 0) goto L5f
            int r1 = r4.importance     // Catch: java.lang.Exception -> L79
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L79
        L5f:
            if (r5 != 0) goto L62
            goto L6b
        L62:
            int r1 = r5.intValue()     // Catch: java.lang.Exception -> L79
            r4 = 100
            if (r1 != r4) goto L6b
            goto L76
        L6b:
            if (r5 != 0) goto L6e
            goto L78
        L6e:
            int r0 = r5.intValue()     // Catch: java.lang.Exception -> L79
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L78
        L76:
            r0 = r3
            goto L79
        L78:
            r0 = r2
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.debug.internal.logging.otel.android.c.w():java.lang.String");
    }

    @Override // com.onesignal.otel.g
    public String x() {
        return (String) this.f24250p.getValue();
    }

    public boolean z() {
        return ((Boolean) this.f24255u.getValue()).booleanValue();
    }
}
