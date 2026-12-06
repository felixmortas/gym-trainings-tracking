package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1690q0 extends N0 implements G0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Object f21775d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final F0 f21776e = new F0(AbstractC1660k0.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final boolean f21777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AbstractC1665l0 f21778g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f21779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile C1650i0 f21780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile C1685p0 f21781c;

    static {
        boolean z10;
        Throwable th;
        Throwable th2;
        AbstractC1665l0 c1675n0;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f21777f = z10;
        String property = System.getProperty("java.runtime.name", "");
        AbstractC1714v0 abstractC1714v0 = null;
        if (property == null || property.contains("Android")) {
            try {
                c1675n0 = new C1680o0(abstractC1714v0);
            } catch (Error | Exception e10) {
                try {
                    c1675n0 = new C1670m0(abstractC1714v0);
                    th = null;
                    th2 = e10;
                } catch (Error | Exception e11) {
                    th = e11;
                    th2 = e10;
                    c1675n0 = new C1675n0(abstractC1714v0);
                }
            }
        } else {
            try {
                c1675n0 = new C1670m0(abstractC1714v0);
            } catch (NoClassDefFoundError unused2) {
                c1675n0 = new C1675n0(abstractC1714v0);
            }
        }
        th = null;
        th2 = null;
        f21778g = c1675n0;
        if (th != null) {
            F0 f10 = f21776e;
            Logger loggerA = f10.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            f10.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    AbstractC1690q0() {
    }

    private final void c(C1685p0 c1685p0) {
        c1685p0.f21770a = null;
        while (true) {
            C1685p0 c1685p1 = this.f21781c;
            if (c1685p1 != C1685p0.f21769c) {
                C1685p0 c1685p2 = null;
                while (c1685p1 != null) {
                    C1685p0 c1685p3 = c1685p1.f21771b;
                    if (c1685p1.f21770a != null) {
                        c1685p2 = c1685p1;
                    } else if (c1685p2 != null) {
                        c1685p2.f21771b = c1685p3;
                        if (c1685p2.f21770a == null) {
                        }
                    } else if (!f21778g.g(this, c1685p1, c1685p3)) {
                    }
                    c1685p1 = c1685p3;
                }
                return;
            }
            return;
        }
    }

    static boolean k(AbstractC1690q0 abstractC1690q0, Object obj, Object obj2) {
        return f21778g.f(abstractC1690q0, obj, obj2);
    }

    final C1650i0 d(C1650i0 c1650i0) {
        return f21778g.a(this, c1650i0);
    }

    final Object e() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f21779a;
        if ((obj2 != null) && AbstractC1660k0.q(obj2)) {
            return AbstractC1660k0.m(obj2);
        }
        C1685p0 c1685p0 = this.f21781c;
        if (c1685p0 != C1685p0.f21769c) {
            C1685p0 c1685p1 = new C1685p0();
            do {
                AbstractC1665l0 abstractC1665l0 = f21778g;
                abstractC1665l0.c(c1685p1, c1685p0);
                if (abstractC1665l0.g(this, c1685p0, c1685p1)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            c(c1685p1);
                            throw new InterruptedException();
                        }
                        obj = this.f21779a;
                    } while (!((obj != null) & AbstractC1660k0.q(obj)));
                    return AbstractC1660k0.m(obj);
                }
                c1685p0 = this.f21781c;
            } while (c1685p0 != C1685p0.f21769c);
        }
        Object obj3 = this.f21779a;
        Objects.requireNonNull(obj3);
        return AbstractC1660k0.m(obj3);
    }

    final Object f(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f21779a;
        boolean z10 = true;
        if ((obj != null) && AbstractC1660k0.q(obj)) {
            return AbstractC1660k0.m(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1685p0 c1685p0 = this.f21781c;
            if (c1685p0 != C1685p0.f21769c) {
                C1685p0 c1685p1 = new C1685p0();
                while (true) {
                    AbstractC1665l0 abstractC1665l0 = f21778g;
                    abstractC1665l0.c(c1685p1, c1685p0);
                    if (abstractC1665l0.g(this, c1685p0, c1685p1)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(c1685p1);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f21779a;
                            if ((obj2 != null) && AbstractC1660k0.q(obj2)) {
                                return AbstractC1660k0.m(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(c1685p1);
                        break;
                    }
                    c1685p0 = this.f21781c;
                    if (c1685p0 == C1685p0.f21769c) {
                    }
                }
            }
            Object obj3 = this.f21779a;
            Objects.requireNonNull(obj3);
            return AbstractC1660k0.m(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f21779a;
            if ((obj4 != null) && AbstractC1660k0.q(obj4)) {
                return AbstractC1660k0.m(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            if (jConvert != 0 && nanos2 <= 1000) {
                z10 = false;
            }
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z10) {
                    strConcat3 = strConcat3.concat(com.amazon.a.a.o.b.f.f17904a);
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z10) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(strConcat + " for " + string);
    }

    final void h() {
        for (C1685p0 c1685p0B = f21778g.b(this, C1685p0.f21769c); c1685p0B != null; c1685p0B = c1685p0B.f21771b) {
            Thread thread = c1685p0B.f21770a;
            if (thread != null) {
                c1685p0B.f21770a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    final boolean j(C1650i0 c1650i0, C1650i0 c1650i1) {
        return f21778g.e(this, c1650i0, c1650i1);
    }
}
