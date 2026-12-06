package com.facebook;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f19574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q f19575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f19577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f19578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f19579f;

    public h0(Handler handler, Q request) {
        kotlin.jvm.internal.q.g(request, "request");
        this.f19574a = handler;
        this.f19575b = request;
        this.f19576c = M.C();
    }

    public final void a(long j10) {
        long j11 = this.f19577d + j10;
        this.f19577d = j11;
        if (j11 >= this.f19578e + this.f19576c || j11 >= this.f19579f) {
            c();
        }
    }

    public final void b(long j10) {
        this.f19579f += j10;
    }

    public final void c() {
        if (this.f19577d > this.f19578e) {
            this.f19575b.o();
        }
    }
}
