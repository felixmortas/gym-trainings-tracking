package androidx.work;

import T1.i;
import T1.s;
import T1.x;
import androidx.work.impl.C1272d;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f16460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f16461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final x f16462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i f16463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final s f16464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final L.a f16465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final L.a f16466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f16467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f16468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f16469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final int f16470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f16471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f16472m;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0289a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f16473a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f16474b;

        ThreadFactoryC0289a(boolean z10) {
            this.f16474b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f16474b ? "WM.task-" : "androidx.work-") + this.f16473a.incrementAndGet());
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Executor f16476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        x f16477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        i f16478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Executor f16479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        s f16480e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        L.a f16481f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        L.a f16482g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f16483h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f16484i = 4;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16485j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f16486k = ViewDefaults.NUMBER_OF_LINES;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f16487l = 20;

        public a a() {
            return new a(this);
        }
    }

    a(b bVar) {
        Executor executor = bVar.f16476a;
        if (executor == null) {
            this.f16460a = a(false);
        } else {
            this.f16460a = executor;
        }
        Executor executor2 = bVar.f16479d;
        if (executor2 == null) {
            this.f16472m = true;
            this.f16461b = a(true);
        } else {
            this.f16472m = false;
            this.f16461b = executor2;
        }
        x xVar = bVar.f16477b;
        if (xVar == null) {
            this.f16462c = x.c();
        } else {
            this.f16462c = xVar;
        }
        i iVar = bVar.f16478c;
        if (iVar == null) {
            this.f16463d = i.c();
        } else {
            this.f16463d = iVar;
        }
        s sVar = bVar.f16480e;
        if (sVar == null) {
            this.f16464e = new C1272d();
        } else {
            this.f16464e = sVar;
        }
        this.f16468i = bVar.f16484i;
        this.f16469j = bVar.f16485j;
        this.f16470k = bVar.f16486k;
        this.f16471l = bVar.f16487l;
        this.f16465f = bVar.f16481f;
        this.f16466g = bVar.f16482g;
        this.f16467h = bVar.f16483h;
    }

    private Executor a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z10));
    }

    private ThreadFactory b(boolean z10) {
        return new ThreadFactoryC0289a(z10);
    }

    public String c() {
        return this.f16467h;
    }

    public Executor d() {
        return this.f16460a;
    }

    public L.a e() {
        return this.f16465f;
    }

    public i f() {
        return this.f16463d;
    }

    public int g() {
        return this.f16470k;
    }

    public int h() {
        return this.f16471l;
    }

    public int i() {
        return this.f16469j;
    }

    public int j() {
        return this.f16468i;
    }

    public s k() {
        return this.f16464e;
    }

    public L.a l() {
        return this.f16466g;
    }

    public Executor m() {
        return this.f16461b;
    }

    public x n() {
        return this.f16462c;
    }
}
