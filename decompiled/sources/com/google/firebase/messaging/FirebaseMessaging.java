package com.google.firebase.messaging;

import O5.C0824a;
import S5.AbstractC0905q;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2260f;
import p197o6.InterfaceC2262h;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static a0 f23416m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static ScheduledExecutorService f23418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f23419p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R6.e f23420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f23421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f23422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final V f23423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f23424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f23425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f23426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbstractC2263i f23427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final I f23428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f23430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f23415l = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static p078f7.b f23417n = new p078f7.b() { // from class: com.google.firebase.messaging.r
        @Override // p078f7.b
        public final Object get() {
            return FirebaseMessaging.d();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p036c7.d f23431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p036c7.b f23433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f23434d;

        a(p036c7.d dVar) {
            this.f23431a = dVar;
        }

        public static /* synthetic */ void a(a aVar, p036c7.a aVar2) {
            if (aVar.c()) {
                FirebaseMessaging.this.A();
            }
        }

        private Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextJ = FirebaseMessaging.this.f23420a.j();
            SharedPreferences sharedPreferences = contextJ.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextJ.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextJ.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f23432b) {
                    return;
                }
                Boolean boolD = d();
                this.f23434d = boolD;
                if (boolD == null) {
                    p036c7.b bVar = new p036c7.b() { // from class: com.google.firebase.messaging.A
                        @Override // p036c7.b
                        public final void a(p036c7.a aVar) {
                            FirebaseMessaging.a.a(this.f23401a, aVar);
                        }
                    };
                    this.f23433c = bVar;
                    this.f23431a.a(R6.b.class, bVar);
                }
                this.f23432b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f23434d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f23420a.s();
        }
    }

    FirebaseMessaging(R6.e eVar, p064e7.a aVar, p078f7.b bVar, p078f7.b bVar2, p092g7.e eVar2, p078f7.b bVar3, p036c7.d dVar) {
        this(eVar, aVar, bVar, bVar2, eVar2, bVar3, dVar, new I(eVar.j()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        if (C(q())) {
            z();
        }
    }

    public static /* synthetic */ AbstractC2263i a(FirebaseMessaging firebaseMessaging, String str, a0.a aVar, String str2) {
        n(firebaseMessaging.f23421b).f(firebaseMessaging.o(), str, str2, firebaseMessaging.f23428i.a());
        if (aVar == null || !str2.equals(aVar.f23491a)) {
            firebaseMessaging.u(str2);
        }
        return p197o6.l.e(str2);
    }

    public static /* synthetic */ void b(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.v()) {
            firebaseMessaging.A();
        }
    }

    public static /* synthetic */ void c(FirebaseMessaging firebaseMessaging, p197o6.j jVar) {
        firebaseMessaging.getClass();
        try {
            jVar.c(firebaseMessaging.k());
        } catch (Exception e10) {
            jVar.b(e10);
        }
    }

    public static /* synthetic */ p222q5.i d() {
        return null;
    }

    public static /* synthetic */ void f(FirebaseMessaging firebaseMessaging, C0824a c0824a) {
        firebaseMessaging.getClass();
        if (c0824a != null) {
            H.v(c0824a.d());
            firebaseMessaging.s();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(R6.e eVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) eVar.i(FirebaseMessaging.class);
        AbstractC0905q.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static /* synthetic */ void h(FirebaseMessaging firebaseMessaging, f0 f0Var) {
        if (firebaseMessaging.v()) {
            f0Var.n();
        }
    }

    private static synchronized a0 n(Context context) {
        try {
            if (f23416m == null) {
                f23416m = new a0(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f23416m;
    }

    private String o() {
        return "[DEFAULT]".equals(this.f23420a.l()) ? "" : this.f23420a.n();
    }

    public static p222q5.i r() {
        return (p222q5.i) f23417n.get();
    }

    private void s() {
        this.f23422c.e().f(this.f23425f, new InterfaceC2260f() { // from class: com.google.firebase.messaging.x
            @Override // p197o6.InterfaceC2260f
            public final void onSuccess(Object obj) {
                FirebaseMessaging.f(this.f23586a, (C0824a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        O.c(this.f23421b);
        Q.f(this.f23421b, this.f23422c, y());
        if (y()) {
            s();
        }
    }

    private void u(String str) {
        if ("[DEFAULT]".equals(this.f23420a.l())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f23420a.l());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C1784n(this.f23421b).g(intent);
        }
    }

    private boolean y() {
        O.c(this.f23421b);
        if (!O.d(this.f23421b)) {
            return false;
        }
        if (this.f23420a.i(S6.a.class) != null) {
            return true;
        }
        return H.a() && f23417n != null;
    }

    private synchronized void z() {
        if (!this.f23429j) {
            B(0L);
        }
    }

    synchronized void B(long j10) {
        l(new b0(this, Math.min(Math.max(30L, 2 * j10), f23415l)), j10);
        this.f23429j = true;
    }

    boolean C(a0.a aVar) {
        return aVar == null || aVar.b(this.f23428i.a());
    }

    String k() throws IOException {
        final a0.a aVarQ = q();
        if (!C(aVarQ)) {
            return aVarQ.f23491a;
        }
        final String strC = I.c(this.f23420a);
        try {
            return (String) p197o6.l.a(this.f23423d.b(strC, new V.a() { // from class: com.google.firebase.messaging.y
                @Override // com.google.firebase.messaging.V.a
                public final AbstractC2263i start() {
                    FirebaseMessaging firebaseMessaging = this.f23587a;
                    return firebaseMessaging.f23422c.f().p(firebaseMessaging.f23426g, new InterfaceC2262h() { // from class: com.google.firebase.messaging.z
                        @Override // p197o6.InterfaceC2262h
                        public final AbstractC2263i a(Object obj) {
                            return FirebaseMessaging.a(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e10) {
            throw new IOException(e10);
        }
    }

    void l(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f23418o == null) {
                    f23418o = new ScheduledThreadPoolExecutor(1, new Y5.b("TAG"));
                }
                f23418o.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context m() {
        return this.f23421b;
    }

    public AbstractC2263i p() {
        final p197o6.j jVar = new p197o6.j();
        this.f23425f.execute(new Runnable() { // from class: com.google.firebase.messaging.s
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.c(this.f23580a, jVar);
            }
        });
        return jVar.a();
    }

    a0.a q() {
        return n(this.f23421b).d(o(), I.c(this.f23420a));
    }

    public boolean v() {
        return this.f23424e.c();
    }

    boolean w() {
        return this.f23428i.g();
    }

    synchronized void x(boolean z10) {
        this.f23429j = z10;
    }

    FirebaseMessaging(R6.e eVar, p064e7.a aVar, p078f7.b bVar, p078f7.b bVar2, p092g7.e eVar2, p078f7.b bVar3, p036c7.d dVar, I i10) {
        this(eVar, aVar, bVar3, dVar, i10, new D(eVar, i10, bVar, bVar2, eVar2), AbstractC1785o.f(), AbstractC1785o.c(), AbstractC1785o.b());
    }

    FirebaseMessaging(R6.e eVar, p064e7.a aVar, p078f7.b bVar, p036c7.d dVar, I i10, D d10, Executor executor, Executor executor2, Executor executor3) {
        this.f23429j = false;
        f23417n = bVar;
        this.f23420a = eVar;
        this.f23424e = new a(dVar);
        Context contextJ = eVar.j();
        this.f23421b = contextJ;
        C1787q c1787q = new C1787q();
        this.f23430k = c1787q;
        this.f23428i = i10;
        this.f23422c = d10;
        this.f23423d = new V(executor);
        this.f23425f = executor2;
        this.f23426g = executor3;
        Context contextJ2 = eVar.j();
        if (contextJ2 instanceof Application) {
            ((Application) contextJ2).registerActivityLifecycleCallbacks(c1787q);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextJ2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.a(new p064e7.a.InterfaceC0525a() { // from class: com.google.firebase.messaging.t
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.u
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.b(this.f23583a);
            }
        });
        AbstractC2263i abstractC2263iE = f0.e(this, i10, d10, contextJ, AbstractC1785o.g());
        this.f23427h = abstractC2263iE;
        abstractC2263iE.f(executor2, new InterfaceC2260f() { // from class: com.google.firebase.messaging.v
            @Override // p197o6.InterfaceC2260f
            public final void onSuccess(Object obj) {
                FirebaseMessaging.h(this.f23584a, (f0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f23585a.t();
            }
        });
    }
}
