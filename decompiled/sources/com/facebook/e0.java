package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends OutputStream implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f19550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f19551b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Q f19552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h0 f19553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19554e;

    public e0(Handler handler) {
        this.f19550a = handler;
    }

    @Override // com.facebook.g0
    public void a(Q q10) {
        this.f19552c = q10;
        this.f19553d = q10 != null ? (h0) this.f19551b.get(q10) : null;
    }

    public final void b(long j10) {
        Q q10 = this.f19552c;
        if (q10 == null) {
            return;
        }
        if (this.f19553d == null) {
            h0 h0Var = new h0(this.f19550a, q10);
            this.f19553d = h0Var;
            this.f19551b.put(q10, h0Var);
        }
        h0 h0Var2 = this.f19553d;
        if (h0Var2 != null) {
            h0Var2.b(j10);
        }
        this.f19554e += (int) j10;
    }

    public final int d() {
        return this.f19554e;
    }

    public final Map i() {
        return this.f19551b;
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer) {
        kotlin.jvm.internal.q.g(buffer, "buffer");
        b(buffer.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) {
        kotlin.jvm.internal.q.g(buffer, "buffer");
        b(i11);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        b(1L);
    }
}
