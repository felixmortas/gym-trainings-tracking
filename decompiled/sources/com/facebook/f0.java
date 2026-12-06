package com.facebook;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends FilterOutputStream implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f19556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f19557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f19559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f19560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f19561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h0 f19562g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(OutputStream out, V requests, Map progressMap, long j10) {
        super(out);
        kotlin.jvm.internal.q.g(out, "out");
        kotlin.jvm.internal.q.g(requests, "requests");
        kotlin.jvm.internal.q.g(progressMap, "progressMap");
        this.f19556a = requests;
        this.f19557b = progressMap;
        this.f19558c = j10;
        this.f19559d = M.C();
    }

    private final void b(long j10) {
        h0 h0Var = this.f19562g;
        if (h0Var != null) {
            h0Var.a(j10);
        }
        long j11 = this.f19560e + j10;
        this.f19560e = j11;
        if (j11 >= this.f19561f + this.f19559d || j11 >= this.f19558c) {
            d();
        }
    }

    private final void d() {
        if (this.f19560e > this.f19561f) {
            for (V.a aVar : this.f19556a.q()) {
            }
            this.f19561f = this.f19560e;
        }
    }

    @Override // com.facebook.g0
    public void a(Q q10) {
        this.f19562g = q10 != null ? (h0) this.f19557b.get(q10) : null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator it = this.f19557b.values().iterator();
        while (it.hasNext()) {
            ((h0) it.next()).c();
        }
        d();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer) throws IOException {
        kotlin.jvm.internal.q.g(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer);
        b(buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) throws IOException {
        kotlin.jvm.internal.q.g(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer, i10, i11);
        b(i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        ((FilterOutputStream) this).out.write(i10);
        b(1L);
    }
}
