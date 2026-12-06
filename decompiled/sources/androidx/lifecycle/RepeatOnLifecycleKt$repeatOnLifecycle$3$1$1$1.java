package androidx.lifecycle;

import Tb.AbstractC0932i;
import Tb.InterfaceC0940m;
import Tb.InterfaceC0956u0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC1203g.a f14105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kotlin.jvm.internal.J f14106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Tb.J f14107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AbstractC1203g.a f14108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ InterfaceC0940m f14109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ p041cc.a f14110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Function2 f14111g;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f14112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f14113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f14114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p041cc.a f14115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2 f14116e;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a, reason: collision with other inner class name */
        static final class C0261a extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14117a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f14118b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2 f14119c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0261a(Function2 function2, Ab.d dVar) {
                super(2, dVar);
                this.f14119c = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                C0261a c0261a = new C0261a(this.f14119c, dVar);
                c0261a.f14118b = obj;
                return c0261a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Tb.J j10, Ab.d dVar) {
                return ((C0261a) create(j10, dVar)).invokeSuspend(p293vb.H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f14117a;
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    Tb.J j10 = (Tb.J) this.f14118b;
                    Function2 function2 = this.f14119c;
                    this.f14117a = 1;
                    if (function2.invoke(j10, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p293vb.s.b(obj);
                }
                return p293vb.H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p041cc.a aVar, Function2 function2, Ab.d dVar) {
            super(2, dVar);
            this.f14115d = aVar;
            this.f14116e = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new a(this.f14115d, this.f14116e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((a) create(j10, dVar)).invokeSuspend(p293vb.H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p041cc.a aVar;
            Function2 function2;
            p041cc.a aVar2;
            Throwable th;
            Object objE = Bb.b.e();
            int i10 = this.f14114c;
            try {
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    aVar = this.f14115d;
                    function2 = this.f14116e;
                    this.f14112a = aVar;
                    this.f14113b = function2;
                    this.f14114c = 1;
                    if (aVar.a(null, this) != objE) {
                    }
                    return objE;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (p041cc.a) this.f14112a;
                    try {
                        p293vb.s.b(obj);
                        p293vb.H h10 = p293vb.H.f36859a;
                        aVar2.c(null);
                        return p293vb.H.f36859a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.c(null);
                        throw th;
                    }
                }
                function2 = (Function2) this.f14113b;
                p041cc.a aVar3 = (p041cc.a) this.f14112a;
                p293vb.s.b(obj);
                aVar = aVar3;
                C0261a c0261a = new C0261a(function2, null);
                this.f14112a = aVar;
                this.f14113b = null;
                this.f14114c = 2;
                if (Tb.K.f(c0261a, this) != objE) {
                    aVar2 = aVar;
                    p293vb.H h11 = p293vb.H.f36859a;
                    aVar2.c(null);
                    return p293vb.H.f36859a;
                }
                return objE;
            } catch (Throwable th3) {
                aVar2 = aVar;
                th = th3;
                aVar2.c(null);
                throw th;
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public final void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a event) {
        kotlin.jvm.internal.q.g(interfaceC1211o, "<anonymous parameter 0>");
        kotlin.jvm.internal.q.g(event, "event");
        if (event == this.f14105a) {
            this.f14106b.f30994a = AbstractC0932i.d(this.f14107c, null, null, new a(this.f14110f, this.f14111g, null), 3, null);
            return;
        }
        if (event == this.f14108d) {
            InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) this.f14106b.f30994a;
            if (interfaceC0956u0 != null) {
                InterfaceC0956u0.a.a(interfaceC0956u0, null, 1, null);
            }
            this.f14106b.f30994a = null;
        }
        if (event == AbstractC1203g.a.ON_DESTROY) {
            InterfaceC0940m interfaceC0940m = this.f14109e;
            vb.r.a aVar = p293vb.r.f36884b;
            interfaceC0940m.resumeWith(p293vb.r.b(p293vb.H.f36859a));
        }
    }
}
