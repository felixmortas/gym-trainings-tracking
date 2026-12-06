package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* JADX INFO: renamed from: com.facebook.soloader.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1499a extends E implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C1504f f20531b;

    public C1499a(Context context, int i10) {
        this.f20530a = i10;
        this.f20531b = new C1504f(f(context), i10);
    }

    private static File f(Context context) {
        return new File(context.getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.w
    public E b(Context context) {
        this.f20531b = new C1504f(f(context), this.f20530a | 1);
        return this;
    }

    @Override // com.facebook.soloader.E
    public String c() {
        return "ApplicationSoSource";
    }

    @Override // com.facebook.soloader.E
    public int d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return this.f20531b.d(str, i10, threadPolicy);
    }

    @Override // com.facebook.soloader.E
    protected void e(int i10) {
        this.f20531b.e(i10);
    }

    @Override // com.facebook.soloader.E
    public String toString() {
        return c() + "[" + this.f20531b.toString() + "]";
    }
}
