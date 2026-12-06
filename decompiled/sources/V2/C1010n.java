package V2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.facebook.C1378a;
import com.facebook.Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import p286v4.C2319w;

/* JADX INFO: renamed from: V2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1010n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ScheduledFuture f8690f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1010n f8685a = new C1010n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8686b = C1010n.class.getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f8687c = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile C1002f f8688d = new C1002f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ScheduledExecutorService f8689e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Runnable f8691g = new Runnable() { // from class: V2.i
        @Override // java.lang.Runnable
        public final void run() {
            C1010n.o();
        }
    };

    private C1010n() {
    }

    public static final void g(final C0997a accessTokenAppId, final C1001e appEvent) {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppId, "accessTokenAppId");
            kotlin.jvm.internal.q.g(appEvent, "appEvent");
            f8689e.execute(new Runnable() { // from class: V2.j
                @Override // java.lang.Runnable
                public final void run() {
                    C1010n.h(accessTokenAppId, appEvent);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(C0997a accessTokenAppId, C1001e appEvent) {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppId, "$accessTokenAppId");
            kotlin.jvm.internal.q.g(appEvent, "$appEvent");
            f8688d.a(accessTokenAppId, appEvent);
            if (C1012p.f8694b.e() != C1012p.b.EXPLICIT_ONLY && f8688d.d() > f8687c) {
                n(M.EVENT_THRESHOLD);
            } else if (f8690f == null) {
                f8690f = f8689e.schedule(f8691g, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    public static final com.facebook.Q i(final C0997a accessTokenAppId, final V appEvents, boolean z10, final O flushState) {
        if (A4.a.c(C1010n.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppId, "accessTokenAppId");
            kotlin.jvm.internal.q.g(appEvents, "appEvents");
            kotlin.jvm.internal.q.g(flushState, "flushState");
            String strB = accessTokenAppId.b();
            C2319w c2319wV = p286v4.A.v(strB, false);
            com.facebook.Q.c cVar = com.facebook.Q.f19280n;
            kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
            String str = String.format("%s/activities", Arrays.copyOf(new Object[]{strB}, 1));
            kotlin.jvm.internal.q.f(str, "format(format, *args)");
            final com.facebook.Q qA = cVar.A(null, str, null, null);
            qA.F(true);
            Bundle bundleU = qA.u();
            if (bundleU == null) {
                bundleU = new Bundle();
            }
            String strA = accessTokenAppId.a();
            if (strA == null) {
                C1378a c1378aE = C1378a.f19351l.e();
                strA = c1378aE != null ? c1378aE.E() : null;
            }
            if (strA != null) {
                bundleU.putString("access_token", strA);
            }
            String strE = P.f8611b.e();
            if (strE != null) {
                bundleU.putString("device_token", strE);
            }
            String strL = C1015t.f8712c.l();
            if (strL != null) {
                bundleU.putString("install_referrer", strL);
            }
            qA.J(bundleU);
            int iE = appEvents.e(qA, com.facebook.M.m(), c2319wV != null ? c2319wV.B() : false, z10);
            if (iE == 0) {
                return null;
            }
            flushState.c(flushState.a() + iE);
            qA.E(new com.facebook.Q.b() { // from class: V2.l
                @Override // com.facebook.Q.b
                public final void a(com.facebook.W w10) {
                    C1010n.j(accessTokenAppId, qA, appEvents, flushState, w10);
                }
            });
            return qA;
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(C0997a accessTokenAppId, com.facebook.Q postRequest, V appEvents, O flushState, com.facebook.W response) {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppId, "$accessTokenAppId");
            kotlin.jvm.internal.q.g(postRequest, "$postRequest");
            kotlin.jvm.internal.q.g(appEvents, "$appEvents");
            kotlin.jvm.internal.q.g(flushState, "$flushState");
            kotlin.jvm.internal.q.g(response, "response");
            q(accessTokenAppId, postRequest, response, appEvents, flushState);
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    public static final List k(C1002f appEventCollection, O flushResults) {
        if (A4.a.c(C1010n.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(appEventCollection, "appEventCollection");
            kotlin.jvm.internal.q.g(flushResults, "flushResults");
            boolean zB = com.facebook.M.B(com.facebook.M.m());
            ArrayList arrayList = new ArrayList();
            for (C0997a c0997a : appEventCollection.f()) {
                V vC = appEventCollection.c(c0997a);
                if (vC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                com.facebook.Q qI = i(c0997a, vC, zB, flushResults);
                if (qI != null) {
                    arrayList.add(qI);
                    if (X2.d.f9351a.f()) {
                        X2.g.l(qI);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
            return null;
        }
    }

    public static final void l(final M reason) {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(reason, "reason");
            f8689e.execute(new Runnable() { // from class: V2.h
                @Override // java.lang.Runnable
                public final void run() {
                    C1010n.m(reason);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(M reason) {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(reason, "$reason");
            n(reason);
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    public static final void n(M reason) {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(reason, "reason");
            f8688d.b(C1003g.a());
            try {
                O oU = u(reason, f8688d);
                if (oU != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", oU.a());
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", oU.b());
                    p139k0.a.b(com.facebook.M.m()).d(intent);
                }
            } catch (Exception e10) {
                Log.w(f8686b, "Caught unexpected exception while flushing app events: ", e10);
            }
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o() {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            f8690f = null;
            if (C1012p.f8694b.e() != C1012p.b.EXPLICIT_ONLY) {
                n(M.TIMER);
            }
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    public static final Set p() {
        if (A4.a.c(C1010n.class)) {
            return null;
        }
        try {
            return f8688d.f();
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
            return null;
        }
    }

    public static final void q(final C0997a accessTokenAppId, com.facebook.Q request, com.facebook.W response, final V appEvents, O flushState) {
        String string;
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppId, "accessTokenAppId");
            kotlin.jvm.internal.q.g(request, "request");
            kotlin.jvm.internal.q.g(response, "response");
            kotlin.jvm.internal.q.g(appEvents, "appEvents");
            kotlin.jvm.internal.q.g(flushState, "flushState");
            com.facebook.C cB = response.b();
            String str = "Success";
            N n10 = N.SUCCESS;
            if (cB != null) {
                if (cB.o() == -1) {
                    str = "Failed: No Connectivity";
                    n10 = N.NO_CONNECTIVITY;
                } else {
                    kotlin.jvm.internal.N n11 = kotlin.jvm.internal.N.f30998a;
                    str = String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{response.toString(), cB.toString()}, 2));
                    kotlin.jvm.internal.q.f(str, "format(format, *args)");
                    n10 = N.SERVER_ERROR;
                }
            }
            if (com.facebook.M.L(Z.APP_EVENTS)) {
                try {
                    string = new JSONArray((String) request.w()).toString(2);
                    kotlin.jvm.internal.q.f(string, "{\n            val jsonAr…y.toString(2)\n          }");
                } catch (JSONException unused) {
                    string = "<Can't encode events for debug logging>";
                }
                v4.J.a aVar = p286v4.J.f36463e;
                Z z10 = Z.APP_EVENTS;
                String TAG = f8686b;
                kotlin.jvm.internal.q.f(TAG, "TAG");
                aVar.c(z10, TAG, "Flush completed\nParams: %s\n  Result: %s\n  Events JSON: %s", String.valueOf(request.q()), str, string);
            }
            appEvents.b(cB != null);
            N n12 = N.NO_CONNECTIVITY;
            if (n10 == n12) {
                com.facebook.M.u().execute(new Runnable() { // from class: V2.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1010n.r(accessTokenAppId, appEvents);
                    }
                });
            }
            if (n10 == N.SUCCESS || flushState.b() == n12) {
                return;
            }
            flushState.d(n10);
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(C0997a accessTokenAppId, V appEvents) {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppId, "$accessTokenAppId");
            kotlin.jvm.internal.q.g(appEvents, "$appEvents");
            C1011o.a(accessTokenAppId, appEvents);
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    public static final void s() {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            f8689e.execute(new Runnable() { // from class: V2.k
                @Override // java.lang.Runnable
                public final void run() {
                    C1010n.t();
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t() {
        if (A4.a.c(C1010n.class)) {
            return;
        }
        try {
            C1011o.b(f8688d);
            f8688d = new C1002f();
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
        }
    }

    public static final O u(M reason, C1002f appEventCollection) {
        if (A4.a.c(C1010n.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.q.g(reason, "reason");
            kotlin.jvm.internal.q.g(appEventCollection, "appEventCollection");
            O o10 = new O();
            List listK = k(appEventCollection, o10);
            if (listK.isEmpty()) {
                return null;
            }
            v4.J.a aVar = p286v4.J.f36463e;
            Z z10 = Z.APP_EVENTS;
            String TAG = f8686b;
            kotlin.jvm.internal.q.f(TAG, "TAG");
            aVar.c(z10, TAG, "Flushing %d events due to %s.", Integer.valueOf(o10.a()), reason.toString());
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                ((com.facebook.Q) it.next()).k();
            }
            return o10;
        } catch (Throwable th) {
            A4.a.b(th, C1010n.class);
            return null;
        }
    }
}
