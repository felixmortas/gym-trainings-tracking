package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1660k0 extends AbstractC1690q0 {
    protected AbstractC1660k0() {
    }

    static Object m(Object obj) throws ExecutionException {
        if (obj instanceof C1635f0) {
            Throwable th = ((C1635f0) obj).f21698b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (!(obj instanceof C1645h0)) {
            if (obj == AbstractC1690q0.f21775d) {
                return null;
            }
            return obj;
        }
        Throwable th2 = ((C1645h0) obj).f21706a;
        if (th2 != null) {
            throw new ExecutionException(th2);
        }
        AbstractC1690q0.f21776e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(C1645h0.f21705c.f21706a);
    }

    static boolean q(Object obj) {
        return !(obj instanceof RunnableC1640g0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object t(G0 g10) {
        Throwable thA;
        if (g10 instanceof InterfaceC1655j0) {
            Object c1635f0 = ((AbstractC1660k0) g10).f21779a;
            if (c1635f0 instanceof C1635f0) {
                C1635f0 c1635f1 = (C1635f0) c1635f0;
                if (c1635f1.f21697a) {
                    Throwable th = c1635f1.f21698b;
                    c1635f0 = th != null ? new C1635f0(false, th) : C1635f0.f21696d;
                }
            }
            Objects.requireNonNull(c1635f0);
            return c1635f0;
        }
        if ((g10 instanceof N0) && (thA = ((N0) g10).a()) != null) {
            return new C1645h0(thA);
        }
        boolean zIsCancelled = g10.isCancelled();
        if ((!AbstractC1690q0.f21777f) && zIsCancelled) {
            C1635f0 c1635f2 = C1635f0.f21696d;
            Objects.requireNonNull(c1635f2);
            return c1635f2;
        }
        try {
            Object objU = u(g10);
            if (!zIsCancelled) {
                return objU == null ? AbstractC1690q0.f21775d : objU;
            }
            return new C1635f0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(g10)));
        } catch (Error | Exception e10) {
            return new C1645h0(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new C1645h0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(g10)), e11)) : new C1635f0(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new C1635f0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(g10)), e12)) : new C1645h0(e12.getCause());
        }
    }

    private static Object u(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private final void v(StringBuilder sb2) {
        try {
            Object objU = u(this);
            sb2.append("SUCCESS, result=[");
            if (objU == null) {
                sb2.append("null");
            } else if (objU == this) {
                sb2.append("this future");
            } else {
                sb2.append(objU.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objU)));
            }
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(AbstractC1660k0 abstractC1660k0, boolean z10) {
        C1650i0 c1650i0 = null;
        while (true) {
            abstractC1660k0.h();
            abstractC1660k0.p();
            C1650i0 c1650i1 = c1650i0;
            C1650i0 c1650i0D = abstractC1660k0.d(C1650i0.f21713d);
            C1650i0 c1650i2 = c1650i1;
            while (c1650i0D != null) {
                C1650i0 c1650i3 = c1650i0D.f21716c;
                c1650i0D.f21716c = c1650i2;
                c1650i2 = c1650i0D;
                c1650i0D = c1650i3;
            }
            while (c1650i2 != null) {
                Runnable runnable = c1650i2.f21714a;
                C1650i0 c1650i4 = c1650i2.f21716c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof RunnableC1640g0) {
                    RunnableC1640g0 runnableC1640g0 = (RunnableC1640g0) runnable2;
                    abstractC1660k0 = runnableC1640g0.f21699a;
                    if (abstractC1660k0.f21779a == runnableC1640g0 && AbstractC1690q0.k(abstractC1660k0, runnableC1640g0, t(runnableC1640g0.f21700b))) {
                        c1650i0 = c1650i4;
                    }
                } else {
                    Executor executor = c1650i2.f21715b;
                    Objects.requireNonNull(executor);
                    x(runnable2, executor);
                }
                c1650i2 = c1650i4;
            }
            return;
        }
    }

    private static void x(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            AbstractC1690q0.f21776e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.N0
    protected final Throwable a() {
        if (!(this instanceof InterfaceC1655j0)) {
            return null;
        }
        Object obj = this.f21779a;
        if (obj instanceof C1645h0) {
            return ((C1645h0) obj).f21706a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C1635f0 c1635f0;
        Object obj = this.f21779a;
        if (!(obj instanceof RunnableC1640g0) && !(obj == null)) {
            return false;
        }
        if (AbstractC1690q0.f21777f) {
            c1635f0 = new C1635f0(z10, new CancellationException("Future.cancel() was called."));
        } else {
            c1635f0 = z10 ? C1635f0.f21695c : C1635f0.f21696d;
            Objects.requireNonNull(c1635f0);
        }
        AbstractC1660k0 abstractC1660k0 = this;
        boolean z11 = false;
        while (true) {
            if (AbstractC1690q0.k(abstractC1660k0, obj, c1635f0)) {
                w(abstractC1660k0, z10);
                if (obj instanceof RunnableC1640g0) {
                    G0 g10 = ((RunnableC1640g0) obj).f21700b;
                    if (g10 instanceof InterfaceC1655j0) {
                        abstractC1660k0 = (AbstractC1660k0) g10;
                        obj = abstractC1660k0.f21779a;
                        if (!(obj == null) && !(obj instanceof RunnableC1640g0)) {
                            return true;
                        }
                        z11 = true;
                    } else {
                        g10.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC1660k0.f21779a;
            if (q(obj)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return e();
    }

    @Override // com.google.android.gms.internal.play_billing.G0
    public final void i(Runnable runnable, Executor executor) {
        C1650i0 c1650i0;
        A.c(executor, "Executor was null.");
        if (!isDone() && (c1650i0 = this.f21780b) != C1650i0.f21713d) {
            C1650i0 c1650i1 = new C1650i0(runnable, executor);
            do {
                c1650i1.f21716c = c1650i0;
                if (j(c1650i0, c1650i1)) {
                    return;
                } else {
                    c1650i0 = this.f21780b;
                }
            } while (c1650i0 != C1650i0.f21713d);
        }
        x(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f21779a instanceof C1635f0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f21779a;
        return (obj != null) & q(obj);
    }

    protected abstract String n();

    protected abstract void p();

    protected final boolean r(Throwable th) {
        if (!AbstractC1690q0.k(this, null, new C1645h0(th))) {
            return false;
        }
        w(this, false);
        return true;
    }

    protected final boolean s(G0 g10) {
        C1645h0 c1645h0;
        Object obj = this.f21779a;
        if (obj == null) {
            if (g10.isDone()) {
                if (!AbstractC1690q0.k(this, null, t(g10))) {
                    return false;
                }
                w(this, false);
                return true;
            }
            RunnableC1640g0 runnableC1640g0 = new RunnableC1640g0(this, g10);
            if (AbstractC1690q0.k(this, null, runnableC1640g0)) {
                try {
                    g10.i(runnableC1640g0, EnumC1718w0.INSTANCE);
                } catch (Throwable th) {
                    try {
                        c1645h0 = new C1645h0(th);
                    } catch (Error | Exception unused) {
                        c1645h0 = C1645h0.f21704b;
                    }
                    AbstractC1690q0.k(this, runnableC1640g0, c1645h0);
                }
                return true;
            }
            obj = this.f21779a;
        }
        if (obj instanceof C1635f0) {
            g10.cancel(((C1635f0) obj).f21697a);
        }
        return false;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.f21779a instanceof C1635f0) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            v(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f21779a;
            if (obj instanceof RunnableC1640g0) {
                sb2.append(", setFuture=[");
                G0 g10 = ((RunnableC1640g0) obj).f21700b;
                try {
                    if (g10 == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(g10);
                    }
                } catch (Throwable th) {
                    I0.a(th);
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strConcat = n();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    I0.a(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb2.append(", info=[");
                    sb2.append(strConcat);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                v(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return f(j10, timeUnit);
    }
}
