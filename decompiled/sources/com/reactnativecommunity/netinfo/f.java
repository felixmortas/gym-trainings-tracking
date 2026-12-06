package com.reactnativecommunity.netinfo;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: classes2.dex */
public class f implements a.InterfaceC0482a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f26284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f26285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26286c = 0;

    public f(ReactApplicationContext reactApplicationContext) {
        this.f26284a = new k(reactApplicationContext);
        this.f26285b = new a(reactApplicationContext, this);
    }

    @Override // com.reactnativecommunity.netinfo.a.InterfaceC0482a
    public void a(boolean z10) {
        this.f26284a.i(z10);
    }

    public void b(String str) {
        this.f26286c++;
        this.f26284a.f26279e = true;
    }

    public void c(String str, Promise promise) {
        this.f26284a.d(str, promise);
    }

    public void d() {
        this.f26284a.g();
        this.f26285b.g();
    }

    public void e() {
        this.f26285b.k();
        this.f26284a.j();
        this.f26284a.f26279e = false;
    }

    public void f() {
        e();
    }

    public void g(double d10) {
        int i10 = (int) (((double) this.f26286c) - d10);
        this.f26286c = i10;
        if (i10 == 0) {
            this.f26284a.f26279e = false;
        }
    }
}
