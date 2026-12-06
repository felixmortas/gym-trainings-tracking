package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1213q f14035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f14036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f14037c;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1213q f14038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractC1203g.a f14039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14040c;

        public a(C1213q registry, AbstractC1203g.a event) {
            kotlin.jvm.internal.q.g(registry, "registry");
            kotlin.jvm.internal.q.g(event, "event");
            this.f14038a = registry;
            this.f14039b = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f14040c) {
                return;
            }
            this.f14038a.i(this.f14039b);
            this.f14040c = true;
        }
    }

    public H(InterfaceC1211o provider) {
        kotlin.jvm.internal.q.g(provider, "provider");
        this.f14035a = new C1213q(provider);
        this.f14036b = new Handler();
    }

    private final void f(AbstractC1203g.a aVar) {
        a aVar2 = this.f14037c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f14035a, aVar);
        this.f14037c = aVar3;
        Handler handler = this.f14036b;
        kotlin.jvm.internal.q.d(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    public AbstractC1203g a() {
        return this.f14035a;
    }

    public void b() {
        f(AbstractC1203g.a.ON_START);
    }

    public void c() {
        f(AbstractC1203g.a.ON_CREATE);
    }

    public void d() {
        f(AbstractC1203g.a.ON_STOP);
        f(AbstractC1203g.a.ON_DESTROY);
    }

    public void e() {
        f(AbstractC1203g.a.ON_START);
    }
}
