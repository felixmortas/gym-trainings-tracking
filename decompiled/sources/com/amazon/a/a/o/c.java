package com.amazon.a.a.o;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17909a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f17910b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f17911c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17912d = "Kiwi";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f17913e;

    public c(String str) {
        this.f17913e = str;
    }

    private String d(String str) {
        return this.f17913e + ": " + str;
    }

    public void a(String str) {
        if (f17909a) {
            Log.d(f17912d, d(str));
        }
    }

    public void b(String str) {
        if (f17910b) {
            Log.e(f17912d, d(str));
        }
    }

    public void c(String str) {
        if (f17911c) {
            Log.e(f17912d, "TEST-" + d(str));
        }
    }

    public void a(String str, Throwable th) {
        if (f17909a) {
            Log.d(f17912d, d(str), th);
        }
    }

    public void b(String str, Throwable th) {
        if (f17910b) {
            Log.e(f17912d, d(str), th);
        }
    }

    public static void a() {
        f17911c = true;
    }

    public static boolean b() {
        return f17911c;
    }
}
