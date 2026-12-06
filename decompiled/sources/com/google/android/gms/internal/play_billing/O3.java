package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class O3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f21482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    S3 f21483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private U3 f21484c = U3.j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21485d;

    O3() {
    }

    final void a() {
        this.f21482a = null;
        this.f21483b = null;
        this.f21484c.d(null);
    }

    public final boolean b(Object obj) {
        this.f21485d = true;
        S3 s10 = this.f21483b;
        boolean z10 = s10 != null && s10.a(obj);
        if (z10) {
            this.f21482a = null;
            this.f21483b = null;
            this.f21484c = null;
        }
        return z10;
    }

    protected final void finalize() {
        U3 u10;
        S3 s10 = this.f21483b;
        if (s10 != null && !s10.isDone()) {
            s10.c(new P3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f21482a))));
        }
        if (this.f21485d || (u10 = this.f21484c) == null) {
            return;
        }
        u10.d(null);
    }
}
