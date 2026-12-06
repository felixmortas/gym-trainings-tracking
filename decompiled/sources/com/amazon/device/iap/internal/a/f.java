package com.amazon.device.iap.internal.a;

/* JADX INFO: loaded from: classes.dex */
public class f extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f18238a = 3715222306172636179L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18241d;

    public f(String str, String str2, String str3) {
        this.f18239b = str;
        this.f18240c = str2;
        this.f18241d = str3;
    }

    public String a() {
        return this.f18239b;
    }

    public String b() {
        return this.f18240c;
    }

    public String c() {
        return this.f18241d;
    }

    public f(String str, String str2, String str3, Throwable th) {
        super(th);
        this.f18239b = str;
        this.f18240c = str2;
        this.f18241d = str3;
    }
}
