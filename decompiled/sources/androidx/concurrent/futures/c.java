package androidx.concurrent.futures;

import com.google.common.util.concurrent.p;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d f12045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.d f12046c = androidx.concurrent.futures.d.x();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f12047d;

        a() {
        }

        private void c() {
            this.f12044a = null;
            this.f12045b = null;
            this.f12046c = null;
        }

        void a() {
            this.f12044a = null;
            this.f12045b = null;
            this.f12046c.s(null);
        }

        public boolean b(Object obj) {
            this.f12047d = true;
            d dVar = this.f12045b;
            boolean z10 = dVar != null && dVar.a(obj);
            if (z10) {
                c();
            }
            return z10;
        }

        protected void finalize() {
            androidx.concurrent.futures.d dVar;
            d dVar2 = this.f12045b;
            if (dVar2 != null && !dVar2.isDone()) {
                dVar2.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f12044a));
            }
            if (this.f12047d || (dVar = this.f12046c) == null) {
                return;
            }
            dVar.s(null);
        }
    }

    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$c, reason: collision with other inner class name */
    public interface InterfaceC0228c {
        Object a(a aVar);
    }

    private static final class d implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference f12048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a f12049b = new a();

        class a extends androidx.concurrent.futures.a {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String p() {
                a aVar = (a) d.this.f12048a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f12044a + "]";
            }
        }

        d(a aVar) {
            this.f12048a = new WeakReference(aVar);
        }

        boolean a(Object obj) {
            return this.f12049b.s(obj);
        }

        @Override // com.google.common.util.concurrent.p
        public void b(Runnable runnable, Executor executor) {
            this.f12049b.b(runnable, executor);
        }

        boolean c(Throwable th) {
            return this.f12049b.t(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a aVar = (a) this.f12048a.get();
            boolean zCancel = this.f12049b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.a();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f12049b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f12049b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f12049b.isDone();
        }

        public String toString() {
            return this.f12049b.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            return this.f12049b.get(j10, timeUnit);
        }
    }

    public static p a(InterfaceC0228c interfaceC0228c) {
        a aVar = new a();
        d dVar = new d(aVar);
        aVar.f12045b = dVar;
        aVar.f12044a = interfaceC0228c.getClass();
        try {
            Object objA = interfaceC0228c.a(aVar);
            if (objA != null) {
                aVar.f12044a = objA;
                return dVar;
            }
        } catch (Exception e10) {
            dVar.c(e10);
        }
        return dVar;
    }
}
