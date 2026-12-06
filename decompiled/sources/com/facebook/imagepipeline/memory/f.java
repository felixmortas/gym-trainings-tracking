package com.facebook.imagepipeline.memory;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p182n4.w;
import p182n4.y;
import p324y3.k;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f19648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p337z3.a f19649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19650c;

    public static final class a extends RuntimeException {
        public a() {
            super("OutputStream no longer valid");
        }
    }

    public /* synthetic */ f(e eVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i11 & 2) != 0 ? eVar.A() : i10);
    }

    private final void b() {
        if (!p337z3.a.b0(this.f19649b)) {
            throw new a();
        }
    }

    @Override // p324y3.k, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        p337z3.a.o(this.f19649b);
        this.f19649b = null;
        this.f19650c = -1;
        super.close();
    }

    public final void d(int i10) throws Throwable {
        b();
        p337z3.a aVar = this.f19649b;
        if (aVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        q.d(aVar);
        if (i10 <= ((w) aVar.v()).a()) {
            return;
        }
        Object obj = this.f19648a.get(i10);
        q.f(obj, "get(...)");
        w wVar = (w) obj;
        p337z3.a aVar2 = this.f19649b;
        if (aVar2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        q.d(aVar2);
        ((w) aVar2.v()).V(0, wVar, 0, this.f19650c);
        p337z3.a aVar3 = this.f19649b;
        q.d(aVar3);
        aVar3.close();
        this.f19649b = p337z3.a.j0(wVar, this.f19648a);
    }

    @Override // p324y3.k
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public y a() {
        b();
        p337z3.a aVar = this.f19649b;
        if (aVar != null) {
            return new y(aVar, this.f19650c);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p324y3.k
    public int size() {
        return this.f19650c;
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        write(new byte[]{(byte) i10});
    }

    public f(e pool, int i10) {
        q.g(pool, "pool");
        if (i10 > 0) {
            this.f19648a = pool;
            this.f19650c = 0;
            this.f19649b = p337z3.a.j0(pool.get(i10), pool);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) throws Throwable {
        q.g(buffer, "buffer");
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= buffer.length) {
            b();
            d(this.f19650c + i11);
            p337z3.a aVar = this.f19649b;
            if (aVar != null) {
                ((w) aVar.v()).v(this.f19650c, buffer, i10, i11);
                this.f19650c += i11;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new ArrayIndexOutOfBoundsException("length=" + buffer.length + "; regionStart=" + i10 + "; regionLength=" + i11);
    }
}
