package Tb;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: Tb.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0948q extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f7765c = AtomicIntegerFieldUpdater.newUpdater(C0948q.class, "_resumed");
    private volatile int _resumed;

    public C0948q(Ab.d dVar, Throwable th, boolean z10) {
        if (th == null) {
            th = new CancellationException("Continuation " + dVar + " was cancelled normally");
        }
        super(th, z10);
        this._resumed = 0;
    }

    public final boolean c() {
        return f7765c.compareAndSet(this, 0, 1);
    }
}
