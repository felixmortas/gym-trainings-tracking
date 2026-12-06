package com.squareup.wire;

import Cc.C0714e;
import Cc.C0717h;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final z f26535h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(z delegate) {
        super(new C0714e());
        kotlin.jvm.internal.q.g(delegate, "delegate");
        this.f26535h = delegate;
    }

    @Override // com.squareup.wire.y
    public long a() {
        return this.f26535h.f();
    }

    @Override // com.squareup.wire.y
    public C0717h b(long j10) {
        return this.f26535h.i((int) j10);
    }

    @Override // com.squareup.wire.y
    public int c() {
        return this.f26535h.j();
    }

    @Override // com.squareup.wire.y
    public C0717h d() {
        return this.f26535h.c();
    }

    @Override // com.squareup.wire.y
    public int e() {
        return this.f26535h.d();
    }

    @Override // com.squareup.wire.y
    public long f() {
        return this.f26535h.a();
    }

    @Override // com.squareup.wire.y
    public String g() {
        return this.f26535h.e();
    }

    @Override // com.squareup.wire.y
    public void h(int i10) {
        this.f26535h.b(i10);
    }

    @Override // com.squareup.wire.y
    public int i() {
        return this.f26535h.h();
    }

    @Override // com.squareup.wire.y
    public long j() {
        return this.f26535h.k();
    }

    @Override // com.squareup.wire.y
    public void k() {
        this.f26535h.l();
    }
}
