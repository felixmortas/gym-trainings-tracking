package p279ua;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
import p201oa.c;
import p266ta.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Ba.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f36234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f36235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f36236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Logger f36237d = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f36238e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f36239f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Iterator f36240g;

    public a(c cVar, b bVar, c cVar2) {
        this.f36234a = cVar;
        this.f36235b = bVar;
        this.f36236c = cVar2;
    }

    @Override // Ba.a
    public CompletableFuture O(Collection collection) {
        CompletableFuture completableFutureCompletedFuture;
        this.f36237d.finer("Intercepting batch.");
        try {
            try {
                this.f36235b.b(collection);
                if (this.f36234a.i(this.f36235b)) {
                    completableFutureCompletedFuture = CompletableFuture.completedFuture(Da.b.b());
                } else {
                    this.f36237d.fine("Could not store batch in disk.");
                    completableFutureCompletedFuture = CompletableFuture.completedFuture(Da.b.a(new Exception("Could not store batch in disk for an unknown reason.")));
                }
            } catch (IOException e10) {
                this.f36237d.log(Level.WARNING, "An unexpected error happened while attempting to write the data in disk.", (Throwable) e10);
                completableFutureCompletedFuture = CompletableFuture.completedFuture(Da.b.a(e10));
            }
            return completableFutureCompletedFuture;
        } finally {
            this.f36235b.reset();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f36238e.compareAndSet(false, true)) {
            this.f36234a.close();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f36239f) {
            try {
                if (this.f36240g == null) {
                    this.f36240g = new d(this.f36234a, this.f36236c);
                }
                it = this.f36240g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return it;
    }
}
