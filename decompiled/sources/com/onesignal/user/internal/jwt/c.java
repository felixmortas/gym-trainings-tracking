package com.onesignal.user.internal.jwt;

import com.onesignal.d;
import com.onesignal.g;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W7.a f25982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f25983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.common.events.b f25985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.common.events.b f25986e;

    static final class a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25987a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25989c;

        /* JADX INFO: renamed from: com.onesignal.user.internal.jwt.c$a$a, reason: collision with other inner class name */
        static final class C0475a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f25990a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f25991b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0475a(c cVar, String str) {
                super(1);
                this.f25990a = cVar;
                this.f25991b = str;
            }

            public final void a(d listener) {
                Object objB;
                q.g(listener, "listener");
                String str = this.f25991b;
                try {
                    vb.r.a aVar = p293vb.r.f36884b;
                    listener.a(new g(str));
                    objB = p293vb.r.b(H.f36859a);
                } catch (Throwable th) {
                    vb.r.a aVar2 = p293vb.r.f36884b;
                    objB = p293vb.r.b(s.a(th));
                }
                String str2 = this.f25991b;
                Throwable thE = p293vb.r.e(objB);
                if (thE != null) {
                    com.onesignal.debug.internal.logging.a.w("JwtTokenStore: IUserJwtInvalidatedListener threw for externalId=" + str2, thE);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                android.support.v4.media.session.b.a(obj);
                a(null);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Ab.d dVar) {
            super(1, dVar);
            this.f25989c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return c.this.new a(this.f25989c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25987a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            c.this.f25986e.d(new C0475a(c.this, this.f25989c));
            return H.f36859a;
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25992a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f25992a = str;
        }

        public final void a(com.onesignal.user.internal.jwt.a it) {
            q.g(it, "it");
            it.m(this.f25992a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.user.internal.jwt.a) obj);
            return H.f36859a;
        }
    }

    public c(W7.a _prefs) {
        q.g(_prefs, "_prefs");
        this.f25982a = _prefs;
        this.f25983b = new LinkedHashMap();
        this.f25985d = new com.onesignal.common.events.b();
        this.f25986e = new com.onesignal.common.events.b();
    }

    private final void c() {
        if (this.f25984c) {
            return;
        }
        String strA = W7.a.C0184a.a(this.f25982a, "OneSignal", "PREFS_OS_JWT_TOKENS", null, 4, null);
        if (strA != null) {
            try {
                JSONObject jSONObject = new JSONObject(strA);
                Iterator<String> itKeys = jSONObject.keys();
                q.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Map map = this.f25983b;
                    q.d(next);
                    String string = jSONObject.getString(next);
                    q.f(string, "getString(...)");
                    map.put(next, string);
                }
            } catch (JSONException e10) {
                com.onesignal.debug.internal.logging.a.x("JwtTokenStore: failed to parse persisted tokens, starting fresh: " + e10.getMessage(), null, 2, null);
            }
        }
        this.f25984c = true;
    }

    private final void f() {
        this.f25982a.f("OneSignal", "PREFS_OS_JWT_TOKENS", new JSONObject(L.x(this.f25983b)).toString());
    }

    public final void b(com.onesignal.user.internal.jwt.a listener) {
        q.g(listener, "listener");
        this.f25985d.B(listener);
    }

    public final String d(String externalId) {
        String str;
        q.g(externalId, "externalId");
        synchronized (this.f25983b) {
            c();
            str = (String) this.f25983b.get(externalId);
        }
        return str;
    }

    public final void e(String externalId) {
        boolean z10;
        q.g(externalId, "externalId");
        synchronized (this.f25983b) {
            try {
                c();
                z10 = this.f25983b.remove(externalId) != null;
                if (z10) {
                    f();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            com.onesignal.common.threading.b.f23724a.c(new a(externalId, null));
        }
    }

    public final void g(String externalId, String str) {
        boolean zB;
        q.g(externalId, "externalId");
        if (str == null) {
            return;
        }
        synchronized (this.f25983b) {
            try {
                c();
                zB = q.b(this.f25983b.get(externalId), str);
                this.f25983b.put(externalId, str);
                if (!zB) {
                    f();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zB) {
            return;
        }
        this.f25985d.d(new b(externalId));
    }
}
