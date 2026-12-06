package com.facebook.imagepipeline.producers;

import android.os.Looper;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19900c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f19902b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(e0 e0Var) {
            if (!p156l4.a.b()) {
                return null;
            }
            return "ThreadHandoffProducer_produceResults_" + e0Var.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(e0 e0Var) {
            return e0Var.i().G().k() && Looper.getMainLooper().getThread() != Thread.currentThread();
        }

        private a() {
        }
    }

    public static final class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f19903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f19904b;

        b(m0 m0Var, o0 o0Var) {
            this.f19903a = m0Var;
            this.f19904b = o0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f19903a.a();
            this.f19904b.d().a(this.f19903a);
        }
    }

    public static final class c extends m0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ InterfaceC1406n f19905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g0 f19906g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e0 f19907h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ o0 f19908i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC1406n interfaceC1406n, g0 g0Var, e0 e0Var, o0 o0Var) {
            super(interfaceC1406n, g0Var, e0Var, "BackgroundThreadHandoffProducer");
            this.f19905f = interfaceC1406n;
            this.f19906g = g0Var;
            this.f19907h = e0Var;
            this.f19908i = o0Var;
        }

        @Override // p259t3.e
        protected void b(Object obj) {
        }

        @Override // p259t3.e
        protected Object c() {
            return null;
        }

        @Override // com.facebook.imagepipeline.producers.m0, p259t3.e
        protected void f(Object obj) {
            this.f19906g.j(this.f19907h, "BackgroundThreadHandoffProducer", null);
            this.f19908i.c().a(this.f19905f, this.f19907h);
        }
    }

    public o0(d0 inputProducer, p0 threadHandoffProducerQueue) {
        kotlin.jvm.internal.q.g(inputProducer, "inputProducer");
        kotlin.jvm.internal.q.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        this.f19901a = inputProducer;
        this.f19902b = threadHandoffProducerQueue;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n consumer, e0 context) {
        kotlin.jvm.internal.q.g(consumer, "consumer");
        kotlin.jvm.internal.q.g(context, "context");
        if (!p221q4.b.d()) {
            g0 g0VarV = context.v();
            a aVar = f19900c;
            if (aVar.d(context)) {
                g0VarV.d(context, "BackgroundThreadHandoffProducer");
                g0VarV.j(context, "BackgroundThreadHandoffProducer", null);
                this.f19901a.a(consumer, context);
                return;
            } else {
                c cVar = new c(consumer, g0VarV, context, this);
                context.d(new b(cVar, this));
                this.f19902b.b(p156l4.a.a(cVar, aVar.c(context)));
                return;
            }
        }
        p221q4.b.a("ThreadHandoffProducer#produceResults");
        try {
            g0 g0VarV2 = context.v();
            a aVar2 = f19900c;
            if (aVar2.d(context)) {
                g0VarV2.d(context, "BackgroundThreadHandoffProducer");
                g0VarV2.j(context, "BackgroundThreadHandoffProducer", null);
                this.f19901a.a(consumer, context);
            } else {
                c cVar2 = new c(consumer, g0VarV2, context, this);
                context.d(new b(cVar2, this));
                this.f19902b.b(p156l4.a.a(cVar2, aVar2.c(context)));
                p293vb.H h10 = p293vb.H.f36859a;
            }
        } finally {
            p221q4.b.b();
        }
    }

    public final d0 c() {
        return this.f19901a;
    }

    public final p0 d() {
        return this.f19902b;
    }
}
