package Xb;

import Tb.AbstractC0964y0;
import Wb.InterfaceC1025e;
import kotlin.jvm.functions.Function2;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends kotlin.coroutines.jvm.internal.d implements InterfaceC1025e, kotlin.coroutines.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1025e f9596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ab.g f9597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Ab.g f9599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Ab.d f9600e;

    static final class a extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9601a = new a();

        a() {
            super(2);
        }

        public final Integer a(int i10, Ab.g.b bVar) {
            return Integer.valueOf(i10 + 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (Ab.g.b) obj2);
        }
    }

    public q(InterfaceC1025e interfaceC1025e, Ab.g gVar) {
        super(n.f9590a, Ab.h.f580a);
        this.f9596a = interfaceC1025e;
        this.f9597b = gVar;
        this.f9598c = ((Number) gVar.g1(0, a.f9601a)).intValue();
    }

    private final void a(Ab.g gVar, Ab.g gVar2, Object obj) {
        if (gVar2 instanceof k) {
            q((k) gVar2, obj);
        }
        s.a(this, gVar);
    }

    private final Object o(Ab.d dVar, Object obj) {
        Ab.g context = dVar.getContext();
        AbstractC0964y0.g(context);
        Ab.g gVar = this.f9599d;
        if (gVar != context) {
            a(context, gVar, obj);
            this.f9599d = context;
        }
        this.f9600e = dVar;
        Jb.n nVar = r.f9602a;
        InterfaceC1025e interfaceC1025e = this.f9596a;
        kotlin.jvm.internal.q.e(interfaceC1025e, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        kotlin.jvm.internal.q.e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = nVar.invoke(interfaceC1025e, obj, this);
        if (!kotlin.jvm.internal.q.b(objInvoke, Bb.b.e())) {
            this.f9600e = null;
        }
        return objInvoke;
    }

    private final void q(k kVar, Object obj) {
        throw new IllegalStateException(Rb.m.f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + kVar.f9588a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlin.coroutines.jvm.internal.a, kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        Ab.d dVar = this.f9600e;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.d, Ab.d
    public Ab.g getContext() {
        Ab.g gVar = this.f9599d;
        return gVar == null ? Ab.h.f580a : gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public Object invokeSuspend(Object obj) {
        Throwable thE = p293vb.r.e(obj);
        if (thE != null) {
            this.f9599d = new k(thE, getContext());
        }
        Ab.d dVar = this.f9600e;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return Bb.b.e();
    }

    @Override // Wb.InterfaceC1025e
    public Object m(Object obj, Ab.d dVar) {
        try {
            Object objO = o(dVar, obj);
            if (objO == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objO == Bb.b.e() ? objO : H.f36859a;
        } catch (Throwable th) {
            this.f9599d = new k(th, dVar.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.d, kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
