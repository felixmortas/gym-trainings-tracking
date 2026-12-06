package com.amazon.device.iap.internal.a;

/* JADX INFO: loaded from: classes.dex */
public class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f18228a = 7955687159702952249L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18230c;

    public e(String str, String str2) {
        this.f18229b = str;
        this.f18230c = str2;
    }

    public String a() {
        return this.f18229b;
    }

    public String b() {
        return this.f18230c;
    }

    public e(String str, String str2, Throwable th) {
        super(th);
        this.f18229b = str;
        this.f18230c = str2;
    }
}
