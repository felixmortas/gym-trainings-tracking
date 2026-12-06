package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A0 extends Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B0 f21098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected B0 f21099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f21100c = false;

    protected A0(B0 b10) {
        this.f21098a = b10;
        this.f21099b = (B0) b10.i(4, null, null);
    }

    private static final void h(B0 b10, B0 b11) {
        C1558g1.a().b(b10.getClass()).f(b10, b11);
    }

    @Override // com.google.android.gms.internal.auth.Z0
    public final /* synthetic */ Y0 a() {
        return this.f21098a;
    }

    @Override // com.google.android.gms.internal.auth.Z
    protected final /* synthetic */ Z b(AbstractC1539a0 abstractC1539a0) {
        e((B0) abstractC1539a0);
        return this;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final A0 clone() {
        A0 a10 = (A0) this.f21098a.i(5, null, null);
        a10.e(d());
        return a10;
    }

    public final A0 e(B0 b10) {
        if (this.f21100c) {
            g();
            this.f21100c = false;
        }
        h(this.f21099b, b10);
        return this;
    }

    @Override // com.google.android.gms.internal.auth.X0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public B0 d() {
        if (this.f21100c) {
            return this.f21099b;
        }
        B0 b10 = this.f21099b;
        C1558g1.a().b(b10.getClass()).c(b10);
        this.f21100c = true;
        return this.f21099b;
    }

    protected void g() {
        B0 b10 = (B0) this.f21099b.i(4, null, null);
        h(b10, this.f21099b);
        this.f21099b = b10;
    }
}
