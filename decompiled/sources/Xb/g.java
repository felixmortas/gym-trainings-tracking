package Xb;

import Tb.F;
import Wb.InterfaceC1024d;
import Wb.InterfaceC1025e;
import kotlin.jvm.functions.Function2;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final InterfaceC1024d f9565d;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9567b;

        a(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            return ((a) create(interfaceC1025e, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = g.this.new a(dVar);
            aVar.f9567b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9566a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                InterfaceC1025e interfaceC1025e = (InterfaceC1025e) this.f9567b;
                g gVar = g.this;
                this.f9566a = 1;
                if (gVar.r(interfaceC1025e, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            return H.f36859a;
        }
    }

    public g(InterfaceC1024d interfaceC1024d, Ab.g gVar, int i10, Vb.a aVar) {
        super(gVar, i10, aVar);
        this.f9565d = interfaceC1024d;
    }

    static /* synthetic */ Object o(g gVar, InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        if (gVar.f9556b == -3) {
            Ab.g context = dVar.getContext();
            Ab.g gVarD = F.d(context, gVar.f9555a);
            if (kotlin.jvm.internal.q.b(gVarD, context)) {
                Object objR = gVar.r(interfaceC1025e, dVar);
                return objR == Bb.b.e() ? objR : H.f36859a;
            }
            Ab.e.b bVar = Ab.e.f577J;
            if (kotlin.jvm.internal.q.b(gVarD.d(bVar), context.d(bVar))) {
                Object objQ = gVar.q(interfaceC1025e, gVarD, dVar);
                return objQ == Bb.b.e() ? objQ : H.f36859a;
            }
        }
        Object objA = super.a(interfaceC1025e, dVar);
        return objA == Bb.b.e() ? objA : H.f36859a;
    }

    static /* synthetic */ Object p(g gVar, Vb.r rVar, Ab.d dVar) {
        Object objR = gVar.r(new t(rVar), dVar);
        return objR == Bb.b.e() ? objR : H.f36859a;
    }

    private final Object q(InterfaceC1025e interfaceC1025e, Ab.g gVar, Ab.d dVar) {
        Object objC = f.c(gVar, f.d(interfaceC1025e, dVar.getContext()), null, new a(null), dVar, 4, null);
        return objC == Bb.b.e() ? objC : H.f36859a;
    }

    @Override // Xb.e, Wb.InterfaceC1024d
    public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        return o(this, interfaceC1025e, dVar);
    }

    @Override // Xb.e
    protected Object g(Vb.r rVar, Ab.d dVar) {
        return p(this, rVar, dVar);
    }

    protected abstract Object r(InterfaceC1025e interfaceC1025e, Ab.d dVar);

    @Override // Xb.e
    public String toString() {
        return this.f9565d + " -> " + super.toString();
    }
}
