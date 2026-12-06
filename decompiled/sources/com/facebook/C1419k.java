package com.facebook;

import V2.C1010n;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1419k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f20033f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static C1419k f20034g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k0.a f20035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1379b f20036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C1378a f20037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f20038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f20039e;

    /* JADX INFO: renamed from: com.facebook.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Q c(C1378a c1378a, Q.b bVar) {
            e eVarF = f(c1378a);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", eVarF.a());
            bundle.putString("client_id", c1378a.o());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            Q qX = Q.f19280n.x(c1378a, eVarF.b(), bVar);
            qX.J(bundle);
            qX.I(X.GET);
            return qX;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Q d(C1378a c1378a, Q.b bVar) {
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            Q qX = Q.f19280n.x(c1378a, "me/permissions", bVar);
            qX.J(bundle);
            qX.I(X.GET);
            return qX;
        }

        private final e f(C1378a c1378a) {
            String strA = c1378a.A();
            if (strA == null) {
                strA = "facebook";
            }
            return kotlin.jvm.internal.q.b(strA, "instagram") ? new c() : new b();
        }

        public final C1419k e() {
            C1419k c1419k;
            C1419k c1419k2 = C1419k.f20034g;
            if (c1419k2 != null) {
                return c1419k2;
            }
            synchronized (this) {
                c1419k = C1419k.f20034g;
                if (c1419k == null) {
                    p139k0.a aVarB = p139k0.a.b(M.m());
                    kotlin.jvm.internal.q.f(aVarB, "getInstance(applicationContext)");
                    C1419k c1419k3 = new C1419k(aVarB, new C1379b());
                    C1419k.f20034g = c1419k3;
                    c1419k = c1419k3;
                }
            }
            return c1419k;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.k$b */
    public static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20040a = "oauth/access_token";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f20041b = "fb_extend_sso_token";

        @Override // com.facebook.C1419k.e
        public String a() {
            return this.f20041b;
        }

        @Override // com.facebook.C1419k.e
        public String b() {
            return this.f20040a;
        }
    }

    /* JADX INFO: renamed from: com.facebook.k$c */
    public static final class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20042a = "refresh_access_token";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f20043b = "ig_refresh_token";

        @Override // com.facebook.C1419k.e
        public String a() {
            return this.f20043b;
        }

        @Override // com.facebook.C1419k.e
        public String b() {
            return this.f20042a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.k$d */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f20046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f20047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f20048e;

        public final String a() {
            return this.f20044a;
        }

        public final Long b() {
            return this.f20047d;
        }

        public final int c() {
            return this.f20045b;
        }

        public final int d() {
            return this.f20046c;
        }

        public final String e() {
            return this.f20048e;
        }

        public final void f(String str) {
            this.f20044a = str;
        }

        public final void g(Long l10) {
            this.f20047d = l10;
        }

        public final void h(int i10) {
            this.f20045b = i10;
        }

        public final void i(int i10) {
            this.f20046c = i10;
        }

        public final void j(String str) {
            this.f20048e = str;
        }
    }

    /* JADX INFO: renamed from: com.facebook.k$e */
    public interface e {
        String a();

        String b();
    }

    public C1419k(p139k0.a localBroadcastManager, C1379b accessTokenCache) {
        kotlin.jvm.internal.q.g(localBroadcastManager, "localBroadcastManager");
        kotlin.jvm.internal.q.g(accessTokenCache, "accessTokenCache");
        this.f20035a = localBroadcastManager;
        this.f20036b = accessTokenCache;
        this.f20038d = new AtomicBoolean(false);
        this.f20039e = new Date(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A() {
        C1010n.n(V2.M.EAGER_FLUSHING_EVENT);
    }

    private final void B() {
        Context contextM = M.m();
        C1378a.c cVar = C1378a.f19351l;
        C1378a c1378aE = cVar.e();
        AlarmManager alarmManager = (AlarmManager) contextM.getSystemService("alarm");
        if (cVar.g()) {
            if ((c1378aE != null ? c1378aE.z() : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextM, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, c1378aE.z().getTime(), PendingIntent.getBroadcast(contextM, 0, intent, 67108864));
            } catch (Exception unused) {
            }
        }
    }

    private final boolean C() {
        C1378a c1378aM = m();
        if (c1378aM == null) {
            return false;
        }
        long time = new Date().getTime();
        return c1378aM.D().b() && time - this.f20039e.getTime() > 3600000 && time - c1378aM.B().getTime() > 86400000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(C1419k this$0, C1378a.InterfaceC0347a interfaceC0347a) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        this$0.q(interfaceC0347a);
    }

    private final void q(final C1378a.InterfaceC0347a interfaceC0347a) {
        final C1378a c1378aM = m();
        if (c1378aM == null) {
            if (interfaceC0347a != null) {
                interfaceC0347a.a(new C1512z("No current access token to refresh"));
                return;
            }
            return;
        }
        if (!this.f20038d.compareAndSet(false, true)) {
            if (interfaceC0347a != null) {
                interfaceC0347a.a(new C1512z("Refresh already in progress"));
                return;
            }
            return;
        }
        this.f20039e = new Date();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final d dVar = new d();
        final Q.b bVar = new Q.b() { // from class: com.facebook.e
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                C1419k.r(atomicBoolean, hashSet, hashSet2, hashSet3, w10);
            }
        };
        final Q.b bVar2 = new Q.b() { // from class: com.facebook.f
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                C1419k.s(dVar, w10);
            }
        };
        final Runnable runnable = new Runnable() { // from class: com.facebook.g
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C1419k.t(dVar, c1378aM, interfaceC0347a, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            }
        };
        a aVar = f20033f;
        Q qD = aVar.d(c1378aM, bVar);
        Q qC = aVar.c(c1378aM, bVar2);
        if (!kotlin.jvm.internal.q.b(c1378aM.A(), "gaming")) {
            V v10 = new V(qD, qC);
            v10.e(new V.a() { // from class: com.facebook.j
                @Override // com.facebook.V.a
                public final void a(V v11) {
                    C1419k.w(runnable, v11);
                }
            });
            v10.i();
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        Q.b bVar3 = new Q.b() { // from class: com.facebook.h
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                C1419k.u(bVar, atomicInteger, runnable, w10);
            }
        };
        Q.b bVar4 = new Q.b() { // from class: com.facebook.i
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                C1419k.v(bVar2, atomicInteger, runnable, w10);
            }
        };
        qD.E(bVar3);
        qC.E(bVar4);
        qD.l();
        qC.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00a1, please report this as an issue */
    public static final void r(AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set expiredPermissions, W response) {
        JSONArray jSONArrayOptJSONArray;
        kotlin.jvm.internal.q.g(permissionsCallSucceeded, "$permissionsCallSucceeded");
        kotlin.jvm.internal.q.g(permissions, "$permissions");
        kotlin.jvm.internal.q.g(declinedPermissions, "$declinedPermissions");
        kotlin.jvm.internal.q.g(expiredPermissions, "$expiredPermissions");
        kotlin.jvm.internal.q.g(response, "response");
        JSONObject jSONObjectD = response.d();
        if (jSONObjectD == null || (jSONArrayOptJSONArray = jSONObjectD.optJSONArray("data")) == null) {
            return;
        }
        permissionsCallSucceeded.set(true);
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("permission");
                String status = jSONObjectOptJSONObject.optString("status");
                if (!p286v4.Y.e0(strOptString) && !p286v4.Y.e0(status)) {
                    kotlin.jvm.internal.q.f(status, "status");
                    Locale US = Locale.US;
                    kotlin.jvm.internal.q.f(US, "US");
                    String status2 = status.toLowerCase(US);
                    kotlin.jvm.internal.q.f(status2, "this as java.lang.String).toLowerCase(locale)");
                    kotlin.jvm.internal.q.f(status2, "status");
                    int iHashCode = status2.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && status2.equals("declined")) {
                                declinedPermissions.add(strOptString);
                            } else {
                                Log.w("AccessTokenManager", "Unexpected status: " + status2);
                            }
                        } else if (status2.equals("granted")) {
                            permissions.add(strOptString);
                        } else {
                            Log.w("AccessTokenManager", "Unexpected status: " + status2);
                        }
                    } else if (status2.equals("expired")) {
                        expiredPermissions.add(strOptString);
                    } else {
                        Log.w("AccessTokenManager", "Unexpected status: " + status2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(d refreshResult, W response) {
        kotlin.jvm.internal.q.g(refreshResult, "$refreshResult");
        kotlin.jvm.internal.q.g(response, "response");
        JSONObject jSONObjectD = response.d();
        if (jSONObjectD == null) {
            return;
        }
        refreshResult.f(jSONObjectD.optString("access_token"));
        refreshResult.h(jSONObjectD.optInt("expires_at"));
        refreshResult.i(jSONObjectD.optInt("expires_in"));
        refreshResult.g(Long.valueOf(jSONObjectD.optLong("data_access_expiration_time")));
        refreshResult.j(jSONObjectD.optString("graph_domain", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(d refreshResult, C1378a c1378a, C1378a.InterfaceC0347a interfaceC0347a, AtomicBoolean permissionsCallSucceeded, Set permissions, Set declinedPermissions, Set expiredPermissions, C1419k this$0) throws Throwable {
        boolean z10;
        C1378a c1378a2;
        a aVar;
        kotlin.jvm.internal.q.g(refreshResult, "$refreshResult");
        kotlin.jvm.internal.q.g(permissionsCallSucceeded, "$permissionsCallSucceeded");
        kotlin.jvm.internal.q.g(permissions, "$permissions");
        kotlin.jvm.internal.q.g(declinedPermissions, "$declinedPermissions");
        kotlin.jvm.internal.q.g(expiredPermissions, "$expiredPermissions");
        kotlin.jvm.internal.q.g(this$0, "this$0");
        String strA = refreshResult.a();
        int iC = refreshResult.c();
        Long lB = refreshResult.b();
        String strE = refreshResult.e();
        try {
            a aVar2 = f20033f;
            if (aVar2.e().m() != null) {
                try {
                    C1378a c1378aM = aVar2.e().m();
                    if ((c1378aM != null ? c1378aM.F() : null) == c1378a.F()) {
                        if (!permissionsCallSucceeded.get() && strA == null && iC == 0) {
                            if (interfaceC0347a != null) {
                                interfaceC0347a.a(new C1512z("Failed to refresh access token"));
                            }
                            this$0.f20038d.set(false);
                            return;
                        }
                        Date dateZ = c1378a.z();
                        if (refreshResult.c() != 0) {
                            aVar = aVar2;
                            dateZ = new Date(((long) refreshResult.c()) * 1000);
                        } else {
                            aVar = aVar2;
                            if (refreshResult.d() != 0) {
                                dateZ = new Date((((long) refreshResult.d()) * 1000) + new Date().getTime());
                            }
                        }
                        Date date = dateZ;
                        if (strA == null) {
                            strA = c1378a.E();
                        }
                        String str = strA;
                        String strO = c1378a.o();
                        String strF = c1378a.F();
                        Set setC = permissionsCallSucceeded.get() ? permissions : c1378a.C();
                        Set setX = permissionsCallSucceeded.get() ? declinedPermissions : c1378a.x();
                        Set setY = permissionsCallSucceeded.get() ? expiredPermissions : c1378a.y();
                        EnumC1420l enumC1420lD = c1378a.D();
                        Date date2 = new Date();
                        Date date3 = lB != null ? new Date(lB.longValue() * 1000) : c1378a.w();
                        if (strE == null) {
                            strE = c1378a.A();
                        }
                        c1378a2 = new C1378a(str, strO, strF, setC, setX, setY, enumC1420lD, date, date2, date3, strE);
                        try {
                            aVar.e().y(c1378a2);
                            this$0.f20038d.set(false);
                            if (interfaceC0347a != null) {
                                interfaceC0347a.b(c1378a2);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            z10 = false;
                            this$0.f20038d.set(z10);
                            if (interfaceC0347a != null && c1378a2 != null) {
                                interfaceC0347a.b(c1378a2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z10 = false;
                    c1378a2 = null;
                    this$0.f20038d.set(z10);
                    if (interfaceC0347a != null) {
                        interfaceC0347a.b(c1378a2);
                    }
                    throw th;
                }
            }
            if (interfaceC0347a != null) {
                interfaceC0347a.a(new C1512z("No current access token to refresh"));
            }
            this$0.f20038d.set(false);
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(Q.b permissionsCallback, AtomicInteger completedCount, Runnable onAllCompleted, W response) {
        kotlin.jvm.internal.q.g(permissionsCallback, "$permissionsCallback");
        kotlin.jvm.internal.q.g(completedCount, "$completedCount");
        kotlin.jvm.internal.q.g(onAllCompleted, "$onAllCompleted");
        kotlin.jvm.internal.q.g(response, "response");
        permissionsCallback.a(response);
        if (completedCount.incrementAndGet() == 2) {
            onAllCompleted.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(Q.b extendCallback, AtomicInteger completedCount, Runnable onAllCompleted, W response) {
        kotlin.jvm.internal.q.g(extendCallback, "$extendCallback");
        kotlin.jvm.internal.q.g(completedCount, "$completedCount");
        kotlin.jvm.internal.q.g(onAllCompleted, "$onAllCompleted");
        kotlin.jvm.internal.q.g(response, "response");
        extendCallback.a(response);
        if (completedCount.incrementAndGet() == 2) {
            onAllCompleted.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(Runnable onAllCompleted, V it) {
        kotlin.jvm.internal.q.g(onAllCompleted, "$onAllCompleted");
        kotlin.jvm.internal.q.g(it, "it");
        onAllCompleted.run();
    }

    private final void x(C1378a c1378a, C1378a c1378a2) {
        Intent intent = new Intent(M.m(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", c1378a);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", c1378a2);
        this.f20035a.d(intent);
    }

    private final void z(C1378a c1378a, boolean z10) {
        C1378a c1378a2 = this.f20037c;
        String strF = c1378a2 != null ? c1378a2.F() : null;
        String strF2 = c1378a != null ? c1378a.F() : null;
        if (strF != null && !kotlin.jvm.internal.q.b(strF, strF2)) {
            M.u().execute(new Runnable() { // from class: com.facebook.c
                @Override // java.lang.Runnable
                public final void run() {
                    C1419k.A();
                }
            });
        }
        this.f20037c = c1378a;
        this.f20038d.set(false);
        this.f20039e = new Date(0L);
        if (z10) {
            if (c1378a != null) {
                this.f20036b.g(c1378a);
            } else {
                this.f20036b.a();
                p286v4.Y.i(M.m());
            }
        }
        if (p286v4.Y.e(c1378a2, c1378a)) {
            return;
        }
        x(c1378a2, c1378a);
        B();
    }

    public final void k() {
        x(m(), m());
    }

    public final void l() {
        if (C()) {
            o(null);
        }
    }

    public final C1378a m() {
        return this.f20037c;
    }

    public final boolean n() {
        C1378a c1378aF = this.f20036b.f();
        if (c1378aF == null) {
            return false;
        }
        z(c1378aF, false);
        return true;
    }

    public final void o(final C1378a.InterfaceC0347a interfaceC0347a) {
        if (kotlin.jvm.internal.q.b(Looper.getMainLooper(), Looper.myLooper())) {
            q(interfaceC0347a);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.facebook.d
                @Override // java.lang.Runnable
                public final void run() {
                    C1419k.p(this.f19389a, interfaceC0347a);
                }
            });
        }
    }

    public final void y(C1378a c1378a) {
        z(c1378a, true);
    }
}
