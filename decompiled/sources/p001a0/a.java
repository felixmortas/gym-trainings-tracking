package p001a0;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p242s.k;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadLocal f10137g = new ThreadLocal();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f10141d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f10138a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList f10139b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0208a f10140c = new C0208a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f10142e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10143f = false;

    /* JADX INFO: renamed from: a0.a$a, reason: collision with other inner class name */
    class C0208a {
        C0208a() {
        }

        void a() {
            a.this.f10142e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.c(aVar.f10142e);
            if (a.this.f10139b.size() > 0) {
                a.this.e().a();
            }
        }
    }

    interface b {
        boolean a(long j10);
    }

    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C0208a f10145a;

        c(C0208a c0208a) {
            this.f10145a = c0208a;
        }

        abstract void a();
    }

    private static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Choreographer f10146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Choreographer.FrameCallback f10147c;

        /* JADX INFO: renamed from: a0.a$d$a, reason: collision with other inner class name */
        class ChoreographerFrameCallbackC0209a implements Choreographer.FrameCallback {
            ChoreographerFrameCallbackC0209a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j10) {
                d.this.f10145a.a();
            }
        }

        d(C0208a c0208a) {
            super(c0208a);
            this.f10146b = Choreographer.getInstance();
            this.f10147c = new ChoreographerFrameCallbackC0209a();
        }

        @Override // a0.a.c
        void a() {
            this.f10146b.postFrameCallback(this.f10147c);
        }
    }

    a() {
    }

    private void b() {
        if (this.f10143f) {
            for (int size = this.f10139b.size() - 1; size >= 0; size--) {
                if (this.f10139b.get(size) == null) {
                    this.f10139b.remove(size);
                }
            }
            this.f10143f = false;
        }
    }

    public static a d() {
        ThreadLocal threadLocal = f10137g;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return (a) threadLocal.get();
    }

    private boolean f(b bVar, long j10) {
        Long l10 = (Long) this.f10138a.get(bVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f10138a.remove(bVar);
        return true;
    }

    public void a(b bVar, long j10) {
        if (this.f10139b.size() == 0) {
            e().a();
        }
        if (!this.f10139b.contains(bVar)) {
            this.f10139b.add(bVar);
        }
        if (j10 > 0) {
            this.f10138a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    void c(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f10139b.size(); i10++) {
            b bVar = (b) this.f10139b.get(i10);
            if (bVar != null && f(bVar, jUptimeMillis)) {
                bVar.a(j10);
            }
        }
        b();
    }

    c e() {
        if (this.f10141d == null) {
            this.f10141d = new d(this.f10140c);
        }
        return this.f10141d;
    }

    public void g(b bVar) {
        this.f10138a.remove(bVar);
        int iIndexOf = this.f10139b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f10139b.set(iIndexOf, null);
            this.f10143f = true;
        }
    }
}
