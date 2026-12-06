package T1;

import Tb.InterfaceC0956u0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class j implements com.google.common.util.concurrent.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0956u0 f7587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f7588b;

    static final class a extends kotlin.jvm.internal.r implements Function1 {
        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return H.f36859a;
        }

        public final void invoke(Throwable th) {
            if (th == null) {
                if (!j.this.f7588b.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            } else {
                if (th instanceof CancellationException) {
                    j.this.f7588b.cancel(true);
                    return;
                }
                androidx.work.impl.utils.futures.c cVar = j.this.f7588b;
                Throwable cause = th.getCause();
                if (cause != null) {
                    th = cause;
                }
                cVar.r(th);
            }
        }
    }

    public j(InterfaceC0956u0 job, androidx.work.impl.utils.futures.c underlying) {
        kotlin.jvm.internal.q.g(job, "job");
        kotlin.jvm.internal.q.g(underlying, "underlying");
        this.f7587a = job;
        this.f7588b = underlying;
        job.M(new a());
    }

    @Override // com.google.common.util.concurrent.p
    public void b(Runnable runnable, Executor executor) {
        this.f7588b.b(runnable, executor);
    }

    public final void c(Object obj) {
        this.f7588b.q(obj);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f7588b.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f7588b.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f7588b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f7588b.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return this.f7588b.get(j10, timeUnit);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ j(InterfaceC0956u0 interfaceC0956u0, androidx.work.impl.utils.futures.c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            cVar = androidx.work.impl.utils.futures.c.u();
            kotlin.jvm.internal.q.f(cVar, "create()");
        }
        this(interfaceC0956u0, cVar);
    }
}
