package J;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.c f3656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f3657b;

    /* JADX INFO: renamed from: J.a$a, reason: collision with other inner class name */
    class RunnableC0082a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.c f3658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f3659b;

        RunnableC0082a(k.c cVar, Typeface typeface) {
            this.f3658a = cVar;
            this.f3659b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3658a.b(this.f3659b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.c f3661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3662b;

        b(k.c cVar, int i10) {
            this.f3661a = cVar;
            this.f3662b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3661a.a(this.f3662b);
        }
    }

    a(k.c cVar, Executor executor) {
        this.f3656a = cVar;
        this.f3657b = executor;
    }

    private void a(int i10) {
        this.f3657b.execute(new b(this.f3656a, i10));
    }

    private void c(Typeface typeface) {
        this.f3657b.execute(new RunnableC0082a(this.f3656a, typeface));
    }

    void b(i.e eVar) {
        if (eVar.a()) {
            c(eVar.f3690a);
        } else {
            a(eVar.f3691b);
        }
    }
}
