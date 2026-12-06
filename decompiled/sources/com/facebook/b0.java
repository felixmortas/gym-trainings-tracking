package com.facebook;

import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f19381b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f19382a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b0() {
        SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        kotlin.jvm.internal.q.f(sharedPreferences, "getApplicationContext()\n…ME, Context.MODE_PRIVATE)");
        this.f19382a = sharedPreferences;
    }

    public final void a() {
        this.f19382a.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
    }

    public final a0 b() {
        String string = this.f19382a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (string != null) {
            try {
                return new a0(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public final void c(a0 profile) {
        kotlin.jvm.internal.q.g(profile, "profile");
        JSONObject jSONObjectA = profile.A();
        if (jSONObjectA != null) {
            this.f19382a.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObjectA.toString()).apply();
        }
    }
}
