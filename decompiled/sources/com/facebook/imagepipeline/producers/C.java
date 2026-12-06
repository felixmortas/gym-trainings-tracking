package com.facebook.imagepipeline.producers;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1406n f19676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f19677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19678c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p075f4.b f19680e;

    public C(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        this.f19676a = interfaceC1406n;
        this.f19677b = e0Var;
    }

    public InterfaceC1406n a() {
        return this.f19676a;
    }

    public e0 b() {
        return this.f19677b;
    }

    public long c() {
        return this.f19678c;
    }

    public g0 d() {
        return this.f19677b.v();
    }

    public int e() {
        return this.f19679d;
    }

    public p075f4.b f() {
        return this.f19680e;
    }

    public Uri g() {
        return this.f19677b.V().getSourceUri();
    }

    public void h(long j10) {
        this.f19678c = j10;
    }

    public void i(int i10) {
        this.f19679d = i10;
    }

    public void j(p075f4.b bVar) {
        this.f19680e = bVar;
    }
}
