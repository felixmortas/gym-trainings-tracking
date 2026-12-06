package p164m;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f31945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f31946d = new Executor() { // from class: m.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f31947e = new Executor() { // from class: m.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f31948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f31949b;

    private c() {
        d dVar = new d();
        this.f31949b = dVar;
        this.f31948a = dVar;
    }

    public static Executor f() {
        return f31947e;
    }

    public static c g() {
        if (f31945c != null) {
            return f31945c;
        }
        synchronized (c.class) {
            try {
                if (f31945c == null) {
                    f31945c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f31945c;
    }

    @Override // p164m.e
    public void a(Runnable runnable) {
        this.f31948a.a(runnable);
    }

    @Override // p164m.e
    public boolean b() {
        return this.f31948a.b();
    }

    @Override // p164m.e
    public void c(Runnable runnable) {
        this.f31948a.c(runnable);
    }
}
