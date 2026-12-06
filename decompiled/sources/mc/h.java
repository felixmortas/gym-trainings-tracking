package mc;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class h implements com.google.common.util.concurrent.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.util.concurrent.p f32284a;

    public class a implements com.google.common.util.concurrent.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f32285a;

        public a(h hVar, b bVar) {
            this.f32285a = bVar;
        }

        @Override // com.google.common.util.concurrent.i
        public void onFailure(Throwable th) {
            this.f32285a.a(new Exception(th), null);
        }

        @Override // com.google.common.util.concurrent.i
        public void onSuccess(Object obj) {
            this.f32285a.a(null, obj);
        }
    }

    public h(com.google.common.util.concurrent.p pVar) {
        this.f32284a = pVar;
    }

    public h a(com.google.common.util.concurrent.d dVar, Executor executor) {
        return new h(com.google.common.util.concurrent.j.d(this, dVar, executor));
    }

    @Override // com.google.common.util.concurrent.p
    public void b(Runnable runnable, Executor executor) {
        this.f32284a.b(runnable, executor);
    }

    public h c(b bVar, Executor executor) {
        com.google.common.util.concurrent.j.a(this, new a(this, bVar), executor);
        return this;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f32284a.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f32284a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f32284a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f32284a.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return this.f32284a.get(j10, timeUnit);
    }
}
