package com.facebook;

import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1423o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f20138b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f20139a;

    /* JADX INFO: renamed from: com.facebook.o$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1423o(SharedPreferences sharedPreferences) {
        kotlin.jvm.internal.q.g(sharedPreferences, "sharedPreferences");
        this.f20139a = sharedPreferences;
    }

    public final void a() {
        this.f20139a.edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
    }

    public final void b(C1422n authenticationToken) {
        kotlin.jvm.internal.q.g(authenticationToken, "authenticationToken");
        try {
            this.f20139a.edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", authenticationToken.j().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1423o() {
        SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
        kotlin.jvm.internal.q.f(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
        this(sharedPreferences);
    }
}
