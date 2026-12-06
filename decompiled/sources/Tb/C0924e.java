package Tb;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Tb.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0924e extends AbstractC0916a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Thread f7734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC0925e0 f7735e;

    public C0924e(Ab.g gVar, Thread thread, AbstractC0925e0 abstractC0925e0) {
        super(gVar, true, true);
        this.f7734d = thread;
        this.f7735e = abstractC0925e0;
    }

    public final Object L0() throws Throwable {
        AbstractC0920c.a();
        try {
            AbstractC0925e0 abstractC0925e0 = this.f7735e;
            if (abstractC0925e0 != null) {
                AbstractC0925e0.y1(abstractC0925e0, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC0925e0 abstractC0925e1 = this.f7735e;
                    long jB1 = abstractC0925e1 != null ? abstractC0925e1.B1() : Long.MAX_VALUE;
                    if (isCompleted()) {
                        AbstractC0925e0 abstractC0925e2 = this.f7735e;
                        if (abstractC0925e2 != null) {
                            AbstractC0925e0.t1(abstractC0925e2, false, 1, null);
                        }
                        AbstractC0920c.a();
                        Object objH = D0.h(Q());
                        A a10 = objH instanceof A ? (A) objH : null;
                        if (a10 == null) {
                            return objH;
                        }
                        throw a10.f7657a;
                    }
                    AbstractC0920c.a();
                    LockSupport.parkNanos(this, jB1);
                } catch (Throwable th) {
                    AbstractC0925e0 abstractC0925e3 = this.f7735e;
                    if (abstractC0925e3 != null) {
                        AbstractC0925e0.t1(abstractC0925e3, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            x(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractC0920c.a();
            throw th2;
        }
    }

    @Override // Tb.C0
    protected boolean W() {
        return true;
    }

    @Override // Tb.C0
    protected void t(Object obj) {
        if (kotlin.jvm.internal.q.b(Thread.currentThread(), this.f7734d)) {
            return;
        }
        Thread thread = this.f7734d;
        AbstractC0920c.a();
        LockSupport.unpark(thread);
    }
}
