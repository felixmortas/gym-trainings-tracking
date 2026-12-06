package androidx.lifecycle;

import Tb.A0;
import Tb.AbstractC0932i;
import Tb.Y;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends AbstractC1204h implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1203g f14066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Ab.g f14067b;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f14069b;

        a(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = LifecycleCoroutineScopeImpl.this.new a(dVar);
            aVar.f14069b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((a) create(j10, dVar)).invokeSuspend(p293vb.H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f14068a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            Tb.J j10 = (Tb.J) this.f14069b;
            if (LifecycleCoroutineScopeImpl.this.b().b().compareTo(AbstractC1203g.b.INITIALIZED) >= 0) {
                LifecycleCoroutineScopeImpl.this.b().a(LifecycleCoroutineScopeImpl.this);
            } else {
                A0.d(j10.X(), null, 1, null);
            }
            return p293vb.H.f36859a;
        }
    }

    public LifecycleCoroutineScopeImpl(AbstractC1203g lifecycle, Ab.g coroutineContext) {
        kotlin.jvm.internal.q.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.q.g(coroutineContext, "coroutineContext");
        this.f14066a = lifecycle;
        this.f14067b = coroutineContext;
        if (b().b() == AbstractC1203g.b.DESTROYED) {
            A0.d(X(), null, 1, null);
        }
    }

    @Override // Tb.J
    public Ab.g X() {
        return this.f14067b;
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o source, AbstractC1203g.a event) {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(event, "event");
        if (b().b().compareTo(AbstractC1203g.b.DESTROYED) <= 0) {
            b().d(this);
            A0.d(X(), null, 1, null);
        }
    }

    public AbstractC1203g b() {
        return this.f14066a;
    }

    public final void c() {
        AbstractC0932i.d(this, Y.c().s1(), null, new a(null), 2, null);
    }
}
