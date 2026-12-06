package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f23489a;

    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f23490d = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f23491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f23492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f23493c;

        private a(String str, String str2, long j10) {
            this.f23491a = str;
            this.f23492b = str2;
            this.f23493c = j10;
        }

        static String a(String str, String str2, long j10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j10);
                return jSONObject.toString();
            } catch (JSONException e10) {
                Log.w("FirebaseMessaging", "Failed to encode token: " + e10);
                return null;
            }
        }

        static a c(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new a(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new a(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e10) {
                Log.w("FirebaseMessaging", "Failed to parse token: " + e10);
                return null;
            }
        }

        boolean b(String str) {
            return System.currentTimeMillis() > this.f23493c + f23490d || !str.equals(this.f23492b);
        }
    }

    public a0(Context context) {
        this.f23489a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a(context, "com.google.android.gms.appid-no-backup");
    }

    private void a(Context context, String str) {
        File file = new File(androidx.core.content.c.h(context), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || e()) {
                return;
            }
            Log.i("FirebaseMessaging", "App restored, clearing state");
            c();
        } catch (IOException e10) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e10.getMessage());
            }
        }
    }

    private String b(String str, String str2) {
        return str + "|T|" + str2 + com.amazon.a.a.o.b.f.f17906c + "*";
    }

    public synchronized void c() {
        this.f23489a.edit().clear().commit();
    }

    public synchronized a d(String str, String str2) {
        return a.c(this.f23489a.getString(b(str, str2), null));
    }

    public synchronized boolean e() {
        return this.f23489a.getAll().isEmpty();
    }

    public synchronized void f(String str, String str2, String str3, String str4) {
        String strA = a.a(str3, str4, System.currentTimeMillis());
        if (strA == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f23489a.edit();
        editorEdit.putString(b(str, str2), strA);
        editorEdit.commit();
    }
}
