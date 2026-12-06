package com.amazon.a.a.m;

import com.amazon.a.a.k.d;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f17677a = "DATA_AUTHENTICATION_KEY";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f17678b = "APPLICATION_LICENSE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f17679c = "LICENSE_FAILURE_CONTENT";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f17680d = "LICENSE_FAILURE_RAW_EXCEPTION";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f17681e = "TEST_MODE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f17682f = "PACKAGE";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f17683g = "COMMAND";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.amazon.a.a.k.a
    private com.amazon.a.a.k.b f17684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f17685i = new b();

    public <T> void a(String str, a aVar) {
        this.f17685i.a(str, aVar);
    }

    public boolean b(String str) {
        return this.f17685i.a(str);
    }

    public void c(String str) {
        this.f17685i.c(str);
    }

    @Override // com.amazon.a.a.k.d
    public void e() {
        this.f17684h.b(this.f17685i);
    }

    public String toString() {
        return this.f17685i.toString();
    }

    public <T> void a(String str, T t10) {
        this.f17685i.a(str, t10);
    }

    public <T> T a(String str) {
        return (T) this.f17685i.b(str);
    }
}
