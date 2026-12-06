package Cc;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Cc.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0724o extends Y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Y f1483f;

    public C0724o(Y delegate) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        this.f1483f = delegate;
    }

    @Override // Cc.Y
    public Y a() {
        return this.f1483f.a();
    }

    @Override // Cc.Y
    public Y b() {
        return this.f1483f.b();
    }

    @Override // Cc.Y
    public long c() {
        return this.f1483f.c();
    }

    @Override // Cc.Y
    public Y d(long j10) {
        return this.f1483f.d(j10);
    }

    @Override // Cc.Y
    public boolean e() {
        return this.f1483f.e();
    }

    @Override // Cc.Y
    public void f() throws InterruptedIOException {
        this.f1483f.f();
    }

    @Override // Cc.Y
    public Y g(long j10, TimeUnit unit) {
        kotlin.jvm.internal.q.g(unit, "unit");
        return this.f1483f.g(j10, unit);
    }

    @Override // Cc.Y
    public long h() {
        return this.f1483f.h();
    }

    public final Y i() {
        return this.f1483f;
    }

    public final C0724o j(Y delegate) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        this.f1483f = delegate;
        return this;
    }
}
