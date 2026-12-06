package Tb;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Tb.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0929g0 extends AbstractC0925e0 {
    protected abstract Thread E1();

    protected void F1(long j10, AbstractC0927f0.c cVar) {
        O.f7701i.P1(j10, cVar);
    }

    protected final void G1() {
        Thread threadE1 = E1();
        if (Thread.currentThread() != threadE1) {
            AbstractC0920c.a();
            LockSupport.unpark(threadE1);
        }
    }
}
