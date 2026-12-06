package com.facebook;

import android.content.SharedPreferences;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1379b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f19377d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f19378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0348b f19379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Y f19380c;

    /* JADX INFO: renamed from: com.facebook.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.b$b, reason: collision with other inner class name */
    public static final class C0348b {
        public final Y a() {
            return new Y(M.m(), null, 2, null);
        }
    }

    public C1379b(SharedPreferences sharedPreferences, C0348b tokenCachingStrategyFactory) {
        kotlin.jvm.internal.q.g(sharedPreferences, "sharedPreferences");
        kotlin.jvm.internal.q.g(tokenCachingStrategyFactory, "tokenCachingStrategyFactory");
        this.f19378a = sharedPreferences;
        this.f19379b = tokenCachingStrategyFactory;
    }

    private final C1378a b() {
        String string = this.f19378a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string == null) {
            return null;
        }
        try {
            return C1378a.f19351l.b(new JSONObject(string));
        } catch (JSONException unused) {
            return null;
        }
    }

    private final C1378a c() {
        Bundle bundleC = d().c();
        if (bundleC == null || !Y.f19338c.g(bundleC)) {
            return null;
        }
        return C1378a.f19351l.c(bundleC);
    }

    private final Y d() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            if (this.f19380c == null) {
                synchronized (this) {
                    try {
                        if (this.f19380c == null) {
                            this.f19380c = this.f19379b.a();
                        }
                        p293vb.H h10 = p293vb.H.f36859a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Y y10 = this.f19380c;
            if (y10 != null) {
                return y10;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th2) {
            A4.a.b(th2, this);
            return null;
        }
    }

    private final boolean e() {
        return this.f19378a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    private final boolean h() {
        return M.K();
    }

    public final void a() {
        this.f19378a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (h()) {
            d().a();
        }
    }

    public final C1378a f() {
        if (e()) {
            return b();
        }
        if (!h()) {
            return null;
        }
        C1378a c1378aC = c();
        if (c1378aC != null) {
            g(c1378aC);
            d().a();
        }
        return c1378aC;
    }

    public final void g(C1378a accessToken) {
        kotlin.jvm.internal.q.g(accessToken, "accessToken");
        try {
            this.f19378a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.J().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1379b() {
        SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        kotlin.jvm.internal.q.f(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
        this(sharedPreferences, new C0348b());
    }
}
