package p182n4;

import p285v3.k;
import p324y3.h;
import p337z3.a;

/* JADX INFO: loaded from: classes.dex */
public class y implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f32546b;

    public y(a aVar, int i10) {
        k.g(aVar);
        k.b(Boolean.valueOf(i10 >= 0 && i10 <= ((w) aVar.v()).a()));
        this.f32546b = aVar.clone();
        this.f32545a = i10;
    }

    synchronized void a() {
        if (isClosed()) {
            throw new h.a();
        }
    }

    @Override // p324y3.h
    public synchronized int c(int i10, byte[] bArr, int i11, int i12) {
        a();
        k.b(Boolean.valueOf(i10 + i12 <= this.f32545a));
        k.g(this.f32546b);
        return ((w) this.f32546b.v()).c(i10, bArr, i11, i12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        a.o(this.f32546b);
        this.f32546b = null;
    }

    @Override // p324y3.h
    public synchronized boolean isClosed() {
        return !a.b0(this.f32546b);
    }

    @Override // p324y3.h
    public synchronized byte l(int i10) {
        a();
        k.b(Boolean.valueOf(i10 >= 0));
        k.b(Boolean.valueOf(i10 < this.f32545a));
        k.g(this.f32546b);
        return ((w) this.f32546b.v()).l(i10);
    }

    @Override // p324y3.h
    public synchronized int size() {
        a();
        return this.f32545a;
    }
}
